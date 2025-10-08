package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f153128d;

    /* renamed from: e */
    public int f153129e;

    /* renamed from: f */
    public final /* synthetic */ Context f153130f;

    /* renamed from: g */
    public final /* synthetic */ int f153131g;

    /* renamed from: h */
    public final /* synthetic */ p2 f153132h;

    /* renamed from: i */
    public final /* synthetic */ String f153133i;

    /* renamed from: m */
    public final /* synthetic */ int f153134m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(Context context, int i16, p2 p2Var, String str, int i17, Continuation continuation) {
        super(2, continuation);
        this.f153130f = context;
        this.f153131g = i16;
        this.f153132h = p2Var;
        this.f153133i = str;
        this.f153134m = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        j2 j2Var = new j2(this.f153130f, this.f153131g, this.f153132h, this.f153133i, this.f153134m, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        return j2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        Object objInvokeSuspend = ((j2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        com.tencent.mm.ui.widget.dialog.r3 r3Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f153129e;
        Context context = this.f153130f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Context context2 = this.f153130f;
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context2, context2.getString(R.string.yv), context.getString(R.string.j7v), true, true, null);
            long j16 = this.f153131g;
            this.f153128d = r3VarP;
            this.f153129e = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
                return aVar;
            }
            r3Var = r3VarP;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
                throw illegalStateException;
            }
            r3Var = (com.tencent.mm.ui.widget.dialog.r3) this.f153128d;
            ResultKt.throwOnFailure(obj);
        }
        if (r3Var != null) {
            r3Var.cancel();
        }
        kotlinx.coroutines.q0 q0Var = p2.G;
        SnsMethodCalculate.markStartTimeMs("access$jumpBrandUIInternal", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        this.f153132h.g0(this.f153133i, this.f153134m, context);
        SnsMethodCalculate.markEndTimeMs("access$jumpBrandUIInternal", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHfScreenCombineFollowComp$jumpBrandUI$1");
        return f0Var;
    }
}
