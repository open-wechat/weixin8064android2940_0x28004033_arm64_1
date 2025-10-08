package uk;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;

/* loaded from: classes6.dex */
public abstract class a {
    public static String a(String str) {
        r6 r6VarD = d();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d.a("" + str.hashCode()));
        sb6.append("_convert.pcm");
        String strK = e8.k(sb6.toString(), false, true);
        z7 z7Var = r6VarD.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str2 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        return z7Var.toString();
    }

    public static r6 b(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m()) {
            try {
                r6Var.k();
            } catch (Exception e16) {
                int i16 = b.f373543a;
                m2.n("MicroMsg.Mix.FileUtil", e16, "createNewFile", new Object[0]);
            }
        }
        return r6Var;
    }

    public static String c(String str, String str2) {
        r6 r6Var = new r6(d().t() + "/" + str);
        if (!r6Var.m()) {
            r6Var.H();
        }
        Object[] objArr = {r6Var.t(), str};
        int i16 = b.f373543a;
        m2.j("MicroMsg.Mix.FileUtil", "path:%s, appId:%s", objArr);
        String strK = e8.k(str2, false, true);
        z7 z7Var = r6Var.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str3 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str3 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        return z7Var.toString();
    }

    public static r6 d() {
        r6 r6VarJ = r6.j(a3.f181960a.getExternalCacheDir());
        if (r6VarJ == null) {
            r6VarJ = r6.j(a3.f181960a.getCacheDir());
        }
        r6 r6Var = new r6(r6VarJ, "MixAudio");
        r6Var.H();
        return r6Var;
    }

    public static long e(String str) {
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            return r6Var.z();
        }
        return 0L;
    }

    public static String f(String str, String str2) {
        r6 r6VarD = d();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(d.a("" + str2.hashCode()));
        sb6.append("_cache.pcm");
        String string = sb6.toString();
        r6 r6Var = new r6(r6VarD.t() + "/" + str);
        if (!r6Var.m()) {
            r6Var.H();
        }
        Object[] objArr = {r6Var.t(), str};
        int i16 = b.f373543a;
        m2.j("MicroMsg.Mix.FileUtil", "path:%s, appId:%s", objArr);
        String strK = e8.k(string, false, true);
        z7 z7Var = r6Var.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str3 = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str3 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        return z7Var.toString();
    }
}
