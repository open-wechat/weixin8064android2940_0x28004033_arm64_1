package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public enum v {
    AVAILABLE,
    ATTACHING,
    PLAYING;

    static {
        SnsMethodCalculate.markStartTimeMs("$values", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
        SnsMethodCalculate.markEndTimeMs("$values", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
    }

    public static v valueOf(String str) {
        SnsMethodCalculate.markStartTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
        v vVar = (v) Enum.valueOf(v.class, str);
        SnsMethodCalculate.markEndTimeMs("valueOf", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
        return vVar;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static v[] valuesCustom() {
        SnsMethodCalculate.markStartTimeMs("values", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
        v[] vVarArr = (v[]) values().clone();
        SnsMethodCalculate.markEndTimeMs("values", "com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView$State");
        return vVarArr;
    }
}
