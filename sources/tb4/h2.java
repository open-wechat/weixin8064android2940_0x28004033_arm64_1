package tb4;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class h2 implements qq4.m {

    /* renamed from: a */
    public final /* synthetic */ l2 f363126a;

    public h2(l2 l2Var) {
        this.f363126a = l2Var;
    }

    @Override // qq4.m
    public void a() {
    }

    @Override // qq4.m
    public void b(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        l2 l2Var = this.f363126a;
        if (zBooleanValue) {
            ui3.z.p(l2Var.f289929d, ui3.y.V, null, 2, null);
        } else {
            ui3.z.p(l2Var.f289929d, ui3.y.W, null, 2, null);
        }
    }

    @Override // qq4.m
    public boolean c(gf0.p item) {
        kotlin.jvm.internal.o.g(item, "item");
        Bundle bundle = new Bundle();
        bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", item.E);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR", item.A);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", item.B);
        this.f363126a.f289929d.l(ui3.y.P, bundle);
        return true;
    }
}
