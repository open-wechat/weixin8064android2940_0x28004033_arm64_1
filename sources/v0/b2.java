package v0;

import j1.d5;

/* loaded from: classes12.dex */
public final class b2 {

    /* renamed from: a */
    public final v2 f377386a;

    /* renamed from: b */
    public final String f377387b;

    /* renamed from: c */
    public a2 f377388c;

    /* renamed from: d */
    public final /* synthetic */ k2 f377389d;

    public b2(k2 k2Var, v2 typeConverter, String label) {
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(label, "label");
        this.f377389d = k2Var;
        this.f377386a = typeConverter;
        this.f377387b = label;
    }

    public final d5 a(di5.l transitionSpec, di5.l targetValueByState) {
        kotlin.jvm.internal.o.g(transitionSpec, "transitionSpec");
        kotlin.jvm.internal.o.g(targetValueByState, "targetValueByState");
        a2 a2Var = this.f377388c;
        k2 k2Var = this.f377389d;
        if (a2Var == null) {
            a2Var = new a2(this, new e2(k2Var, targetValueByState.invoke(k2Var.b()), r.c(this.f377386a, targetValueByState.invoke(k2Var.b())), this.f377386a, this.f377387b), transitionSpec, targetValueByState);
            this.f377388c = a2Var;
            e2 animation = a2Var.f377359d;
            kotlin.jvm.internal.o.g(animation, "animation");
            k2Var.f377499h.add(animation);
        }
        a2Var.f377361f = targetValueByState;
        a2Var.f377360e = transitionSpec;
        a2Var.b(k2Var.c());
        return a2Var;
    }
}
