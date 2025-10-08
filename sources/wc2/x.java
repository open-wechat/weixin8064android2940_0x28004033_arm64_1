package wc2;

import cc2.c7;
import org.json.JSONException;
import y45.u1;

/* loaded from: classes.dex */
public final class x implements u1 {

    /* renamed from: a */
    public final /* synthetic */ e0 f390530a;

    public x(e0 e0Var) {
        this.f390530a = e0Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        c7.d(c7.f22139a, 4, 0, 3, z16 ? 2 : 3, null, 16, null);
        e0 e0Var = this.f390530a;
        e0.a(e0Var, z16);
        xc2.e.b(xc2.e.f422337a, "audience.more.morefunction.rewardlimit", false, false, 6, null);
        if (z16) {
            return;
        }
        vc2.b.k0(e0Var.f390463b, 2, 0L, new y(e0Var), 2, null);
    }
}
