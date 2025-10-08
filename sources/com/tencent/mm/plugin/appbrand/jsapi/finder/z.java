package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;
import wq4.vi2;

/* loaded from: classes3.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f76444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask f76445e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vi2 f76446f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(JsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask, vi2 vi2Var, Continuation continuation) {
        super(2, continuation);
        this.f76445e = jsApiNavigateToMiniProgramForFinderProductShare$NotifyClickTask;
        this.f76446f = vi2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f76445e, this.f76446f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f76444d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(f5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            f5 f5Var = (f5) mVarC;
            MMActivity activityContext = this.f76445e.getActivityContext();
            kotlin.jvm.internal.o.f(activityContext, "access$getActivityContext(...)");
            vi2 vi2Var = this.f76446f;
            this.f76444d = 1;
            if (f5.Dd(f5Var, activityContext, vi2Var, null, null, false, false, this, 60, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
