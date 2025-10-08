package me1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.e2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class g extends c2 {

    /* renamed from: o */
    public static final ViewGroup.LayoutParams f304424o = new ViewGroup.LayoutParams(-1, -2);

    /* renamed from: d */
    public c2 f304425d;

    /* renamed from: e */
    public ViewGroup f304426e;

    /* renamed from: f */
    public ViewGroup f304427f;

    /* renamed from: i */
    public p f304430i;

    /* renamed from: m */
    public q f304431m;

    /* renamed from: g */
    public final List f304428g = new LinkedList();

    /* renamed from: h */
    public final List f304429h = new LinkedList();

    /* renamed from: n */
    public final e2 f304432n = new a(this);

    @Override // androidx.recyclerview.widget.c2
    public final int getItemCount() {
        c2 c2Var = this.f304425d;
        int itemCount = c2Var == null ? 0 : c2Var.getItemCount();
        if (!this.f304428g.isEmpty()) {
            itemCount++;
        }
        return !this.f304429h.isEmpty() ? itemCount + 1 : itemCount;
    }

    @Override // androidx.recyclerview.widget.c2
    public long getItemId(int i16) {
        return getItemViewType(i16) == Integer.MAX_VALUE ? -1782095970 : getItemViewType(i16) == 2147483646 ? 1955920812 : !this.f304425d.hasStableIds() ? i16 : this.f304425d.getItemId(i16 - (!this.f304428g.isEmpty() ? 1 : 0));
    }

    @Override // androidx.recyclerview.widget.c2
    public final int getItemViewType(int i16) {
        List list = this.f304428g;
        if (!list.isEmpty() && i16 == 0) {
            return Integer.MAX_VALUE;
        }
        if (this.f304429h.isEmpty() || i16 != getItemCount() - 1) {
            return this.f304425d.getItemViewType(i16 - (!list.isEmpty() ? 1 : 0));
        }
        return 2147483646;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        List list = this.f304428g;
        if (!list.isEmpty() && i16 == 0) {
            v(h3Var);
            return;
        }
        if (!this.f304429h.isEmpty() && i16 == getItemCount() - 1) {
            v(h3Var);
            return;
        }
        int i17 = i16 - (!list.isEmpty() ? 1 : 0);
        this.f304425d.onBindViewHolder(h3Var, i17);
        if (this.f304430i != null) {
            h3Var.itemView.setOnClickListener(new b(this, h3Var, i17));
        }
        if (this.f304431m != null) {
            h3Var.itemView.setOnLongClickListener(new c(this, h3Var, i17));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        ViewGroup.LayoutParams layoutParams = f304424o;
        if (i16 != 2147483646) {
            if (i16 != Integer.MAX_VALUE) {
                return this.f304425d.onCreateViewHolder(viewGroup, i16);
            }
            ViewGroup viewGroup2 = this.f304427f;
            if (viewGroup2 != null) {
                viewGroup2.removeAllViews();
            }
            ViewGroup viewGroup3 = (ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cxf, viewGroup, false);
            this.f304427f = viewGroup3;
            Iterator it = this.f304428g.iterator();
            while (it.hasNext()) {
                viewGroup3.addView((View) it.next(), layoutParams);
            }
            return new f(viewGroup3);
        }
        ViewGroup viewGroup4 = this.f304426e;
        if (viewGroup4 != null) {
            viewGroup4.removeAllViews();
        }
        ViewGroup viewGroup5 = (ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.cxf, viewGroup, false);
        this.f304426e = viewGroup5;
        for (View view : this.f304429h) {
            if (view.getParent() instanceof ViewGroup) {
                ((ViewGroup) view.getParent()).removeView(view);
            }
            viewGroup5.addView(view, layoutParams);
        }
        return new f(viewGroup5);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) {
        super.onViewAttachedToWindow(h3Var);
        if (h3Var.getItemViewType() == Integer.MAX_VALUE || h3Var.getItemViewType() == 2147483646) {
            return;
        }
        this.f304425d.onViewAttachedToWindow(h3Var);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(h3 h3Var) {
        super.onViewDetachedFromWindow(h3Var);
        if (h3Var.getItemViewType() == Integer.MAX_VALUE || h3Var.getItemViewType() == 2147483646) {
            return;
        }
        this.f304425d.onViewDetachedFromWindow(h3Var);
    }

    public final void v(h3 h3Var) {
        if (h3Var.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = (StaggeredGridLayoutManager.LayoutParams) h3Var.itemView.getLayoutParams();
            layoutParams.f7623i = true;
            h3Var.itemView.setLayoutParams(layoutParams);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List list) {
        List list2 = this.f304428g;
        if (!list2.isEmpty() && i16 == 0) {
            v(h3Var);
            return;
        }
        if (!this.f304429h.isEmpty() && i16 == getItemCount() - 1) {
            v(h3Var);
            return;
        }
        int i17 = i16 - (!list2.isEmpty() ? 1 : 0);
        this.f304425d.onBindViewHolder(h3Var, i17, list);
        if (this.f304430i != null) {
            h3Var.itemView.setOnClickListener(new d(this, h3Var, i17));
        }
        if (this.f304431m != null) {
            h3Var.itemView.setOnLongClickListener(new e(this, h3Var, i17));
        }
    }
}
