package hj0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import fj0.h;
import ij0.i;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import rj0.g;

/* loaded from: classes10.dex */
public abstract class a extends d {
    @Override // hj0.d
    public abstract String a(sj0.a aVar, i iVar, h hVar);

    @Override // hj0.d
    public boolean b(sj0.a url, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return w6.h(a(url, opts, reaper));
    }

    @Override // hj0.d
    public boolean f(sj0.a url, rj0.i httpResponse, g source, g gVar, i opts, h reaper) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Bitmap bitmap;
        boolean z16;
        g gVar2 = gVar;
        o.g(url, "url");
        o.g(httpResponse, "httpResponse");
        o.g(source, "source");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        if (e(url, httpResponse, gVar, opts, reaper)) {
            String strA = a(url, opts, reaper);
            m2.j("MicroMsg.Loader.IDiskCache", "save " + url + " filePath " + strA, null);
            c cVar = c.f262043a;
            OutputStream outputStreamB = cVar.b(strA);
            if (outputStreamB != null) {
                if (gVar2 != null) {
                    try {
                        bitmap = (Bitmap) gVar2.f346459a;
                    } finally {
                    }
                } else {
                    bitmap = null;
                }
                if (gVar2 == null || bitmap == null) {
                    z16 = false;
                    gVar2 = source;
                } else {
                    c.a(cVar, bitmap, null, 0, outputStreamB, 6, null);
                    z16 = true;
                }
                if (!z16) {
                    httpResponse.b(outputStreamB);
                    z16 = true;
                }
                if (z16) {
                    d(url, gVar2, opts, reaper);
                }
                ai5.b.a(outputStreamB, null);
            }
        }
        return true;
    }
}
