package kp0;

import com.tencent.mm.R;
import cp0.i1;

/* loaded from: classes6.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f293393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f293394e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(f0 f0Var, i1 i1Var) {
        super(1);
        this.f293393d = f0Var;
        this.f293394e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        r transitionInfo = (r) obj;
        kotlin.jvm.internal.o.g(transitionInfo, "transitionInfo");
        com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(this.f293393d.getContext());
        f0Var.d(R.string.lkp);
        f0Var.f(R.string.lkq);
        f0Var.f198396b.E = new e(this.f293394e, transitionInfo);
        f0Var.e(R.string.apj);
        f0Var.h();
        return oh5.f0.f319900a;
    }
}
