package com.tencent.mm.plugin.sns.ad.widget.living;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f153950d;

    /* renamed from: e */
    public Object f153951e;

    /* renamed from: f */
    public /* synthetic */ Object f153952f;

    /* renamed from: g */
    public final /* synthetic */ p f153953g;

    /* renamed from: h */
    public int f153954h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, Continuation continuation) {
        super(continuation);
        this.f153953g = pVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$emit$1");
        this.f153952f = obj;
        this.f153954h |= Integer.MIN_VALUE;
        Object objA = this.f153953g.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.living.AdLivingStreamContainer$setBackgroundViews$1$2$emit$1");
        return objA;
    }
}
