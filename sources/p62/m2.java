package p62;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class m2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ b3 f324963d;

    public m2(b3 b3Var) {
        this.f324963d = b3Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        tb2.e eVar;
        ArrayList arrayList;
        b2 b2Var = this.f324963d.f324634g;
        if (b2Var == null || (eVar = ((k2) b2Var).f324877d) == null || (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        t21.c cVar;
        tb2.e eVar;
        ArrayList arrayList;
        n2 holder = (n2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        b3 b3Var = this.f324963d;
        b2 b2Var = b3Var.f324634g;
        o2 o2Var = (b2Var == null || (eVar = ((k2) b2Var).f324877d) == null || (arrayList = ((h62.i) eVar.a(h62.i.class)).f259274g) == null) ? null : (o2) ph5.n0.Y(arrayList, i16);
        if (o2Var != null) {
            t21.h hVar = o2Var.f325008a;
            holder.f324983d.setText((hVar == null || (cVar = hVar.f360317a) == null) ? null : cVar.f360309g);
            t21.h hVar2 = o2Var.f325008a;
            t21.j jVar = hVar2 != null ? hVar2.f360321e.f360333a : null;
            t21.j jVar2 = t21.j.Transitioning;
            ProgressBar progressBar = holder.f324984e;
            if (jVar == jVar2) {
                progressBar.setVisibility(0);
            } else {
                progressBar.setVisibility(8);
            }
            holder.itemView.setOnClickListener(new l2(b3Var, o2Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup p06, int i16) {
        kotlin.jvm.internal.o.g(p06, "p0");
        View viewInflate = View.inflate(p06.getContext(), R.layout.ap3, null);
        viewInflate.setBackground(p06.getContext().getResources().getDrawable(R.drawable.a1f));
        return new n2(this.f324963d, viewInflate);
    }
}
