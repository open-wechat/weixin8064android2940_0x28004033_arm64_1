package th1;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class k0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ n0 f364488d;

    public k0(n0 n0Var) {
        this.f364488d = n0Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f364488d.f364502e;
        if (list != null) {
            return list.size();
        }
        kotlin.jvm.internal.o.o("selectedList");
        throw null;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        i0 holder = (i0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        n0 n0Var = this.f364488d;
        List list = n0Var.f364502e;
        if (list == null) {
            kotlin.jvm.internal.o.o("selectedList");
            throw null;
        }
        String str = (String) list.get(i16);
        rt.z zVar = (rt.z) bv4.n0.c(rt.z.class);
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        ((com.tencent.mm.feature.avatar.w) zVar).aa((ImageView) view, str);
        holder.itemView.setOnClickListener(new j0(n0Var, str));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ImageView imageView = new ImageView(parent.getContext());
        int dimension = (int) parent.getResources().getDimension(R.dimen.db);
        int dimension2 = (int) parent.getResources().getDimension(R.dimen.dv);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(dimension, dimension);
        layoutParams.setMarginStart(dimension2);
        imageView.setLayoutParams(layoutParams);
        i0 i0Var = new i0(imageView);
        imageView.setTag(i0Var);
        return i0Var;
    }
}
