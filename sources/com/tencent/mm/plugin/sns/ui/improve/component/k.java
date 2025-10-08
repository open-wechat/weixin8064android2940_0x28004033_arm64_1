package com.tencent.mm.plugin.sns.ui.improve.component;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f159040d;

    /* renamed from: e */
    public int f159041e;

    /* renamed from: f */
    public final /* synthetic */ l f159042f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f159042f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        k kVar = new k(this.f159042f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        Object objInvokeSuspend = ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f159041e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            it = this.f159042f.B3().iterator();
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
                throw illegalStateException;
            }
            it = (Iterator) this.f159040d;
            ResultKt.throwOnFailure(obj);
        }
        while (it.hasNext()) {
            jz3.s0 s0Var = (jz3.s0) it.next();
            m2.j("MicroMsg.Improve.ImproveAvoidLeakUIC", "release: " + s0Var.hashCode(), null);
            s0Var.f();
            this.f159040d = it;
            this.f159041e = 1;
            if (s0Var.h(this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
                return aVar;
            }
        }
        this.f159042f.B3().clear();
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveAvoidLeakUIC$onDestroy$1");
        return f0Var;
    }
}
