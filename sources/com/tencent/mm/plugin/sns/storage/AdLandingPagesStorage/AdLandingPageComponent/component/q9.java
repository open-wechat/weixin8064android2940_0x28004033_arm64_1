package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f155698d;

    /* renamed from: e, reason: collision with root package name */
    public Object f155699e;

    /* renamed from: f, reason: collision with root package name */
    public int f155700f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f155701g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f155702h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x9 f155703i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ nx3.n0 f155704m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f155705n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ pw3.a0 f155706o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q9(kotlin.jvm.internal.h0 h0Var, Context context, x9 x9Var, nx3.n0 n0Var, String str, pw3.a0 a0Var, Continuation continuation) {
        super(2, continuation);
        this.f155701g = h0Var;
        this.f155702h = context;
        this.f155703i = x9Var;
        this.f155704m = n0Var;
        this.f155705n = str;
        this.f155706o = a0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        q9 q9Var = new q9(this.f155701g, this.f155702h, this.f155703i, this.f155704m, this.f155705n, this.f155706o, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        return q9Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        Object objInvokeSuspend = ((q9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestQR$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0121  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.q9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
