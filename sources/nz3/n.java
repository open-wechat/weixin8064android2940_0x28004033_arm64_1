package nz3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.n2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class n extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f315612d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar) {
        super(0);
        this.f315612d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsFoldDetail$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsFoldDetail$2");
        n2 n2VarX0 = l4.jd().x0(this.f315612d.G0());
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsFoldDetail$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$wsFoldDetail$2");
        return n2VarX0;
    }
}
