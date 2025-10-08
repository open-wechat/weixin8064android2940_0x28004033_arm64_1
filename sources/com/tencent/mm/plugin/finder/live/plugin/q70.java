package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cu2;

/* loaded from: classes3.dex */
public final class q70 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f107943d;

    /* renamed from: e */
    public final /* synthetic */ boolean f107944e;

    /* renamed from: f */
    public final /* synthetic */ y70 f107945f;

    /* renamed from: g */
    public final /* synthetic */ qd2.m0 f107946g;

    /* renamed from: h */
    public final /* synthetic */ j11.w0 f107947h;

    /* renamed from: i */
    public final /* synthetic */ cu2 f107948i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q70(boolean z16, y70 y70Var, qd2.m0 m0Var, j11.w0 w0Var, cu2 cu2Var, Continuation continuation) {
        super(2, continuation);
        this.f107944e = z16;
        this.f107945f = y70Var;
        this.f107946g = m0Var;
        this.f107947h = w0Var;
        this.f107948i = cu2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q70(this.f107944e, this.f107945f, this.f107946g, this.f107947h, this.f107948i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q70) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NumberFormatException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107943d;
        qd2.m0 m0Var = this.f107946g;
        y70 y70Var = this.f107945f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.f107944e) {
                s00.a1 a1Var = (s00.a1) bv4.n0.c(s00.a1.class);
                Context context = y70Var.f3734d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                cu2 cu2Var = m0Var.f335606v;
                this.f107943d = 1;
                if (((com.tencent.mm.feature.finder.live.z5) a1Var).Fa(context, cu2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        qb2.d4 d4Var = qb2.d4.f334257a;
        Context context2 = y70Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d4Var.o(context2, y70Var.S0(), this.f107947h, y70Var.X0());
        Context context3 = y70Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d4Var.b(context3, y70Var.S0(), m0Var.f335607w);
        dz0.pa paVar = (dz0.pa) bv4.n0.c(dz0.pa.class);
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = y70Var.R0();
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = k0VarR0 instanceof FinderLiveVisitorPluginLayout ? (FinderLiveVisitorPluginLayout) k0VarR0 : null;
        ((dz0.d2) paVar).yc(finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getReportObj() : null, 18054, md2.k4.m0(md2.k4.f304092a, y70Var.S0(), 25, ah0.v.t(this.f107948i.getLong(0)), 0, 8, null));
        return oh5.f0.f319900a;
    }
}
