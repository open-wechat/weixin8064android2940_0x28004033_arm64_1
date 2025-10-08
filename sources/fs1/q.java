package fs1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.atomic.AtomicBoolean;
import oh5.f0;
import vj.y6;

/* loaded from: classes14.dex */
public class q {

    /* renamed from: a, reason: collision with root package name */
    public final l f233024a;

    /* renamed from: b, reason: collision with root package name */
    public final s f233025b;

    /* renamed from: c, reason: collision with root package name */
    public final es1.a f233026c;

    /* renamed from: d, reason: collision with root package name */
    public final String f233027d;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f233029f;

    /* renamed from: e, reason: collision with root package name */
    public final AtomicBoolean f233028e = new AtomicBoolean(false);

    /* renamed from: g, reason: collision with root package name */
    public final k f233030g = new o(this);

    /* renamed from: h, reason: collision with root package name */
    public final r f233031h = new p(this);

    public q(InputStream inputStream, OutputStream outputStream, es1.a aVar, String str) {
        this.f233024a = new l(inputStream, aVar);
        this.f233025b = new s(outputStream);
        this.f233026c = aVar;
        this.f233027d = str;
    }

    public final void a(a aVar) {
        boolean z16;
        if (this.f233028e.get()) {
            z16 = false;
        } else {
            d(new IOException("Session is closed"));
            z16 = true;
        }
        if (z16) {
            return;
        }
        s sVar = this.f233025b;
        r rVar = this.f233031h;
        synchronized (sVar) {
            try {
                aVar.b(sVar.f233032a);
                sVar.f233032a.flush();
                rVar.getClass();
            } catch (IOException e16) {
                ((p) rVar).f233023a.d(e16);
            }
        }
    }

    public void b(int i16, String str) {
        f0 f0Var;
        if (this.f233028e.getAndSet(false)) {
            es1.k kVar = (es1.k) this.f233026c;
            synchronized (kVar) {
                m2.j("MicroMsg.DevTools.DevToolsService", "onClose before", null);
                y6 y6Var = (y6) kVar.f223620g.get(this.f233027d);
                if (y6Var != null) {
                    y6Var.onClose();
                    f0Var = f0.f319900a;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    m2.e("MicroMsg.DevTools.DevToolsService", "onClose without attachable", null);
                }
                kVar.f223621h.remove(this.f233027d);
                m2.j("MicroMsg.DevTools.DevToolsService", "onClose " + this.f233027d + ' ' + i16 + ' ' + str, null);
            }
        }
    }

    public final void c(int i16, String str) throws UnsupportedEncodingException {
        byte[] bytes;
        int length;
        if (str != null) {
            int i17 = m.f233021a;
            try {
                bytes = str.getBytes(rv.f32703b);
                length = bytes.length + 2;
            } catch (UnsupportedEncodingException e16) {
                throw new RuntimeException(e16);
            }
        } else {
            bytes = null;
            length = 2;
        }
        byte[] bArr = new byte[length];
        bArr[0] = (byte) ((i16 >> 8) & 255);
        bArr[1] = (byte) (i16 & 255);
        if (bytes != null) {
            System.arraycopy(bytes, 0, bArr, 2, bytes.length);
        }
        a(b.a((byte) 8, bArr, length));
        this.f233029f = true;
    }

    public final void d(IOException ex5) {
        this.f233026c.getClass();
        kotlin.jvm.internal.o.g(ex5, "ex");
        m2.e("DevToolsHandler", "onError: ex = " + ex5, null);
    }
}
