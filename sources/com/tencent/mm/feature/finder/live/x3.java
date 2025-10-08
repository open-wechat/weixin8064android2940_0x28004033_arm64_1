package com.tencent.mm.feature.finder.live;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f63145d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kd2.g0 f63146e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f63147f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f63148g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f63149h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(kd2.g0 g0Var, Activity activity, boolean z16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f63146e = g0Var;
        this.f63147f = activity;
        this.f63148g = z16;
        this.f63149h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f63146e, this.f63147f, this.f63148g, this.f63149h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f63145d;
        kd2.g0 g0Var = this.f63146e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f63145d = 1;
            obj = g0Var.g(null, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        kd2.p pVar = (kd2.p) obj;
        if (pVar instanceof kd2.m) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "goToAnchorLiveDirect failed, errCode:" + ((kd2.m) pVar).f288480a, null);
        } else if (pVar instanceof kd2.o) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "goToAnchorLiveDirect continueLive", null);
            g0Var.b(((kd2.o) pVar).f288482a);
        } else if (pVar instanceof kd2.n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", "goToAnchorLiveDirect success", null);
            Intent intent = new Intent();
            intent.putExtra("FunctionGuideAction", ((MMFragmentActivity) this.f63147f).getIntent().getIntExtra("FunctionGuideAction", 0));
            g0Var.c(intent, ((kd2.n) pVar).f288481a, this.f63148g);
        }
        this.f63149h.invoke();
        return oh5.f0.f319900a;
    }
}
