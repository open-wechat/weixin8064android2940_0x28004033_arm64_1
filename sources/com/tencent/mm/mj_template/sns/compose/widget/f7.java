package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes6.dex */
public final class f7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f65854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f65855e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f7(l7 l7Var, l5 l5Var) {
        super(1);
        this.f65854d = l7Var;
        this.f65855e = l5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            l5 l5Var = this.f65855e;
            String str = l5Var.f65955a;
            l7 l7Var = this.f65854d;
            l7Var.f(str);
            a7 a7Var = l7Var.f65979s;
            if (a7Var != null) {
                a7Var.f(l5Var.f65955a, l7Var.b().indexOf(l5Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
