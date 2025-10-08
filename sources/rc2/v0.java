package rc2;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class v0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f344318d;

    public v0(e1 e1Var) {
        this.f344318d = e1Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        zd2.q0 q0Var = (zd2.q0) obj;
        if (q0Var.f444006b == 9) {
            e1 e1Var = this.f344318d;
            com.tencent.mm.sdk.platformtools.m2.j(e1Var.f344179g, "[onGiftSendInstantClick]", null);
            boolean z16 = q0Var.f444005a == xb5.m.f422282d;
            ViewGroup viewGroup = e1Var.f344176d;
            if (z16) {
                if (!(viewGroup.getScaleX() == 1.4f)) {
                    viewGroup.postDelayed(new a1(viewGroup, e1Var, 1.4f), 0L);
                }
            } else {
                e1Var.f344185p = false;
                e1Var.f344186q = false;
                e1Var.o(false);
                if (!(viewGroup.getScaleX() == 1.0f)) {
                    viewGroup.postDelayed(new a1(viewGroup, e1Var, 1.0f), 0L);
                }
            }
            e1Var.o(false);
        }
    }
}
