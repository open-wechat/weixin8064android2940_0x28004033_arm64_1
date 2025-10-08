package tb4;

import android.graphics.RectF;

/* loaded from: classes13.dex */
public final class i0 implements cj3.n {

    /* renamed from: a, reason: collision with root package name */
    public boolean f363131a = true;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k0 f363132b;

    public i0(k0 k0Var) {
        this.f363132b = k0Var;
    }

    @Override // cj3.n
    public void a(boolean z16) {
        v2 v2Var;
        b3 b3Var = this.f363132b.G;
        if (b3Var == null || (v2Var = ((x2) b3Var).f363363s) == null) {
            return;
        }
        v2Var.a(z16);
    }

    @Override // cj3.n
    public void b(RectF rectF) {
        v2 v2Var;
        kotlin.jvm.internal.o.g(rectF, "rectF");
        k0 k0Var = this.f363132b;
        b3 b3Var = k0Var.G;
        if (b3Var != null && (v2Var = ((x2) b3Var).f363363s) != null) {
            v2Var.b(rectF);
        }
        j55.h hVar = k0Var.f363157r;
        if (hVar != null) {
            hVar.onChange();
        }
        if (!this.f363131a) {
            k0Var.f363162w++;
        }
        this.f363131a = true;
    }

    @Override // cj3.n
    public void c(boolean z16) {
        v2 v2Var;
        b3 b3Var = this.f363132b.G;
        if (b3Var != null && (v2Var = ((x2) b3Var).f363363s) != null) {
            v2Var.c(z16);
        }
        this.f363131a = false;
    }
}
