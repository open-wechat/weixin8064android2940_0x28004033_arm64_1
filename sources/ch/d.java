package ch;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e2;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsActivity;

/* loaded from: classes11.dex */
public class d extends e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ LinearLayoutManager f23723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BatteryStatsActivity f23724b;

    public d(BatteryStatsActivity batteryStatsActivity, LinearLayoutManager linearLayoutManager) {
        this.f23724b = batteryStatsActivity;
        this.f23723a = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        BatteryStatsActivity.F6(this.f23724b, this.f23723a.w());
    }
}
