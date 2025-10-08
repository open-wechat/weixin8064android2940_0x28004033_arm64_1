package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p extends vh5.d {

    /* renamed from: d */
    public Object f161551d;

    /* renamed from: e */
    public Object f161552e;

    /* renamed from: f */
    public Object f161553f;

    /* renamed from: g */
    public int f161554g;

    /* renamed from: h */
    public /* synthetic */ Object f161555h;

    /* renamed from: i */
    public final /* synthetic */ q f161556i;

    /* renamed from: m */
    public int f161557m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar, Continuation continuation) {
        super(continuation);
        this.f161556i = qVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$emit$1");
        this.f161555h = obj;
        this.f161557m |= Integer.MIN_VALUE;
        Object objA = this.f161556i.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$observerLiveListEvent$1$1$emit$1");
        return objA;
    }
}
