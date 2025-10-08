package hr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.l;

/* loaded from: classes3.dex */
public class b implements l {
    public b(c cVar) {
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask$1");
        Boolean boolValueOf = Boolean.valueOf(((Integer) obj).intValue() == 5);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.h5.prefetch.AdH5PrefetchTask$1");
        return boolValueOf;
    }
}
