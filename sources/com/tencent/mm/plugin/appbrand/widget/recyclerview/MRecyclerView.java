package com.tencent.mm.plugin.appbrand.widget.recyclerview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import je0.c;
import me1.g;
import me1.k;
import me1.l;
import me1.m;
import me1.n;
import me1.o;

/* loaded from: classes9.dex */
public class MRecyclerView extends RecyclerView {
    public g U1;
    public n V1;
    public o W1;
    public View X1;

    public MRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        g1();
    }

    private void g1() {
        g gVar = new g();
        this.U1 = gVar;
        gVar.setHasStableIds(true);
        super.setAdapter(this.U1);
        this.U1.registerAdapterDataObserver(new k(this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void Z0(int i16) {
        super.Z0(i16);
    }

    public void addFooterView(View view) {
        g gVar = this.U1;
        ((LinkedList) gVar.f304429h).add(view);
        gVar.notifyItemRangeChanged(gVar.getItemCount() - 1, 1);
    }

    public void addHeaderView(View view) {
        g gVar = this.U1;
        ((LinkedList) gVar.f304428g).add(view);
        gVar.notifyItemRangeChanged(0, 1);
    }

    public int f1(h3 h3Var) {
        g gVar = this.U1;
        if (gVar == null) {
            return -1;
        }
        gVar.getClass();
        if (h3Var == null || h3Var.getAdapterPosition() == -1) {
            return -1;
        }
        return h3Var.getAdapterPosition() - (!gVar.f304428g.isEmpty() ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public c2 getAdapter() {
        return this.U1;
    }

    public View getEmptyView() {
        return this.X1;
    }

    public void h1(View view) {
        g gVar = this.U1;
        ((LinkedList) gVar.f304429h).remove(view);
        gVar.notifyItemRangeChanged(gVar.getItemCount() - 1, 1);
    }

    public boolean i1() {
        return this.U1.getItemCount() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(c2 c2Var) {
        g gVar = this.U1;
        c2 c2Var2 = gVar.f304425d;
        e2 e2Var = gVar.f304432n;
        if (c2Var2 != null) {
            if (c2Var2.equals(c2Var)) {
                return;
            } else {
                gVar.f304425d.unregisterAdapterDataObserver(e2Var);
            }
        }
        gVar.f304425d = c2Var;
        if (c2Var != null) {
            c2Var.registerAdapterDataObserver(e2Var);
        }
    }

    public void setEmptyView(View view) {
        if (this.X1 == view) {
            return;
        }
        this.X1 = view;
        if (view != null) {
            int i16 = i1() ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/widget/recyclerview/MRecyclerView", "setEmptyView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/appbrand/widget/recyclerview/MRecyclerView", "setEmptyView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void setOnItemClickListener(n nVar) {
        this.V1 = nVar;
        this.U1.f304430i = new l(this);
    }

    public void setOnItemLongClickListener(o oVar) {
        this.W1 = oVar;
        this.U1.f304431m = new m(this);
    }

    public MRecyclerView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        g1();
    }

    public MRecyclerView(Context context) {
        super(context, null);
        g1();
    }
}
