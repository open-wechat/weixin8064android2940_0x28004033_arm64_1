package t64;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes10.dex */
public final class m extends hj0.a {
    @Override // hj0.a, hj0.d
    public String a(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return ((n) url.f356742a).f361810e;
    }

    @Override // hj0.d
    public tj0.f c(sj0.a url, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        hi5.e eVar = d.f361763a;
        url.toString();
        w6.k(strA);
        if (w6.k(strA)) {
            return tj0.f.c(strA, null);
        }
        return null;
    }

    @Override // hj0.d
    public boolean d(sj0.a url, rj0.g gVar, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean e(sj0.a url, rj0.i httpResponse, rj0.g gVar, ij0.i opts, fj0.h reaper) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(httpResponse, "httpResponse");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.a, hj0.d
    public boolean f(sj0.a url, rj0.i httpResponse, rj0.g source, rj0.g gVar, ij0.i opts, fj0.h reaper) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(httpResponse, "httpResponse");
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(opts, "opts");
        kotlin.jvm.internal.o.g(reaper, "reaper");
        String strA = a(url, opts, reaper);
        hi5.e eVar = d.f361763a;
        StringBuilder sb6 = new StringBuilder("save ");
        sb6.append(url);
        sb6.append(" filePath ");
        sb6.append(strA);
        sb6.append(' ');
        sb6.append(source);
        sb6.append(", ");
        Object obj = source.f346459a;
        sb6.append(obj);
        boolean z16 = false;
        m2.o("MicroMsg.CdnImageLoader", sb6.toString(), new Object[0]);
        hj0.c cVar = hj0.c.f262043a;
        OutputStream outputStreamB = cVar.b(strA);
        if (outputStreamB != null) {
            try {
                m2.j("MicroMsg.CdnImageLoader", "open stream save " + url, null);
                if (obj != null) {
                    hj0.c.a(cVar, (Bitmap) obj, null, 0, outputStreamB, 6, null);
                    m2.j("MicroMsg.CdnImageLoader", "finished compress to local file: " + url, null);
                    z16 = true;
                }
                if (!z16) {
                    httpResponse.b(outputStreamB);
                    z16 = true;
                }
                if (z16) {
                    d(url, source, opts, reaper);
                }
                m2.j("MicroMsg.CdnImageLoader", "call onCompleted finished: " + url, null);
                ai5.b.a(outputStreamB, null);
            } finally {
            }
        }
        return true;
    }
}
