package qu1;

import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class f extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final y f340199d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f340200e;

    public f(y itemClickListener) {
        kotlin.jvm.internal.o.g(itemClickListener, "itemClickListener");
        this.f340199d = itemClickListener;
        this.f340200e = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f340200e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        g holder = (g) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f340200e.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.h((i) obj);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return new o(parent, this.f340199d);
    }
}
