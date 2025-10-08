package ch;

import android.view.View;
import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventLevel1Item;
import com.tencent.mm.R;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class n extends s {

    /* renamed from: f */
    public final TextView f23750f;

    /* renamed from: g */
    public final TextView f23751g;

    public n(View view) {
        super(view);
        this.f23750f = (TextView) view.findViewById(R.id.oqb);
        this.f23751g = (TextView) view.findViewById(R.id.oqh);
    }

    @Override // ch.s
    public void h(h hVar) {
        BatteryStatsAdapter$Item$EventLevel1Item batteryStatsAdapter$Item$EventLevel1Item = (BatteryStatsAdapter$Item$EventLevel1Item) hVar;
        this.f23759d = batteryStatsAdapter$Item$EventLevel1Item;
        this.f23750f.setText(((DateFormat) s.f23758e.b()).format(new Date(batteryStatsAdapter$Item$EventLevel1Item.f34013e)));
        this.f23751g.setText(batteryStatsAdapter$Item$EventLevel1Item.f34041f);
    }
}
