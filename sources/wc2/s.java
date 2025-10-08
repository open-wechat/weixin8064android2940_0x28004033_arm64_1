package wc2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class s extends c2 {

    /* renamed from: d */
    public final List f390516d;

    /* renamed from: e */
    public final /* synthetic */ v f390517e;

    public s(v vVar, List itemList) {
        kotlin.jvm.internal.o.g(itemList, "itemList");
        this.f390517e = vVar;
        this.f390516d = itemList;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f390516d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        u holder = (u) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        holder.f390520d.setOnClickListener(new r(this.f390517e, i16));
        StringBuilder sb6 = new StringBuilder("\uffe5");
        List list = this.f390516d;
        sb6.append(((t) list.get(i16)).f390518a);
        holder.f390521e.setText(sb6.toString());
        holder.f390522f.setVisibility(((t) list.get(i16)).f390519b ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ayg, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new u(viewInflate);
    }
}
