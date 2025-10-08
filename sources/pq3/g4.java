package pq3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.SnsStarListDataUIC;
import com.tencent.mm.plugin.sns.SnsStarListUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class g4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsStarListUIC f329949d;

    public g4(SnsStarListUIC snsStarListUIC) {
        this.f329949d = snsStarListUIC;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.SnsStarListUIC$setSnsList$1");
        StringBuilder sb6 = new StringBuilder("post ");
        SnsStarListUIC snsStarListUIC = this.f329949d;
        sb6.append(SnsStarListUIC.C3(snsStarListUIC).getLastVisiblePosition());
        sb6.append(", ");
        sb6.append(SnsStarListUIC.C3(snsStarListUIC).getCount());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", sb6.toString(), null);
        if (SnsStarListUIC.C3(snsStarListUIC).getLastVisiblePosition() == SnsStarListUIC.C3(snsStarListUIC).getCount() - 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsStarListUIC", "load data by post", null);
            AppCompatActivity activity = snsStarListUIC.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            ((SnsStarListDataUIC) d05.z.f207384a.a(activity).a(SnsStarListDataUIC.class)).I3();
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.SnsStarListUIC$setSnsList$1");
    }
}
