package uw4;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class d extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f376499d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public c f376500e = null;

    /* renamed from: f, reason: collision with root package name */
    public RecyclerView f376501f;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f376499d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.f376501f = recyclerView;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        e eVar = new e(y(viewGroup, i16));
        eVar.f20436m = this.f376501f;
        return eVar;
    }

    public Object v(int i16) {
        return this.f376499d.get(i16);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i16) {
        eVar.itemView.setOnClickListener(new a(this, eVar));
        eVar.itemView.setOnLongClickListener(new b(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i16, List list) {
        super.onBindViewHolder(eVar, i16, list);
        eVar.f20436m = this.f376501f;
    }

    public abstract View y(ViewGroup viewGroup, int i16);
}
