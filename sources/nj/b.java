package nj;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;
import wq4.v4;

/* loaded from: classes7.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f311830a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final r4 f311831b = r4.E("AdCommonFeatureMAP", ((Number) ((n) h.a(a.f311829d)).getValue()).intValue(), 2);

    public final v4 a(String aid) {
        o.g(aid, "aid");
        v4 v4Var = null;
        try {
            byte[] bArrJ = f311831b.j("magicAd-adsInfo-".concat(aid));
            if (bArrJ != null) {
                v4 v4Var2 = new v4();
                v4Var2.fromProtobuf(bArrJ);
                v4Var = v4Var2;
            } else {
                m2.s("AdCommonFeatureMAP", "No ad info found for aid: ".concat(aid), null);
            }
        } catch (Exception e16) {
            m2.e("AdCommonFeatureMAP", "Failed to decode ad info for aid: ".concat(aid), e16);
        }
        return v4Var;
    }

    public final String b(String posId) {
        o.g(posId, "posId");
        String strT = f311831b.t("magicAd-posAid-".concat(posId), "");
        o.d(strT);
        if (strT.length() == 0) {
            m2.s("AdCommonFeatureMAP", "No aid found for posId: ".concat(posId), null);
        }
        return strT;
    }

    public final void c(long j16, String posId) {
        o.g(posId, "posId");
        f311831b.y("magicAd-expiredTime-".concat(posId), j16);
        m2.j("AdCommonFeatureMAP", "Expired time set to: " + j16, null);
    }
}
