package v0;

import j1.d5;

/* loaded from: classes12.dex */
public final class a2 implements d5 {

    /* renamed from: d */
    public final e2 f377359d;

    /* renamed from: e */
    public di5.l f377360e;

    /* renamed from: f */
    public di5.l f377361f;

    /* renamed from: g */
    public final /* synthetic */ b2 f377362g;

    public a2(b2 b2Var, e2 animation, di5.l transitionSpec, di5.l targetValueByState) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(transitionSpec, "transitionSpec");
        kotlin.jvm.internal.o.g(targetValueByState, "targetValueByState");
        this.f377362g = b2Var;
        this.f377359d = animation;
        this.f377360e = transitionSpec;
        this.f377361f = targetValueByState;
    }

    public final void b(c2 segment) {
        kotlin.jvm.internal.o.g(segment, "segment");
        d2 d2Var = (d2) segment;
        Object objInvoke = this.f377361f.invoke(d2Var.f377416b);
        boolean zE = this.f377362g.f377389d.e();
        e2 e2Var = this.f377359d;
        if (zE) {
            e2Var.d(this.f377361f.invoke(d2Var.f377415a), objInvoke, (j0) this.f377360e.invoke(segment));
        } else {
            e2Var.e(objInvoke, (j0) this.f377360e.invoke(segment));
        }
    }

    @Override // j1.d5
    public Object getValue() {
        b(this.f377362g.f377389d.c());
        return this.f377359d.getValue();
    }
}
