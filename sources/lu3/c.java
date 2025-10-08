package lu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public String f300754a;

    /* renamed from: b, reason: collision with root package name */
    public final List f300755b = new ArrayList();

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.model.TopicCardResponseModel");
        String str = "TopicCardResponseModel{relationText='" + this.f300754a + "', resInfos=" + this.f300755b + '}';
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.model.TopicCardResponseModel");
        return str;
    }
}
