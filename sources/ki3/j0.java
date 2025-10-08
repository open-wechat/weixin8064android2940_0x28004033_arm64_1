package ki3;

import android.os.Bundle;

/* loaded from: classes3.dex */
public final class j0 implements qq4.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f290101a;

    public j0(p0 p0Var) {
        this.f290101a = p0Var;
    }

    @Override // qq4.m
    public void a() {
    }

    @Override // qq4.m
    public void b(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        p0 p0Var = this.f290101a;
        if (zBooleanValue) {
            ui3.z.p(p0Var.f290177e, ui3.y.V, null, 2, null);
        } else {
            ui3.z.p(p0Var.f290177e, ui3.y.W, null, 2, null);
        }
    }

    @Override // qq4.m
    public boolean c(gf0.p item) {
        kotlin.jvm.internal.o.g(item, "item");
        Bundle bundle = new Bundle();
        bundle.putCharSequence("PARAM_EDIT_TEXT_CONTENT", item.E);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR", item.A);
        bundle.putInt("PARAM_EDIT_TEXT_COLOR_BG_INT", item.B);
        this.f290101a.f290177e.l(ui3.y.P, bundle);
        return true;
    }
}
