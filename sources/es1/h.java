package es1;

import android.net.LocalSocket;
import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ConcurrentHashMap;
import vj.y6;

/* loaded from: classes14.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f223607d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LocalSocket f223608e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fs1.h f223609f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fs1.i f223610g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f223611h;

    public h(k kVar, LocalSocket localSocket, fs1.h hVar, fs1.i iVar, String str) {
        this.f223607d = kVar;
        this.f223608e = localSocket;
        this.f223609f = hVar;
        this.f223610g = iVar;
        this.f223611h = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws NoSuchAlgorithmException, IOException {
        k kVar = this.f223607d;
        LocalSocket localSocket = this.f223608e;
        fs1.h hVar = this.f223609f;
        fs1.i iVar = this.f223610g;
        String str = this.f223611h;
        if (!("websocket".equalsIgnoreCase(fs1.n.a(hVar, "Upgrade")) && "Upgrade".equals(fs1.n.a(hVar, "Connection")) && "13".equals(fs1.n.a(hVar, "Sec-WebSocket-Version")))) {
            iVar.f233015c = 501;
            iVar.f233016d = "Not Implemented";
            iVar.f233017e = fs1.f.a("Not a supported WebSocket upgrade request\n", "text/plain");
            return;
        }
        iVar.f233015c = 101;
        iVar.f233016d = "Switching Protocols";
        iVar.a("Upgrade", "websocket");
        iVar.a("Connection", "Upgrade");
        iVar.f233017e = null;
        String strA = fs1.n.a(hVar, "Sec-WebSocket-Key");
        if (strA != null) {
            try {
                String strConcat = strA.concat("258EAFA5-E914-47DA-95CA-C5AB0DC85B11");
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                int i16 = fs1.m.f233021a;
                try {
                    messageDigest.update(strConcat.getBytes(rv.f32703b));
                    iVar.a("Sec-WebSocket-Accept", Base64.encodeToString(messageDigest.digest(), 2));
                } catch (UnsupportedEncodingException e16) {
                    throw new RuntimeException(e16);
                }
            } catch (NoSuchAlgorithmException e17) {
                throw new RuntimeException(e17);
            }
        }
        InputStream inputStream = localSocket.getInputStream();
        OutputStream outputStream = localSocket.getOutputStream();
        fs1.d dVar = new fs1.d(new BufferedOutputStream(outputStream));
        d dVar2 = k.f223614i;
        dVar2.e(iVar, dVar);
        fs1.q qVar = new fs1.q(inputStream, outputStream, kVar, str);
        if (!qVar.f233028e.getAndSet(true)) {
            k kVar2 = (k) qVar.f233026c;
            synchronized (kVar2) {
                m2.j("MicroMsg.DevTools.DevToolsService", "onOpen " + qVar.f233027d, null);
                y6 y6Var = (y6) kVar2.f223620g.get(qVar.f233027d);
                if (y6Var == null) {
                    m2.e("MicroMsg.DevTools.DevToolsService", "onOpen without attachable", null);
                } else {
                    ConcurrentHashMap concurrentHashMap = kVar2.f223621h;
                    String str2 = qVar.f233027d;
                    kotlin.jvm.internal.o.f(str2, "getKey(...)");
                    concurrentHashMap.put(str2, qVar);
                    y6Var.b();
                    m2.j("MicroMsg.DevTools.DevToolsService", "onOpen after " + dVar2.d(y6Var), null);
                }
            }
        }
        try {
            m2.j("MicroMsg.DevTools.WebSocketSession", "readloop", null);
            qVar.f233024a.a(qVar.f233030g);
        } catch (EOFException unused) {
            qVar.b(1011, "EOF while reading");
        } catch (IOException e18) {
            qVar.b(1006, null);
            throw e18;
        }
    }
}
