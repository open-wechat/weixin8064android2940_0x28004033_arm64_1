package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s9 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f155762d;

    /* renamed from: e, reason: collision with root package name */
    public Object f155763e;

    /* renamed from: f, reason: collision with root package name */
    public int f155764f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f155765g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x9 f155766h;

    /* renamed from: i, reason: collision with root package name */
    public int f155767i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(x9 x9Var, Continuation continuation) {
        super(continuation);
        this.f155766h = x9Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$1");
        this.f155765g = obj;
        this.f155767i |= Integer.MIN_VALUE;
        Object objB = x9.b(this.f155766h, null, null, null, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingQRCodeBtnCompDelegate$requestUrlAndImage$1");
        return objB;
    }
}
