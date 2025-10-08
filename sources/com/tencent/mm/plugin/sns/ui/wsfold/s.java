package com.tencent.mm.plugin.sns.ui.wsfold;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public int f161571d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f161572e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(v vVar, Continuation continuation) {
        super(1, continuation);
        this.f161572e = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        s sVar = new s(this.f161572e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        return sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        Object objInvokeSuspend = ((s) create((Continuation) obj)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f161571d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.SnsWsFoldDataUIC", "refresh start", null);
            SnsMethodCalculate.markStartTimeMs("access$setRequestLastFeedId$p", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
            v vVar = this.f161572e;
            vVar.f161583e = 0L;
            SnsMethodCalculate.markEndTimeMs("access$setRequestLastFeedId$p", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
            vVar.G3().j(false);
            vVar.G3().f143232e.f326462d = v.C3(vVar);
            MvvmList mvvmListG3 = vVar.G3();
            this.f161571d = 1;
            pb3.n0 n0Var = mvvmListG3.f143232e;
            mvvmListG3.getClass();
            if (MvvmList.B(mvvmListG3, n0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.SnsWsFoldDataUIC", "refresh finish", null);
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC$refresh$1");
        return f0Var;
    }
}
