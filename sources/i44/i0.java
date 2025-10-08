package i44;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.plugin.taskbar.ui.section.weapp.TaskBarSectionWeAppRecyclerView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.List;
import yr.i3;

/* loaded from: classes9.dex */
public class i0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TaskBarSectionWeAppRecyclerView f266796d;

    public i0(TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView) {
        this.f266796d = taskBarSectionWeAppRecyclerView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f266796d.Y1).size() + 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        this.f266796d.getClass();
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        View viewInflate = ad.b(this.f266796d.getContext()).inflate(R.layout.f44241ig, viewGroup, false);
        ((xr.c) ((i3) bv4.n0.c(i3.class))).getClass();
        return new td1.z(viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(td1.a aVar, int i16) {
        if (aVar == null) {
            return;
        }
        TaskBarSectionWeAppRecyclerView taskBarSectionWeAppRecyclerView = this.f266796d;
        int i17 = taskBarSectionWeAppRecyclerView.f162814i2;
        td1.z zVar = (td1.z) aVar;
        TextView textView = zVar.f363682i;
        textView.setTextColor(i17);
        ArrayList arrayList = (ArrayList) taskBarSectionWeAppRecyclerView.Y1;
        td1.n0 n0Var = i16 >= arrayList.size() ? null : (td1.n0) arrayList.get(i16);
        if (n0Var == null) {
            return;
        }
        aVar.f363625d = n0Var;
        if (aVar.getItemViewType() != 2) {
            aVar.h(new h0(this, aVar, n0Var), null);
            taskBarSectionWeAppRecyclerView.q1(aVar);
            td1.m0 m0Var = taskBarSectionWeAppRecyclerView.f162811f2;
            if (m0Var == null || m0Var.getRecyclerView() != taskBarSectionWeAppRecyclerView) {
                return;
            }
            ((DragFeatureView) taskBarSectionWeAppRecyclerView.f162811f2).h(aVar, i16);
            return;
        }
        g0 g0Var = new g0(this);
        zVar.i();
        textView.setVisibility(4);
        ImageView imageView = zVar.f363680g;
        imageView.setImageResource(R.drawable.f38156r5);
        imageView.setAlpha(0.1f);
        ImageView imageView2 = zVar.f363679f;
        imageView2.getLayoutParams().width = (int) (is4.a.f(zVar.j(), R.dimen.f36739j7) * is4.a.q(zVar.j()));
        imageView2.getLayoutParams().height = (int) (is4.a.f(zVar.j(), R.dimen.f36739j7) * is4.a.q(zVar.j()));
        imageView2.setImageResource(R.raw.icons_filled_more);
        imageView2.setColorFilter(new PorterDuffColorFilter(is4.a.d(zVar.j(), R.color.BW_100_Alpha_0_5), PorterDuff.Mode.SRC_ATOP));
        zVar.f363683m.setVisibility(8);
        zVar.itemView.setOnClickListener(g0Var);
        zVar.itemView.setOnLongClickListener(null);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        td1.a aVar = (td1.a) h3Var;
        if (list.size() == 0) {
            onBindViewHolder(aVar, i16);
        }
    }
}
