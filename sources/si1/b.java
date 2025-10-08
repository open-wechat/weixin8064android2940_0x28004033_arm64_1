package si1;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.e2;
import com.tencent.mm.plugin.battery.stats.MMBatteryStatsActivity;

/* loaded from: classes11.dex */
public class b extends e2 {

    /* renamed from: a */
    public final /* synthetic */ LinearLayoutManager f356510a;

    /* renamed from: b */
    public final /* synthetic */ MMBatteryStatsActivity f356511b;

    public b(MMBatteryStatsActivity mMBatteryStatsActivity, LinearLayoutManager linearLayoutManager) {
        this.f356511b = mMBatteryStatsActivity;
        this.f356510a = linearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.e2
    public void b() {
        int iW = this.f356510a.w();
        int i16 = MMBatteryStatsActivity.f88408n;
        this.f356511b.L6(iW);
    }
}
