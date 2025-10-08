package iu3;

import com.tencent.mm.plugin.sns.ad.widget.living.i0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public class a implements h {
    public a(g gVar) {
    }

    @Override // iu3.h
    public void a(int i16, String str, List list) {
        SnsMethodCalculate.markStartTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$1");
        if (i16 == 0) {
            try {
                i0.d(str, list);
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("onResponse", "com.tencent.mm.plugin.sns.ad.timeline.dynamic.DynamicUpdateRequestManager$1");
    }
}
