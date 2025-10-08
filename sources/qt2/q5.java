package qt2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public class q5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f339987d;

    /* renamed from: f, reason: collision with root package name */
    public t5 f339989f;

    /* renamed from: g, reason: collision with root package name */
    public final int f339990g;

    /* renamed from: h, reason: collision with root package name */
    public final View.OnClickListener f339991h = new n5(this);

    /* renamed from: i, reason: collision with root package name */
    public final View.OnLongClickListener f339992i = new o5(this);

    /* renamed from: e, reason: collision with root package name */
    public final List f339988e = new ArrayList();

    public q5(Context context) {
        this.f339987d = context;
        this.f339990g = (((context.getResources().getDisplayMetrics().widthPixels - lk.e(context, R.dimen.f36506cn)) - (lk.e(context, R.dimen.f36550dv) * 4)) / 9) * 2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f339988e).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        p5 p5Var = (p5) h3Var;
        ft2.e2 e2Var = (ft2.e2) ((ArrayList) this.f339988e).get(i16);
        p5Var.itemView.setTag(e2Var);
        p5Var.itemView.setOnClickListener(this.f339991h);
        ft2.f2 f2Var = e2Var.f233396h;
        int i17 = (f2Var == null || !f2Var.f233404c) ? 1 : 2;
        String str = e2Var.f233395g;
        g6.c(p5Var.f339966d, i17, str, str, e2Var.f233394f, -1, null, f2Var == null ? null : f2Var.f233403b, 0L);
        p5Var.f339967e.setText(e2Var.f233392d);
        p5Var.f339968f.setText(String.valueOf(e2Var.f233393e));
        p5Var.itemView.setOnLongClickListener(this.f339992i);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new p5(LayoutInflater.from(this.f339987d).inflate(R.layout.f45477co2, viewGroup, false), this.f339990g);
    }
}
