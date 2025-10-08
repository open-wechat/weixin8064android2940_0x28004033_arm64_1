package com.tencent.mm.pluginsdk.ui.tools;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class i3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f181248d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f181249e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.recyclerview.widget.c2 f181250f;

    public i3(SparseArray headerViews, SparseArray footerViews, androidx.recyclerview.widget.c2 innerAdapter) {
        kotlin.jvm.internal.o.g(headerViews, "headerViews");
        kotlin.jvm.internal.o.g(footerViews, "footerViews");
        kotlin.jvm.internal.o.g(innerAdapter, "innerAdapter");
        this.f181248d = headerViews;
        this.f181249e = footerViews;
        this.f181250f = innerAdapter;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return w() + this.f181249e.size() + this.f181250f.getItemCount();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 < w()) {
            return this.f181248d.keyAt(i16);
        }
        boolean zX = x(i16);
        androidx.recyclerview.widget.c2 c2Var = this.f181250f;
        if (zX) {
            return this.f181249e.keyAt((i16 - w()) - c2Var.getItemCount());
        }
        return c2Var.getItemViewType(i16 - w());
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f181250f.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        v(holder, i16, payloads);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        SparseArray sparseArray = this.f181248d;
        if (sparseArray.get(i16) != null) {
            Object obj = sparseArray.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            return new h3((View) obj);
        }
        SparseArray sparseArray2 = this.f181249e;
        if (sparseArray2.get(i16) != null) {
            Object obj2 = sparseArray2.get(i16);
            kotlin.jvm.internal.o.f(obj2, "get(...)");
            return new h3((View) obj2);
        }
        androidx.recyclerview.widget.h3 h3VarOnCreateViewHolder = this.f181250f.onCreateViewHolder(parent, i16);
        kotlin.jvm.internal.o.d(h3VarOnCreateViewHolder);
        return h3VarOnCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f181250f.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder instanceof h3) {
            return;
        }
        this.f181250f.onViewAttachedToWindow(holder);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewDetachedFromWindow(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof h3) {
            return;
        }
        this.f181250f.onViewDetachedFromWindow(holder);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof h3) {
            return;
        }
        this.f181250f.onViewRecycled(holder);
    }

    public final void v(androidx.recyclerview.widget.h3 h3Var, int i16, List list) {
        if ((i16 < w()) || x(i16)) {
            return;
        }
        h3Var.itemView.setTag(R.id.gyi, new WeakReference(this));
        this.f181250f.onBindViewHolder(h3Var, i16 - w(), list);
    }

    public final int w() {
        return this.f181248d.size();
    }

    public final boolean x(int i16) {
        return i16 >= w() + this.f181250f.getItemCount();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        v(holder, i16, new ArrayList());
    }
}
