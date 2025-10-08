package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.feed.ui.FinderGameLivePostVerifyUI;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.cv0;

/* loaded from: classes.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l1 f110660e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(l1 l1Var, Continuation continuation) {
        super(2, continuation);
        this.f110660e = l1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f110660e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        Object objG;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110659d;
        l1 l1Var = this.f110660e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kd2.g0 g0Var = l1Var.f110753e;
            this.f110659d = 1;
            objG = g0Var.g(null, this);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objG = obj;
        }
        kd2.p pVar = (kd2.p) objG;
        if (pVar instanceof kd2.m) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "handleConfirmPostLive failed, errCode:" + ((kd2.m) pVar).f288480a, null);
            b1 b1Var = l1Var.f110754f;
            if (b1Var != null) {
                b1.Y2(b1Var, false, null, null, false, 0, 0L, 62, null);
            }
        } else if (pVar instanceof kd2.o) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "handleConfirmPostLive continueLive", null);
            b1 b1Var2 = l1Var.f110754f;
            if (b1Var2 != null) {
                cv0 cv0Var = ((kd2.o) pVar).f288482a.f288477c;
                kd2.g0 g0Var2 = l1Var.f110753e;
                ((FinderGameLivePostVerifyUI) b1Var2).V6(true, cv0Var, null, true, g0Var2.f288469b, g0Var2.f288470c);
            }
        } else if (pVar instanceof kd2.n) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveVerifyUIC", "handleConfirmPostLive success", null);
            b1 b1Var3 = l1Var.f110754f;
            if (b1Var3 != null) {
                cv0 cv0Var2 = ((kd2.n) pVar).f288481a;
                kd2.g0 g0Var3 = l1Var.f110753e;
                ((FinderGameLivePostVerifyUI) b1Var3).V6(true, cv0Var2, null, false, g0Var3.f288469b, g0Var3.f288470c);
            }
        }
        return oh5.f0.f319900a;
    }
}
