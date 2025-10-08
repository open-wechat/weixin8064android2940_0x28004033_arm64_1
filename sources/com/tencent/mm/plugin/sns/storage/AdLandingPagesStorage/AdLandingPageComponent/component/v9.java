package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f155844d;

    /* renamed from: e, reason: collision with root package name */
    public Object f155845e;

    /* renamed from: f, reason: collision with root package name */
    public Object f155846f;

    /* renamed from: g, reason: collision with root package name */
    public Object f155847g;

    /* renamed from: h, reason: collision with root package name */
    public int f155848h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f155849i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ nx3.f0 f155850m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ nx3.n0 f155851n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f155852o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(String str, nx3.f0 f0Var, nx3.n0 n0Var, String str2, Continuation continuation) {
        super(2, continuation);
        this.f155849i = str;
        this.f155850m = f0Var;
        this.f155851n = n0Var;
        this.f155852o = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        v9 v9Var = new v9(this.f155849i, this.f155850m, this.f155851n, this.f155852o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        return v9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        Object objInvokeSuspend = ((v9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objI;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f155848h;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.f155849i;
            this.f155844d = str;
            nx3.f0 f0Var = this.f155850m;
            this.f155845e = f0Var;
            nx3.n0 pageData = this.f155851n;
            this.f155846f = pageData;
            String str2 = this.f155852o;
            this.f155847g = str2;
            this.f155848h = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            j9 j9Var = x9.f156101e;
            String str3 = f0Var.f315145t1;
            u9 u9Var = new u9(str2, rVar);
            SnsMethodCalculate.markStartTimeMs("requestQrImageUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$Companion");
            kotlin.jvm.internal.o.g(pageData, "pageData");
            j9Var.a();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingQRCodeBtnCompDelegate", "requestQrImageUrl() called with: geoString = " + str + ", qrExtInfo = " + str3 + ", backUp = , pageData = " + pageData + ", cId = " + str2 + ", callback = " + u9Var, null);
            AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
            String str4 = str == null ? "" : str;
            if (str3 == null) {
                str3 = "";
            }
            String strO = pageData.o();
            if (strO == null) {
                strO = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            String strK = pageData.k();
            adLandingPagesProxy.doAdUpdateQrUrlScene(str4, str3, "", strO, str2, strK == null ? "" : strK, u9Var);
            SnsMethodCalculate.markEndTimeMs("requestQrImageUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$Companion");
            objI = rVar.i();
            if (objI == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$imageUrl$1");
        return objI;
    }
}
