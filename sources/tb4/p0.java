package tb4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes13.dex */
public final class p0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f363250d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public di5.p f363251e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f363250d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((jb4.e) this.f363250d.get(i16)).f279048a;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        q0 viewHolder = (q0) h3Var;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object obj = this.f363250d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        jb4.e eVar = (jb4.e) obj;
        viewHolder.h(eVar);
        viewHolder.itemView.setOnClickListener(new o0(this, i16, eVar));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bma, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new d1(viewInflate);
        }
        if (i16 != 2) {
            View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.bm9, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new n0(viewInflate2);
        }
        View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.bm_, parent, false);
        kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
        return new m0(viewInflate3);
    }

    public final void v(List items) {
        kotlin.jvm.internal.o.g(items, "items");
        LinkedList linkedList = this.f363250d;
        linkedList.clear();
        linkedList.addAll(items);
        notifyDataSetChanged();
    }
}
