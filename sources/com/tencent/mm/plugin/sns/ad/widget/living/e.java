package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f153915d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153916e;

    /* renamed from: f, reason: collision with root package name */
    public int f153917f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AdLivingStreamContainer adLivingStreamContainer, Continuation continuation) {
        super(continuation);
        this.f153916e = adLivingStreamContainer;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$1");
        this.f153915d = obj;
        this.f153917f |= Integer.MIN_VALUE;
        Object objA = AdLivingStreamContainer.a(this.f153916e, null, null, 0, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$createBlurBitmap$1");
        return objA;
    }
}
