package ch;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsActivity;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class e extends t2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f23725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BatteryStatsActivity f23726e;

    public e(BatteryStatsActivity batteryStatsActivity, LinearLayoutManager linearLayoutManager) {
        this.f23726e = batteryStatsActivity;
        this.f23725d = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        boolean z16;
        LinearLayoutManager linearLayoutManager = this.f23725d;
        int iW = linearLayoutManager.w();
        BatteryStatsActivity batteryStatsActivity = this.f23726e;
        BatteryStatsActivity.F6(batteryStatsActivity, iW);
        if (linearLayoutManager.y() == ((ArrayList) batteryStatsActivity.f34035e.f23766a.f23760d).size() - 1) {
            y yVar = batteryStatsActivity.f34035e;
            if (Math.abs(yVar.f23769d) >= yVar.f23767b) {
                z16 = false;
            } else {
                int i18 = yVar.f23769d - 1;
                yVar.f23769d = i18;
                wg.a.b(com.tencent.matrix.batterycanary.stats.k.class, new u(yVar, i18));
                z16 = true;
            }
            if (z16 || batteryStatsActivity.f34037g) {
                return;
            }
            batteryStatsActivity.f34037g = true;
        }
    }
}
