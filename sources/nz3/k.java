package nz3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f315609d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(p pVar) {
        super(0);
        this.f315609d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$snsInfo$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$snsInfo$2");
        int i16 = p.P1;
        SnsMethodCalculate.markStartTimeMs("access$toSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        p pVar = this.f315609d;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("toSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsInfo snsInfo = new SnsInfo();
        snsInfo.convertFrom(pVar.y0());
        snsInfo.localid = (int) pVar.systemRowid;
        SnsMethodCalculate.markEndTimeMs("toSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsMethodCalculate.markEndTimeMs("access$toSnsInfo", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$snsInfo$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$snsInfo$2");
        return snsInfo;
    }
}
