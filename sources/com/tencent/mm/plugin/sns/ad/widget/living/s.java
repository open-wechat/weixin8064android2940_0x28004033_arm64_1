package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f153974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AdLivingStreamContainer f153975e;

    /* renamed from: f, reason: collision with root package name */
    public int f153976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AdLivingStreamContainer adLivingStreamContainer, Continuation continuation) {
        super(continuation);
        this.f153975e = adLivingStreamContainer;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$tryDownloadBitmap$1");
        this.f153974d = obj;
        this.f153976f |= Integer.MIN_VALUE;
        Object objE = AdLivingStreamContainer.e(this.f153975e, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$tryDownloadBitmap$1");
        return objE;
    }
}
