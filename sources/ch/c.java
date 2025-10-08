package ch;

import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsActivity;
import dh.t0;

/* loaded from: classes11.dex */
public class c implements t0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TextView f23721a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BatteryStatsActivity f23722b;

    public c(BatteryStatsActivity batteryStatsActivity, TextView textView) {
        this.f23722b = batteryStatsActivity;
        this.f23721a = textView;
    }

    @Override // dh.t0
    public void accept(Object obj) {
        this.f23721a.setOnClickListener(new b(this, (com.tencent.matrix.batterycanary.stats.k) obj));
    }
}
