package oz2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes7.dex */
public final class x4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ i5 f323476d;

    public x4(i5 i5Var) {
        this.f323476d = i5Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f323476d.A.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        i5 i5Var = this.f323476d;
        ((u0) holder).h((com.tencent.mm.storage.d3) i5Var.A.get(i16));
        if (i16 == 0 && i16 == getItemCount() - 1) {
            holder.itemView.setBackground(is4.a.i(i5Var.getContext(), R.drawable.b21));
            return;
        }
        if (i16 == 0) {
            holder.itemView.setBackground(is4.a.i(i5Var.getContext(), R.drawable.b20));
        } else if (i16 == getItemCount() - 1) {
            holder.itemView.setBackground(is4.a.i(i5Var.getContext(), R.drawable.b1y));
        } else {
            holder.itemView.setBackground(is4.a.i(i5Var.getContext(), R.drawable.b1z));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        i5 i5Var = this.f323476d;
        View viewInflate = ad.b(i5Var.getContext()).inflate(R.layout.crz, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new u0(viewInflate, i5Var.f323334r, null);
    }
}
