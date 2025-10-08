package gx3;

import com.tencent.mm.autogen.mmdata.rpt.SnsUserBehaviourInfoStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class y0 {

    /* renamed from: a */
    public static final y0 f256936a = new y0();

    /* renamed from: b */
    public static final ArrayList f256937b = new ArrayList();

    /* renamed from: c */
    public static final ArrayList f256938c = new ArrayList();

    /* renamed from: d */
    public static SnsUserBehaviourInfoStruct f256939d = new SnsUserBehaviourInfoStruct();

    /* renamed from: e */
    public static final ArrayList f256940e = new ArrayList();

    /* renamed from: f */
    public static final ArrayList f256941f = new ArrayList();

    /* renamed from: g */
    public static final ArrayList f256942g = new ArrayList();

    /* renamed from: h */
    public static final ArrayList f256943h = new ArrayList();

    /* renamed from: i */
    public static long f256944i;

    /* renamed from: j */
    public static long f256945j;

    /* renamed from: k */
    public static long f256946k;

    /* renamed from: l */
    public static long f256947l;

    /* renamed from: m */
    public static long f256948m;

    /* renamed from: n */
    public static long f256949n;

    public final void a(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("clickFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
        if (snsInfo != null) {
            String strS0 = pw3.x0.s0(snsInfo.field_snsId);
            ArrayList arrayList = f256938c;
            if (!arrayList.contains(strS0)) {
                arrayList.add(strS0);
            }
        }
        SnsMethodCalculate.markEndTimeMs("clickFeed", "com.tencent.mm.plugin.sns.report.SnsStarListReporter");
    }
}
