package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.df5;

/* loaded from: classes.dex */
public final class v5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f155832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f155833e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f155834f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(di5.l lVar, int i16, df5 df5Var) {
        super(1);
        this.f155832d = lVar;
        this.f155833e = i16;
        this.f155834f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        try {
            this.f155832d.hashCode();
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markStartTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        SnsMethodCalculate.markEndTimeMs("getTAG", "com.tencent.mm.plugin.sns.ad.netscene.IPCCgiRequestHelper");
        com.tencent.mm.sdk.platformtools.m2.j("IPCCgiRequestHelper", "requestCgiAsync canceled " + this.f155833e + ' ' + this.f155834f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1$2");
        return f0Var;
    }
}
