package qs3;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;

/* loaded from: classes4.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f339535d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f339536e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMActivity f339537f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f339538g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f339539h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f339540i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f339541m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f339542n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f339543o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.l f339544p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, long j16, String str, String str2, int i16, Bundle bundle, String str3, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f339536e = h0Var;
        this.f339537f = mMActivity;
        this.f339538g = j16;
        this.f339539h = str;
        this.f339540i = str2;
        this.f339541m = i16;
        this.f339542n = bundle;
        this.f339543o = str3;
        this.f339544p = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        d dVar = new d(this.f339536e, this.f339537f, this.f339538g, this.f339539h, this.f339540i, this.f339541m, this.f339542n, this.f339543o, this.f339544p, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        return dVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        Object objInvokeSuspend = ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f339535d;
        kotlin.jvm.internal.h0 h0Var = this.f339536e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("SnsAd.LandPageLauncher", "it is going to request the canvas data", null);
            MMActivity mMActivity = this.f339537f;
            r3 r3VarD = r3.d(mMActivity, mMActivity.getString(R.string.f46439vx), false, 3, null);
            r3VarD.show();
            h0Var.f292782d = r3VarD;
            j jVar = j.f339563a;
            long j16 = this.f339538g;
            String str = this.f339539h;
            String str2 = this.f339540i;
            int i17 = this.f339541m;
            MMActivity mMActivity2 = this.f339537f;
            this.f339535d = 1;
            SnsMethodCalculate.markStartTimeMs("suspendRequest", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            Object objC = y3.c(15000L, new i(j16, str, str2, i17, mMActivity2, null), this);
            SnsMethodCalculate.markEndTimeMs("suspendRequest", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLoader");
            if (objC == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
                return aVar;
            }
            obj = objC;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.l lVar = (oh5.l) obj;
        if (lVar == null) {
            lVar = new oh5.l(Boolean.FALSE, k.a("", ""));
        }
        ((Boolean) lVar.f319907d).booleanValue();
        y yVar = (y) lVar.f319908e;
        r3 r3Var = (r3) h0Var.f292782d;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        f fVar = f.f339548a;
        MMActivity mMActivity3 = this.f339537f;
        Bundle bundle = this.f339542n;
        String str3 = this.f339543o;
        di5.l lVar2 = this.f339544p;
        SnsMethodCalculate.markStartTimeMs("access$launchDynamicPageWithDefaultCall", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        fVar.d(mMActivity3, yVar, bundle, str3, lVar2);
        SnsMethodCalculate.markEndTimeMs("access$launchDynamicPageWithDefaultCall", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicCanvasPageLauncher$launchDynamicPageSky$2");
        return f0Var;
    }
}
