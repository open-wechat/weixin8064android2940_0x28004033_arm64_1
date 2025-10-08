package com.tencent.mm.plugin.sns.ad.widget.adpag;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d */
    public /* synthetic */ Object f153583d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f153584e;

    /* renamed from: f */
    public final /* synthetic */ y f153585f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(SnsInfo snsInfo, y yVar, Continuation continuation) {
        super(2, continuation);
        this.f153584e = snsInfo;
        this.f153585f = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        n nVar = new n(this.f153584e, this.f153585f, continuation);
        nVar.f153583d = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        return nVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.d((x0) this.f153583d, null, null, new m(this.f153584e, this.f153585f, null), 3, null);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdPAGGeneralComponent$handleInteractType$1");
        return f0Var;
    }
}
