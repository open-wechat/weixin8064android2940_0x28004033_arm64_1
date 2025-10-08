package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class l6 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f154673d;

    /* renamed from: e */
    public final /* synthetic */ n6 f154674e;

    /* renamed from: f */
    public int f154675f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(n6 n6Var, Continuation continuation) {
        super(continuation);
        this.f154674e = n6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper$doRequestSnsStarAction$1");
        this.f154673d = obj;
        this.f154675f |= Integer.MIN_VALUE;
        Object objA = this.f154674e.a(0, 0L, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper$doRequestSnsStarAction$1");
        return objA;
    }
}
