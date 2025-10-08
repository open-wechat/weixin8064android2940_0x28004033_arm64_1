package com.tencent.mm.plugin.appbrand.debugger;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;
import java.net.URI;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import wq4.hr6;

/* loaded from: classes8.dex */
public class x1 {

    /* renamed from: a */
    public kd1.c f73416a;

    /* renamed from: b */
    public final SSLSocketFactory f73417b;

    public x1(ia1.a aVar) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContextP = ia1.j0.p(aVar);
        if (sSLContextP != null) {
            this.f73417b = sSLContextP.getSocketFactory();
        }
    }

    public void a(String str, ia1.o0 o0Var) {
        m2.j("MicroMsg.RemoteDebugSocket", "connectSocket url is %s", str);
        try {
            URI uri = new URI(str);
            HashMap map = new HashMap();
            if (str.startsWith("ws://localhost:")) {
                map.put("Sec-WebSocket-Protocol", "client");
            }
            try {
                this.f73416a = new w1(this, uri, new ld1.f(), map, CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL, o0Var);
                if (ue.a0.d(str, "ws://")) {
                    this.f73416a.s(new Socket(Proxy.NO_PROXY));
                    this.f73416a.i();
                } else {
                    SSLSocketFactory sSLSocketFactory = this.f73417b;
                    if (sSLSocketFactory == null) {
                        sSLSocketFactory = (SSLSocketFactory) SSLSocketFactory.getDefault();
                    }
                    this.f73416a.s(sSLSocketFactory.createSocket());
                    this.f73416a.i();
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.RemoteDebugSocket", "onSocketMessage %s", Log.getStackTraceString(e16));
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.RemoteDebugSocket", "connect fail : %s ", e17.toString());
            ((e1) o0Var).getClass();
            m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketConnectFail reason:%s ", "url not well format");
        }
    }

    public boolean b(hr6 hr6Var) {
        ByteBuffer byteBufferAllocate;
        kd1.c cVar = this.f73416a;
        if (!(cVar == null ? false : cVar.isOpen())) {
            m2.s("MicroMsg.RemoteDebugSocket", "sendSocketMsg fail, not open", null);
            return false;
        }
        if (hr6Var == null) {
            m2.s("MicroMsg.RemoteDebugSocket", "sendSocketMsg fail", null);
            return false;
        }
        try {
            byteBufferAllocate = ByteBuffer.wrap(hr6Var.toByteArray());
        } catch (IOException e16) {
            m2.s("MicroMsg.RemoteDebugUtil", e16.getMessage(), null);
            byteBufferAllocate = ByteBuffer.allocate(0);
        }
        this.f73416a.e(byteBufferAllocate);
        return true;
    }
}
