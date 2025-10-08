package wd1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import java.util.List;

/* loaded from: classes8.dex */
public final class r1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final List f390733d;

    /* renamed from: e */
    public i1 f390734e;

    /* renamed from: f */
    public j1 f390735f;

    public r1(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        this.f390733d = items;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f390733d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        h1 h1Var = (h1) this.f390733d.get(i16);
        if (h1Var != null) {
            return h1Var.f390661a;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        p1 holder = (p1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        h1 h1Var = (h1) this.f390733d.get(i16);
        if (h1Var != null) {
            q1 q1Var = new q1(this);
            holder.h(h1Var);
            holder.i(h1Var.f390666f, h1Var);
            n1 n1Var = new n1(h1Var, holder, q1Var, i16);
            View view = holder.f390724d;
            view.setOnClickListener(n1Var);
            view.setOnLongClickListener(new o1(holder, h1Var, i16));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        List list = this.f390733d;
        return i16 == 1 ? new k1(parent, list, this) : new m1(parent, list, this);
    }
}
