package d80;

import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r7;
import java.util.HashSet;

@cv4.b
/* loaded from: classes4.dex */
public final class t1 extends bv4.w implements e80.t0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f208916d = new HashSet();

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f208917e = new HashSet();

    public final void aa(String str) {
        HashSet hashSet = this.f208916d;
        if (hashSet.contains(str)) {
            HashSet hashSet2 = this.f208917e;
            if (hashSet2.contains(str)) {
                hashSet.remove(str);
                hashSet2.remove(str);
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_clean_enale_v2, true)) {
                    kk3.h hVar = kk3.h.f290933a;
                    r7 r7Var = q7.f199827a;
                    String strO = vj0.b.i0("media").o();
                    kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                    if (wk5.n0.y(str, strO, true)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        String str2 = "MEDIA_FILE-" + System.currentTimeMillis();
                        kk3.k kVar = kk3.k.f290941a;
                        kVar.c(str, str2);
                        kk3.c0.f290904a.j(str);
                        kVar.e(str, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            }
        }
    }

    public void da(String str) {
        if (str == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileOptService", "markBizUseFinish ".concat(str), null);
        this.f208916d.add(str);
        aa(str);
    }

    public void fa(String str) {
        if (str == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaFileOptService", "markComponentUseFinish ".concat(str), null);
        this.f208917e.add(str);
        aa(str);
    }
}
