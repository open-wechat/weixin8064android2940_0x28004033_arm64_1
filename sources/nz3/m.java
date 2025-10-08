package nz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class m extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f315611d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar) {
        super(0);
        this.f315611d = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$timelineObject$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$timelineObject$2");
        com.tencent.mm.protobuf.f from = new TimeLineObject().parseFrom(this.f315611d.E0());
        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.TimeLineObject");
        TimeLineObject timeLineObject = (TimeLineObject) from;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$timelineObject$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.model.ImproveSnsInfo$timelineObject$2");
        return timeLineObject;
    }
}
