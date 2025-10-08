package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes4.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f161528d;

    /* renamed from: e */
    public Object f161529e;

    /* renamed from: f */
    public int f161530f;

    /* renamed from: g */
    public final /* synthetic */ qb3.c f161531g;

    /* renamed from: h */
    public final /* synthetic */ l0 f161532h;

    /* renamed from: i */
    public final /* synthetic */ h2 f161533i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(qb3.c cVar, l0 l0Var, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f161531g = cVar;
        this.f161532h = l0Var;
        this.f161533i = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        i0 i0Var = new i0(this.f161531g, this.f161532h, this.f161533i, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        Object objInvokeSuspend = ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldListDataSource$getData$1");
        return objInvokeSuspend;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.wsfold.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
