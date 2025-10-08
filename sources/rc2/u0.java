package rc2;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class u0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344308d;

    public u0(e1 e1Var) {
        this.f344308d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String string;
        oh5.l lVar = (oh5.l) obj;
        Bundle bundle = (Bundle) lVar.f319908e;
        boolean z16 = bundle != null ? bundle.getBoolean("PARAM_FINDER_LIVE_GIFT_SEND_BY_OUTER", false) : false;
        e1 e1Var = this.f344308d;
        if (!z16) {
            e1Var.f344185p = false;
            e1Var.f344186q = false;
            e1Var.o(false);
            return;
        }
        boolean zBooleanValue = ((Boolean) lVar.f319907d).booleanValue();
        e1Var.f344185p = zBooleanValue;
        if (zBooleanValue) {
            return;
        }
        e1Var.f344186q = false;
        e1Var.o(true);
        Bundle bundle2 = (Bundle) lVar.f319908e;
        if (bundle2 == null || (string = bundle2.getString("PARAM_FINDER_LIVE_GIFT_ID")) == null) {
            string = "";
        }
        e1Var.p(22, string, bundle2 != null ? bundle2.getInt("PARAM_FINDER_LIVE_GIFT_SEND_TOTAL_CNT", -1) : -1);
    }
}
