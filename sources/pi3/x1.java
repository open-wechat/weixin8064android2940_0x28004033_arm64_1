package pi3;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class x1 implements qq4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q2 f327703a;

    public x1(q2 q2Var) {
        this.f327703a = q2Var;
    }

    @Override // qq4.m
    public void a() {
    }

    @Override // qq4.m
    public void b(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        q2 q2Var = this.f327703a;
        if (zBooleanValue) {
            q2Var.E().V3(1, false);
            return;
        }
        q2Var.E().V3(1, true);
        qe0.o oVar = q2Var.E().f335960o;
        if ((oVar != null ? oVar.f335921a : 0) == 1) {
            q2Var.E().P3(q2Var.E().G3());
            return;
        }
        qe0.o oVar2 = q2Var.E().f335960o;
        if ((oVar2 != null ? oVar2.f335921a : 0) == 5) {
            q2Var.E().U3(q2Var.E().F3(), false);
        }
    }

    @Override // qq4.m
    public boolean c(gf0.p item) {
        kotlin.jvm.internal.o.g(item, "item");
        Bundle bundle = new Bundle();
        bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", item.E);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR", item.A);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", item.B);
        this.f327703a.f289929d.l(ui3.y.P, bundle);
        return true;
    }
}
