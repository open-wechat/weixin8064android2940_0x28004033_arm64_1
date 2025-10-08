package ls0;

import com.tencent.maas.instamovie.MJTextResolver;

/* loaded from: classes7.dex */
public final class j5 implements MJTextResolver {

    /* renamed from: a, reason: collision with root package name */
    public static final j5 f299716a = new j5();

    @Override // com.tencent.maas.instamovie.MJTextResolver
    public final String resolve(String str) {
        if (str == null) {
            return null;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -265713450) {
            if (iHashCode == 780988929 && str.equals("deviceName")) {
                return "";
            }
            return null;
        }
        if (!str.equals(gl.d4.COL_USERNAME)) {
            return null;
        }
        pp2.ua uaVarMa = ((com.tencent.mm.plugin.finder.service.t1) ((pp2.i5) bv4.n0.c(pp2.i5.class))).Ma(((k00.f) ((l00.e) bv4.n0.c(l00.e.class))).Ca());
        if (uaVarMa != null) {
            return ((b32.s1) uaVarMa).J0();
        }
        return null;
    }
}
