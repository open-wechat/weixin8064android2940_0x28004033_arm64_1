package fy3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashSet;

/* loaded from: classes4.dex */
public class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f234100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f234101e;

    public d0(SnsInfo snsInfo, int i16) {
        this.f234100d = snsInfo;
        this.f234101e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$6");
        SnsInfo snsInfo = this.f234100d;
        if (snsInfo != null) {
            long j16 = snsInfo.field_snsId;
            if (z.a().containsKey(Long.valueOf(j16))) {
                f0 f0Var = (f0) z.a().get(Long.valueOf(j16));
                if (f0Var.f234133c == null) {
                    f0Var.f234133c = new HashSet();
                }
                HashSet hashSet = f0Var.f234133c;
                int i16 = this.f234101e;
                if (!hashSet.contains(Integer.valueOf(i16 + 1))) {
                    f0Var.f234133c.add(Integer.valueOf(i16 + 1));
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter$6");
    }
}
