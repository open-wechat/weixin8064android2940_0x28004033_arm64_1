package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f161537d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f161538e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(v vVar, Continuation continuation) {
        super(1, continuation);
        this.f161538e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        k kVar = new k(this.f161538e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        return kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        Object objInvokeSuspend = ((k) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161537d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.SnsWsFoldDataUIC", "loadMore start", null);
            v vVar = this.f161538e;
            MvvmList mvvmListG3 = vVar.G3();
            q2 q2VarF = mvvmListG3.f(v.C3(vVar), mvvmListG3.f143232e.f326460b);
            if (q2VarF != null) {
                this.f161537d = 1;
                if (((b3) q2VarF).S(this) == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.SnsWsFoldDataUIC", "loadMore finish", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$loadMore$1");
        return f0Var;
    }
}
