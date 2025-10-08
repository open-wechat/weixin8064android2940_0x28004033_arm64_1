package cv;

import com.google.android.gms.dynamite.ProviderConstants;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final h0 f206233d = new h0();

    public h0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            linkedHashMap.put("isDebug", "1");
        }
        linkedHashMap.put("MagicSclPublicService", ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).Ia("MagicSclPublicService"));
        String strBa = ((gv.i1) ((fv.v) bv4.n0.c(fv.v.class))).Ba();
        String strBa2 = ((gv.i1) ((fv.r) bv4.n0.c(fv.r.class))).Ba();
        try {
            String strOptString = new lf0.g(strBa).optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            linkedHashMap.put("MagicBrandService", strOptString);
            String strOptString2 = new lf0.g(strBa2).optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
            kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
            linkedHashMap.put("MagicAdBrandService", strOptString2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizFlutterDynamicCardHelper", e16, "", new Object[0]);
        }
        linkedHashMap.put("supportCoverForAdBrandService", Boolean.valueOf(((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).fa("MagicAdBrandService")));
        linkedHashMap.put("supportCoverForBrandService", Boolean.valueOf(((wk0.m) ((wk0.i) bv4.n0.c(wk0.i.class))).fa("MagicBrandService")));
        return linkedHashMap;
    }
}
