package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.ui.MMActivity;
import dz0.w6;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import pp2.f5;

/* loaded from: classes.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f76437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JsApiShareFinderShop$ShareFinderShopTask f76438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f76439f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ JsApiShareFinderShop$ShareFinderShopResult f76440g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(JsApiShareFinderShop$ShareFinderShopTask jsApiShareFinderShop$ShareFinderShopTask, String str, JsApiShareFinderShop$ShareFinderShopResult jsApiShareFinderShop$ShareFinderShopResult, Continuation continuation) {
        super(2, continuation);
        this.f76438e = jsApiShareFinderShop$ShareFinderShopTask;
        this.f76439f = str;
        this.f76440g = jsApiShareFinderShop$ShareFinderShopResult;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f76438e, this.f76439f, this.f76440g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f76437d;
        JsApiShareFinderShop$ShareFinderShopTask jsApiShareFinderShop$ShareFinderShopTask = this.f76438e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f5 f5Var = (f5) bv4.n0.c(f5.class);
            MMActivity activityContext = jsApiShareFinderShop$ShareFinderShopTask.getActivityContext();
            kotlin.jvm.internal.o.f(activityContext, "access$getActivityContext(...)");
            this.f76437d = 1;
            ((w6) f5Var).getClass();
            obj = r7.f97042a.w(activityContext, this.f76439f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        JsApiShareFinderShop$ShareFinderShopResult jsApiShareFinderShop$ShareFinderShopResult = this.f76440g;
        jsApiShareFinderShop$ShareFinderShopResult.f76396d = (String) obj;
        jsApiShareFinderShop$ShareFinderShopTask.finishProcess(jsApiShareFinderShop$ShareFinderShopResult);
        return oh5.f0.f319900a;
    }
}
