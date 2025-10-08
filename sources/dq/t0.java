package dq;

import java.util.List;

/* loaded from: classes10.dex */
public abstract class t0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f215396a = true;

    /* renamed from: b, reason: collision with root package name */
    public boolean f215397b;

    /* renamed from: c, reason: collision with root package name */
    public o0 f215398c;

    public abstract k0 a();

    public abstract k0 b();

    public androidx.recyclerview.widget.c0 c(List oldItemList, List newItemList) {
        kotlin.jvm.internal.o.g(oldItemList, "oldItemList");
        kotlin.jvm.internal.o.g(newItemList, "newItemList");
        return androidx.recyclerview.widget.h0.a(new p0(oldItemList, newItemList), false);
    }

    public final void d(k0 newData, androidx.recyclerview.widget.c0 diff) {
        kotlin.jvm.internal.o.g(newData, "newData");
        kotlin.jvm.internal.o.g(diff, "diff");
        ah0.v.V(new r0(this, newData, diff));
    }

    public final synchronized void e() {
        if (this.f215397b) {
            this.f215396a = true;
        } else {
            if (this.f215398c == null) {
                return;
            }
            this.f215397b = true;
            ah0.v.K("PanelGroupModel_postUpdate", true, new s0(this));
        }
    }

    public abstract void f(k0 k0Var);

    public final void g(o0 o0Var) {
        if (kotlin.jvm.internal.o.b(this.f215398c, o0Var)) {
            return;
        }
        this.f215398c = o0Var;
        if (o0Var != null) {
            e();
        }
    }

    public void h() {
        if (this.f215398c == null) {
            this.f215397b = false;
            this.f215396a = true;
        } else {
            k0 k0VarA = a();
            androidx.recyclerview.widget.c0 c0VarC = c(b().b(), k0VarA.b());
            f(k0VarA);
            d(k0VarA, c0VarC);
        }
    }
}
