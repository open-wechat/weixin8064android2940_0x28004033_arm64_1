package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import nr3.z2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f153580d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f153581e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f153582f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(SnsInfo snsInfo, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f153581e = snsInfo;
        this.f153582f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        m mVar = new m(this.f153581e, this.f153582f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        Object objInvokeSuspend = ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f153580d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z2 z2Var = z2.f313937a;
            SnsInfo snsInfo = this.f153581e;
            kotlinx.coroutines.flow.j jVarC = z2Var.c(snsInfo.getSnsId());
            l lVar = new l(this.f153582f, snsInfo);
            this.f153580d = 1;
            if (((al5.g) jVarC).a(lVar, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1$1");
        return f0Var;
    }
}
