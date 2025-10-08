package gd1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes14.dex */
public final class y {

    /* renamed from: a */
    public static final y f237591a = new y();

    /* renamed from: b */
    public static final oh5.g f237592b = oh5.h.a(v.f237588d);

    public final void a(t tVar) {
        r6 r6Var;
        boolean z16 = tVar.f237586d;
        String str = tVar.f237584b;
        if (z16) {
            r6Var = new r6(c(), str + ".mark");
            if (!r6Var.m()) {
                m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "doMark, markFile is not exists", null);
                r6 r6VarC = c();
                String strK = e8.k(str + ".temp.mark", false, true);
                z7 z7Var = r6VarC == null ? z7.f199962i : r6VarC.f199852d;
                if (strK != null && !strK.isEmpty()) {
                    String str2 = z7Var.f199965f;
                    z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str2 + '/' + strK, z7Var.f199966g, z7Var.f199967h);
                }
                z2 z2VarO = a3.f199467a.o(z7Var, null);
                z2 z2VarJ = r6Var.J();
                if (z2VarO.a() && z2VarJ.a()) {
                    try {
                        z2VarJ.f199952a.v(z2VarJ.f199953b, z2VarO.f199952a, z2VarO.f199953b);
                    } catch (IOException unused) {
                    }
                }
            }
        } else {
            r6Var = new r6(c(), str + ".temp.mark");
        }
        m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "doMark, needDoMarkFile(virtual): " + r6Var, null);
        w6.T(r6Var.o(), new byte[]{0}, 0, 1);
    }

    public final u b(String srcUrl) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(srcUrl, "srcUrl");
        byte[] bytes = srcUrl.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        r6 r6Var = new r6(c(), strG + ".res");
        r6 r6VarC = c();
        boolean z16 = false;
        String strK = e8.k(strG + ".mark", false, true);
        z7 z7Var = r6VarC == null ? z7.f199962i : r6VarC.f199852d;
        if (strK != null && !strK.isEmpty()) {
            String str = z7Var.f199965f;
            z7Var = new z7(z7Var.f199963d, z7Var.f199964e, str + '/' + strK, z7Var.f199966g, z7Var.f199967h);
        }
        if (r6Var.m()) {
            z2 z2VarO = a3.f199467a.o(z7Var, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                z16 = true;
            }
        }
        String strI = w6.i(r6Var.o(), !z16);
        if (strI == null) {
            strI = "";
        }
        kotlin.jvm.internal.o.d(strG);
        t tVar = new t(srcUrl, strG, strI, z16);
        m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "getCacheInfo, cacheInfo: " + tVar, null);
        return new u(tVar);
    }

    public final r6 c() {
        return (r6) ((oh5.n) f237592b).getValue();
    }

    public final void d(u cacheInfoHolder) {
        kotlin.jvm.internal.o.g(cacheInfoHolder, "cacheInfoHolder");
        t tVar = cacheInfoHolder.f237587a;
        m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "onCacheFinish, cacheInfo: " + tVar, null);
        t tVarA = t.a(tVar, null, null, null, true, 7, null);
        cacheInfoHolder.f237587a = tVarA;
        a(tVarA);
    }

    public final void e(u cacheInfoHolder) {
        kotlin.jvm.internal.o.g(cacheInfoHolder, "cacheInfoHolder");
        t tVar = cacheInfoHolder.f237587a;
        m2.j("MicroMsg.AppBrand.ThumbCdnCacheManager", "onCacheTouch, cacheInfo: " + tVar, null);
        a(tVar);
    }
}
