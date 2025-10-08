package ch;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.BatteryRecord;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventBatteryItem;
import com.tencent.mm.R;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class j extends s {

    /* renamed from: f */
    public final TextView f23729f;

    /* renamed from: g */
    public final ImageView f23730g;

    /* renamed from: h */
    public final TextView f23731h;

    public j(View view) {
        super(view);
        this.f23729f = (TextView) view.findViewById(R.id.oqb);
        this.f23730g = (ImageView) view.findViewById(R.id.hlt);
        this.f23731h = (TextView) view.findViewById(R.id.oqh);
    }

    @Override // ch.s
    public void h(h hVar) {
        BatteryStatsAdapter$Item$EventBatteryItem batteryStatsAdapter$Item$EventBatteryItem = (BatteryStatsAdapter$Item$EventBatteryItem) hVar;
        this.f23759d = batteryStatsAdapter$Item$EventBatteryItem;
        this.f23729f.setText(((DateFormat) s.f23758e.b()).format(new Date(batteryStatsAdapter$Item$EventBatteryItem.f34013e)));
        String str = batteryStatsAdapter$Item$EventBatteryItem.f34017g;
        TextView textView = this.f23731h;
        textView.setText(str);
        ImageView imageView = this.f23730g;
        imageView.setImageLevel(1);
        BatteryRecord.EventStatRecord eventStatRecord = batteryStatsAdapter$Item$EventBatteryItem.f34038i;
        String str2 = "";
        if (eventStatRecord.f34018h.containsKey("battery-low")) {
            boolean zB = eventStatRecord.b("battery-low", false);
            imageView.setImageLevel(zB ? 4 : 2);
            long jC = eventStatRecord.c("battery-pct", -1L);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(zB ? "\u7535\u91cf\u4f4e" : "\u7535\u91cf\u6062\u590d");
            if (jC > 0) {
                str2 = " (" + jC + "%)";
            }
            sb6.append(str2);
            textView.setText(sb6.toString());
            return;
        }
        if (!eventStatRecord.f34018h.containsKey("battery-temp")) {
            if (eventStatRecord.f34018h.containsKey("battery-pct")) {
                long jC2 = eventStatRecord.c("battery-pct", -1L);
                StringBuilder sb7 = new StringBuilder("\u7535\u91cf\u53d8\u5316: ");
                sb7.append(jC2 > 0 ? Long.valueOf(jC2) : "/");
                sb7.append("%");
                textView.setText(sb7.toString());
                return;
            }
            return;
        }
        long jC3 = eventStatRecord.c("battery-temp", -1L);
        if (jC3 != -1) {
            imageView.setImageLevel(3);
        }
        long jC4 = eventStatRecord.c("battery-pct", -1L);
        StringBuilder sb8 = new StringBuilder("\u7535\u6c60\u6e29\u5ea6: ");
        sb8.append(jC3 > 0 ? Float.valueOf(jC3 / 10.0f) : "/");
        sb8.append("\u00b0C");
        if (jC4 > 0) {
            str2 = " (" + jC4 + "%)";
        }
        sb8.append(str2);
        textView.setText(sb8.toString());
    }
}
