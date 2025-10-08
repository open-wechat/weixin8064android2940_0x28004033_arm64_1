package com.tencent.mm.mj_template.sns.compose.widget;

/* loaded from: classes12.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s2 f65833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.platform.b4 f65834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j1.u2 f65835f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(s2 s2Var, androidx.compose.ui.platform.b4 b4Var, j1.u2 u2Var) {
        super(1);
        this.f65833d = s2Var;
        this.f65834e = b4Var;
        this.f65835f = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f1.h2 KeyboardActions = (f1.h2) obj;
        kotlin.jvm.internal.o.g(KeyboardActions, "$this$KeyboardActions");
        s2.b(this.f65833d, (String) this.f65835f.getValue(), 0L, 2, null);
        androidx.compose.ui.platform.b4 b4Var = this.f65834e;
        if (b4Var != null) {
            ((androidx.compose.ui.platform.o2) b4Var).a();
        }
        return oh5.f0.f319900a;
    }
}
