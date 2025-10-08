package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f161489d;

    /* renamed from: e, reason: collision with root package name */
    public Object f161490e;

    /* renamed from: f, reason: collision with root package name */
    public long f161491f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f161492g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v f161493h;

    /* renamed from: i, reason: collision with root package name */
    public int f161494i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(v vVar, Continuation continuation) {
        super(continuation);
        this.f161493h = vVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$initTotalList$1");
        this.f161492g = obj;
        this.f161494i |= Integer.MIN_VALUE;
        Object objE3 = v.E3(this.f161493h, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$initTotalList$1");
        return objE3;
    }
}
