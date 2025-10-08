package in;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class m0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f271173d;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f271173d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f271173d;
        mx4.a aVar = list != null ? (mx4.a) ph5.n0.Y(list, i16) : null;
        Object tag = holder.itemView.getTag(R.id.rgv);
        yw0.n nVar = tag instanceof yw0.n ? (yw0.n) tag : null;
        if (nVar == null) {
            return;
        }
        nVar.b(aVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(parent, "parent");
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ia();
        k0 k0Var = new k0();
        k0Var.b(null);
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewA = k0Var.a(context);
        viewA.setTag(R.id.rgv, k0Var);
        ViewGroup.LayoutParams layoutParams = viewA.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams = new RecyclerView.LayoutParams(-1, -2);
        }
        viewA.setLayoutParams(layoutParams);
        return new l0(viewA);
    }
}
