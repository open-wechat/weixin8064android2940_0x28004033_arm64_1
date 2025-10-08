package se2;

import android.content.res.Resources;
import wq4.tr1;

/* loaded from: classes3.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f355102d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tr1 f355103e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(u1 u1Var, tr1 tr1Var) {
        super(0);
        this.f355102d = u1Var;
        this.f355103e = tr1Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        i0 i0Var = this.f355102d.f355118a;
        i0Var.getClass();
        tr1 lotteryInfo = this.f355103e;
        kotlin.jvm.internal.o.g(lotteryInfo, "lotteryInfo");
        v0 v0Var = i0Var.H;
        if (v0Var != null) {
            v0Var.d(lotteryInfo, false);
        }
        return oh5.f0.f319900a;
    }
}
