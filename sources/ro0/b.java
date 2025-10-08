package ro0;

import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import di5.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes6.dex */
public abstract class b extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f347609d;

    /* renamed from: e, reason: collision with root package name */
    public final p f347610e;

    /* renamed from: f, reason: collision with root package name */
    public final long f347611f;

    /* renamed from: g, reason: collision with root package name */
    public long f347612g;

    public b(ArrayList dataList, p onItemClickListener, long j16, int i16, i iVar) {
        dataList = (i16 & 1) != 0 ? new ArrayList() : dataList;
        j16 = (i16 & 4) != 0 ? 0L : j16;
        o.g(dataList, "dataList");
        o.g(onItemClickListener, "onItemClickListener");
        this.f347609d = dataList;
        this.f347610e = onItemClickListener;
        this.f347611f = j16;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f347609d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c holder = (c) h3Var;
        o.g(holder, "holder");
        Object objY = n0.Y(this.f347609d, i16);
        if (objY == null) {
            return;
        }
        holder.h(objY, i16);
        holder.itemView.setOnClickListener(new a(holder, this));
    }

    public final void v(int i16, Object obj) {
        if (i16 >= 0) {
            ArrayList arrayList = this.f347609d;
            if (i16 >= arrayList.size()) {
                return;
            }
            arrayList.set(i16, obj);
            notifyItemChanged(i16);
        }
    }

    public void w(List list) {
        o.g(list, "list");
        ArrayList arrayList = this.f347609d;
        int size = arrayList.size();
        arrayList.clear();
        if (list.isEmpty()) {
            notifyItemRangeRemoved(0, size);
        }
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
