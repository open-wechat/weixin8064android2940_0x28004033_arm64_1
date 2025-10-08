package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f108228d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s8(w8 w8Var) {
        super(0);
        this.f108228d = w8Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        vh0.p pVar;
        th0.q qVarE = qb2.nc.f334681a.e();
        Boolean boolValueOf = (qVarE == null || (pVar = qVarE.D) == null) ? null : Boolean.valueOf(pVar.f381734h);
        w8 w8Var = this.f108228d;
        if (w8Var.u0() == 0 && !kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE)) {
            w8Var.f108823t++;
            com.tencent.mm.sdk.platformtools.m2.e(w8Var.f108820q, "checkPauseState anchor pause status error:" + w8Var.f108823t + '!', null);
            long j16 = w8Var.f108823t;
            long j17 = w8Var.f108824u;
            if (j16 < j17) {
                w8Var.s1();
                ah0.z.a(np2.b.f313277b, "liveAnchorPauseStateError", false, null, null, false, false, null, 124, null);
            } else if (j16 == j17) {
                com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = w8Var.R0();
                Context context = w8Var.f3734d.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                k0VarR0.showAlertDialog((Activity) context, "", com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3s), "");
            }
        }
        return oh5.f0.f319900a;
    }
}
