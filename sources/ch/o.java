package ch;

import android.view.View;
import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventLevel2Item;
import com.tencent.mm.R;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class o extends s {

    /* renamed from: f */
    public final TextView f23752f;

    /* renamed from: g */
    public final TextView f23753g;

    public o(View view) {
        super(view);
        this.f23752f = (TextView) view.findViewById(R.id.oqb);
        this.f23753g = (TextView) view.findViewById(R.id.oqh);
    }

    @Override // ch.s
    public void h(h hVar) {
        BatteryStatsAdapter$Item$EventLevel2Item batteryStatsAdapter$Item$EventLevel2Item = (BatteryStatsAdapter$Item$EventLevel2Item) hVar;
        this.f23759d = batteryStatsAdapter$Item$EventLevel2Item;
        this.f23752f.setText(((DateFormat) s.f23758e.b()).format(new Date(batteryStatsAdapter$Item$EventLevel2Item.f34013e)));
        this.f23753g.setText(batteryStatsAdapter$Item$EventLevel2Item.f34042f);
    }
}
