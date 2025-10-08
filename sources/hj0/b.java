package hj0;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import fj0.h;
import h65.j;
import ij0.i;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.o;
import rj0.g;
import tj0.e;
import tj0.f;

/* loaded from: classes10.dex */
public final class b extends d {
    @Override // hj0.d
    public boolean b(sj0.a url, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        z7 z7VarA = z7.a(a(url, opts, reaper));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        return z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b);
    }

    @Override // hj0.d
    public f c(sj0.a url, i opts, h reaper) {
        sj0.b bVar;
        sj0.b bVar2;
        Object obj;
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        try {
            bVar = url.f356743b;
            bVar2 = sj0.b.ASSET_DATA;
            obj = url.f356742a;
        } catch (Exception unused) {
        }
        if (bVar == bVar2) {
            String string = obj.toString();
            return new f(new e(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open(string)), new tj0.c(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open(string)), null);
        }
        if (bVar == sj0.b.LOCAL_PATH) {
            return f.c(obj.toString(), j.b(obj.toString()));
        }
        try {
            String strA = a(url, opts, reaper);
            if (strA.length() == 0) {
                return null;
            }
            return new f(new e(new u6(strA)), new tj0.c(new u6(strA)), null);
        } catch (FileNotFoundException unused2) {
            return null;
        }
    }

    @Override // hj0.d
    public boolean d(sj0.a url, g gVar, i opts, h reaper) {
        o.g(url, "url");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean e(sj0.a url, rj0.i httpResponse, g gVar, i opts, h reaper) {
        o.g(url, "url");
        o.g(httpResponse, "httpResponse");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        return true;
    }

    @Override // hj0.d
    public boolean f(sj0.a url, rj0.i httpResponse, g source, g gVar, i opts, h reaper) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        g gVar2 = gVar;
        o.g(url, "url");
        o.g(httpResponse, "httpResponse");
        o.g(source, "source");
        o.g(opts, "opts");
        o.g(reaper, "reaper");
        e(url, httpResponse, gVar, opts, reaper);
        String strA = a(url, opts, reaper);
        m2.j("MicroMsg.Loader.imageloader.DefaultImageDiskCache", "save " + url + " filePath " + strA, null);
        c cVar = c.f262043a;
        OutputStream outputStreamB = cVar.b(strA);
        if (outputStreamB != null) {
            if (gVar2 != null) {
                try {
                    Object obj = gVar2.f346459a;
                    o.f(obj, "value(...)");
                    c.a(cVar, (Bitmap) obj, null, 0, outputStreamB, 6, null);
                    z16 = true;
                } finally {
                }
            } else {
                z16 = false;
                gVar2 = source;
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
        return true;
    }
}
