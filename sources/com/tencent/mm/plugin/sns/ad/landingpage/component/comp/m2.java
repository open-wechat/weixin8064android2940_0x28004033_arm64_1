package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nr3.h5;

/* loaded from: classes3.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f153167d;

    /* renamed from: e, reason: collision with root package name */
    public int f153168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p2 f153169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f153170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(p2 p2Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f153169f = p2Var;
        this.f153170g = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        m2 m2Var = new m2(this.f153169f, this.f153170g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        return m2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        Object objInvokeSuspend = ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p2 p2Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f153168e;
        p2 p2Var2 = this.f153169f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f153167d = p2Var2;
            this.f153168e = 1;
            SnsMethodCalculate.markStartTimeMs("getFinderFollowStatus", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            AdLandingPagesProxy.getInstance().getAdFinderContact(this.f153170g, new h5(rVar));
            Object objI = rVar.i();
            SnsMethodCalculate.markEndTimeMs("getFinderFollowStatus", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper");
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
                return aVar;
            }
            p2Var = p2Var2;
            obj = objI;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
                throw illegalStateException;
            }
            p2Var = (p2) this.f153167d;
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("setFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        p2Var.E = zBooleanValue;
        SnsMethodCalculate.markEndTimeMs("setFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        kotlinx.coroutines.q0 q0Var = p2.G;
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$Companion");
        SnsMethodCalculate.markStartTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        SnsMethodCalculate.markEndTimeMs("access$getTAG$cp", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$Companion");
        StringBuilder sb6 = new StringBuilder("finderStatus = ");
        p2Var2.getClass();
        SnsMethodCalculate.markStartTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        boolean z16 = p2Var2.E;
        SnsMethodCalculate.markEndTimeMs("getFinderStatus", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingHfScreenCombineFollowComp", sb6.toString(), null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$viewWillAppear$1$1");
        return f0Var;
    }
}
