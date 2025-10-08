package fy3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f234096d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f234097e;

    public c0(SnsInfo snsInfo, int i16) {
        this.f234096d = snsInfo;
        this.f234097e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$5");
        SnsInfo snsInfo = this.f234096d;
        if (snsInfo != null) {
            long j16 = snsInfo.field_snsId;
            if (z.a().containsKey(Long.valueOf(j16))) {
                f0 f0Var = (f0) z.a().get(Long.valueOf(j16));
                int i16 = f0Var.f234136f;
                int i17 = this.f234097e;
                if (i16 == 0) {
                    f0Var.f234136f = i17 + 1;
                }
                if (f0Var.f234132b == null) {
                    f0Var.f234132b = new HashSet();
                }
                f0Var.f234132b.add(Integer.valueOf(i17 + 1));
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$5");
    }
}
