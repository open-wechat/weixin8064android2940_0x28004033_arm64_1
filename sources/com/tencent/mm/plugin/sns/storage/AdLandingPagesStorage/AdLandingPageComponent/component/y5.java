package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.g70;
import wq4.h70;

/* loaded from: classes4.dex */
public final class y5 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f156126d;

    /* renamed from: e */
    public int f156127e;

    /* renamed from: f */
    public final /* synthetic */ Context f156128f;

    /* renamed from: g */
    public final /* synthetic */ String f156129g;

    /* renamed from: h */
    public final /* synthetic */ String f156130h;

    /* renamed from: i */
    public final /* synthetic */ z5 f156131i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5(Context context, String str, String str2, z5 z5Var, Continuation continuation) {
        super(2, continuation);
        this.f156128f = context;
        this.f156129g = str;
        this.f156130h = str2;
        this.f156131i = z5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        y5 y5Var = new y5(this.f156128f, this.f156129g, this.f156130h, this.f156131i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        return y5Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        Object objInvokeSuspend = ((y5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        String str;
        h70 h70Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f156127e;
        String str2 = this.f156129g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.f156128f;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, "", context.getString(R.string.vx), false, true, new x5(this.f156131i));
            g70 g70Var = new g70();
            String str3 = this.f156130h;
            g70Var.f399666e = str3;
            g70Var.f399665d = str2;
            g70Var.f399667f = 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageJumpKefuBtnComp", "CustomerServiceSignReq start url=" + str2 + " uxInfo=" + str3 + " type=" + g70Var.f399667f, null);
            w5 w5Var = new w5(g70Var, 2634, "/cgi-bin/mmoc-bin/adplayinfo/customer_service_sign", null);
            this.f156126d = r3VarP;
            this.f156127e = 1;
            Object objC = kotlinx.coroutines.y3.c(20000L, w5Var, this);
            if (objC == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
                return aVar;
            }
            r3Var = r3VarP;
            obj = objC;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
                throw illegalStateException;
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f156126d;
            ResultKt.throwOnFailure(obj);
        }
        ot3.b bVar = (ot3.b) obj;
        String str4 = (bVar == null || (h70Var = (h70) bVar.c()) == null) ? null : h70Var.f400588d;
        if (str4 == null) {
            str4 = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AdLandingPageJumpKefuBtnComp", "CustomerServiceSignResp end url=".concat(str4), null);
        if (wk5.n0.K(str4)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1903, 2);
            str = str2;
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1903, 1);
            str = str4;
        }
        if (r3Var != null) {
            r3Var.dismiss();
        }
        bu3.u.f18155a.b(this.f156128f, str, this.f156130h, 10, true);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageJumpKefuBtnComp$doBtnClick$1");
        return f0Var;
    }
}
