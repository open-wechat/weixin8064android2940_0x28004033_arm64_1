package fy3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final /* synthetic */ class z$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f234246d;

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("lambda$recordClickExceprtReadOrigin$1", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
        HashMap map = z.f234238i;
        long j16 = this.f234246d;
        if (map.containsKey(Long.valueOf(j16))) {
            ((f0) map.get(Long.valueOf(j16))).getClass();
        }
        SnsMethodCalculate.markEndTimeMs("lambda$recordClickExceprtReadOrigin$1", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
    }
}
