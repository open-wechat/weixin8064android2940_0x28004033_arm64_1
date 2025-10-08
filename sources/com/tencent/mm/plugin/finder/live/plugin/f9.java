package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class f9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s9 f106609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(s9 s9Var) {
        super(2);
        this.f106609d = s9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        s9 s9Var = this.f106609d;
        s9.s1(s9Var);
        if (zBooleanValue && !s9Var.f108238x) {
            s9Var.f108238x = true;
            s9.t1(s9Var, 2);
        }
        if (zBooleanValue2) {
            s9.t1(s9Var, 3);
        }
        y62.b9 b9Var = (y62.b9) s9Var.T0(y62.b9.class);
        if (b9Var != null) {
            b9Var.R3(false, null);
        }
        return oh5.f0.f319900a;
    }
}
