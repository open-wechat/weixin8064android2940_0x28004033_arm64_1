package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes.dex */
public final class k3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k3 f285035d = new k3();

    public k3() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$2");
        q84 mediaObj = (q84) obj;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$2");
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        String Id = mediaObj.f408099d;
        kotlin.jvm.internal.o.f(Id, "Id");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.item.SinglePhotoImproveTimelineItem$loadCustomInMainThread$2");
        return Id;
    }
}
