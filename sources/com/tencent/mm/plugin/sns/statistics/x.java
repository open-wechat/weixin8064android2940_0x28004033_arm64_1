package com.tencent.mm.plugin.sns.statistics;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.t9;

/* loaded from: classes4.dex */
public final class x implements qo3.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f155257a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f155258b;

    public x(String str, di5.l lVar) {
        this.f155257a = str;
        this.f155258b = lVar;
    }

    @Override // qo3.q
    public void a(int i16, boolean z16, t9 t9Var, com.tencent.mm.protobuf.f fVar) {
        SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$getSecData$1");
        jx3.o oVar = (jx3.o) fVar;
        SnsMethodCalculate.markStartTimeMs("onActionDone", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$getSecData$1");
        di5.l lVar = this.f155258b;
        if (oVar == null) {
            jx3.o oVar2 = new jx3.o();
            oVar2.f284548d = this.f155257a;
            lVar.invoke(oVar2);
        } else {
            lVar.invoke(oVar);
        }
        SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$getSecData$1");
        SnsMethodCalculate.markEndTimeMs("onActionDone", "com.tencent.mm.plugin.sns.statistics.SnsPublishProcessReport$Companion$getSecData$1");
    }
}
