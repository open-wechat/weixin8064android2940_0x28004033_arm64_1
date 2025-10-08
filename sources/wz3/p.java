package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f418492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.z f418493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar, com.tencent.mm.plugin.sns.storage.z zVar) {
        super(0);
        this.f418492d = rVar;
        this.f418493e = zVar;
    }

    @Override // di5.a
    public Object invoke() {
        float f16;
        float f17;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$1");
        SnsMethodCalculate.markStartTimeMs("access$getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        x0 x0VarC = this.f418492d.c();
        SnsMethodCalculate.markEndTimeMs("access$getBreakVideoControl", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController");
        long currentPosInMills = x0VarC != null ? x0VarC.getCurrentPosInMills() : 0L;
        com.tencent.mm.plugin.sns.storage.z zVar = this.f418493e;
        if (zVar != null) {
            SnsMethodCalculate.markStartTimeMs("getClickStartTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getClickStartTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            f16 = zVar.f156449e;
        } else {
            f16 = 0.0f;
        }
        if (zVar != null) {
            SnsMethodCalculate.markStartTimeMs("getClickEndTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            SnsMethodCalculate.markEndTimeMs("getClickEndTime", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
            f17 = zVar.f156450f;
        } else {
            f17 = 0.0f;
        }
        float f18 = currentPosInMills;
        Boolean boolValueOf = Boolean.valueOf(f18 > f16 && (f18 < f17 || f17 <= 0.0f));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$setClickArea$1");
        return boolValueOf;
    }
}
