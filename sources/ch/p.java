package ch;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.matrix.batterycanary.stats.ui.BatteryStatsAdapter$Item$EventSimpleItem;
import com.tencent.mm.R;
import java.text.DateFormat;
import java.util.Date;

/* loaded from: classes11.dex */
public class p extends s implements View.OnClickListener {

    /* renamed from: f */
    public final TextView f23754f;

    /* renamed from: g */
    public final TextView f23755g;

    public p(View view) {
        super(view);
        this.f23754f = (TextView) view.findViewById(R.id.oqb);
        this.f23755g = (TextView) view.findViewById(R.id.oqh);
        view.findViewById(R.id.hyj).setOnClickListener(this);
    }

    @Override // ch.s
    public void h(h hVar) {
        BatteryStatsAdapter$Item$EventSimpleItem batteryStatsAdapter$Item$EventSimpleItem = (BatteryStatsAdapter$Item$EventSimpleItem) hVar;
        this.f23759d = batteryStatsAdapter$Item$EventSimpleItem;
        this.f23754f.setText(((DateFormat) s.f23758e.b()).format(new Date(batteryStatsAdapter$Item$EventSimpleItem.f34013e)));
        this.f23755g.setText(batteryStatsAdapter$Item$EventSimpleItem.f34017g);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View viewInflate = LayoutInflater.from(view.getContext()).inflate(R.layout.cvh, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.opf);
        StringBuilder sb6 = new StringBuilder("EVENT_ID: ");
        sb6.append(((BatteryStatsAdapter$Item$EventSimpleItem) this.f23759d).f34043i.f34016f);
        sb6.append("\n\n");
        for (String str : ((BatteryStatsAdapter$Item$EventSimpleItem) this.f23759d).f34043i.f34018h.keySet()) {
            sb6.append(str);
            sb6.append(" = ");
            sb6.append(((BatteryStatsAdapter$Item$EventSimpleItem) this.f23759d).f34043i.f34018h.get(str));
            sb6.append("\n\n");
        }
        textView.setText(sb6.toString());
        androidx.appcompat.app.l lVar = new androidx.appcompat.app.l(view.getContext());
        String str2 = ((BatteryStatsAdapter$Item$EventSimpleItem) this.f23759d).f34017g;
        androidx.appcompat.app.h hVar = lVar.f5045a;
        hVar.f4984d = str2;
        hVar.f4987g = "\u786e\u5b9a";
        hVar.f4988h = null;
        hVar.f4991k = true;
        hVar.f4996p = viewInflate;
        lVar.a().show();
    }
}
