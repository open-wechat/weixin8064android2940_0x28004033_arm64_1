package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m6 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f154719d;

    /* renamed from: e */
    public final /* synthetic */ n6 f154720e;

    /* renamed from: f */
    public int f154721f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(n6 n6Var, Continuation continuation) {
        super(continuation);
        this.f154720e = n6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper$doRequestSnsStarList$1");
        this.f154719d = obj;
        this.f154721f |= Integer.MIN_VALUE;
        Object objB = this.f154720e.b(null, 0L, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.SnsStarCgiHelper$doRequestSnsStarList$1");
        return objB;
    }
}
