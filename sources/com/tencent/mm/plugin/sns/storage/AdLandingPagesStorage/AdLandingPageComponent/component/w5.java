package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.df5;
import wq4.h70;
import wq4.yf5;

/* loaded from: classes.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f155865d;

    /* renamed from: e, reason: collision with root package name */
    public Object f155866e;

    /* renamed from: f, reason: collision with root package name */
    public int f155867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ df5 f155868g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f155869h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f155870i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(df5 df5Var, int i16, String str, Continuation continuation) {
        super(2, continuation);
        this.f155868g = df5Var;
        this.f155869h = i16;
        this.f155870i = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        w5 w5Var = new w5(this.f155868g, this.f155869h, this.f155870i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return w5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        Object objInvokeSuspend = ((w5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f155867f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            df5 df5Var = this.f155868g;
            int i17 = this.f155869h;
            String str = this.f155870i;
            this.f155865d = df5Var;
            this.f155866e = str;
            this.f155867f = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            u5 u5Var = new u5(rVar);
            ot3.l.a(df5Var, i17, str, u5Var, (yf5) h70.class.newInstance(), true);
            rVar.l(new v5(u5Var, i17, df5Var));
            obj = rVar.i();
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1$invokeSuspend$$inlined$requestCgiAsync$1");
        return obj;
    }
}
