package o61;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.utils.e5;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import uc.f;

/* loaded from: classes8.dex */
public abstract class d {
    public static final String a(l lVar, b referrerPolicyContainer, JSONObject data) {
        o.g(referrerPolicyContainer, "referrerPolicyContainer");
        o.g(data, "data");
        if (lVar == null) {
            m2.s("MicroMsg.AppBrand.Referrers", "updateReferrers, component is null", null);
            return null;
        }
        a aVar = (a) f.a(a.class);
        if (aVar == null) {
            m2.s("MicroMsg.AppBrand.Referrers", "updateReferrers, referrerHelper is null", null);
            return null;
        }
        if (referrerPolicyContainer.getReferrerPolicy() == null) {
            referrerPolicyContainer.setReferrerPolicy(e5.f85195e);
        }
        e5 e5Var = (e5) aVar;
        c cVarC = e5Var.c(data, lVar);
        if (cVarC != null) {
            referrerPolicyContainer.setReferrerPolicy(cVarC);
        }
        m2.j("MicroMsg.AppBrand.Referrers", "updateReferrers, referrerPolicy: " + referrerPolicyContainer.getReferrerPolicy(), null);
        if (c.f316799e == referrerPolicyContainer.getReferrerPolicy()) {
            return null;
        }
        String strE = e5Var.e(lVar);
        m2.j("MicroMsg.AppBrand.Referrers", "updateReferrers, mReferrer: " + strE, null);
        return strE;
    }
}
