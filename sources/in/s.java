package in;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class s extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f271191d;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f271191d;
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
        a05.c cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f271191d;
        if (list == null || (cVar = (a05.c) ph5.n0.Y(list, i16)) == null) {
            return;
        }
        Object tag = holder.itemView.getTag(R.id.q0f);
        yw0.n nVar = tag instanceof yw0.n ? (yw0.n) tag : null;
        if (nVar == null) {
            return;
        }
        nVar.b(cVar);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
        q qVar = new q();
        qVar.f271190c = null;
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        View viewA = qVar.a(context);
        viewA.setTag(R.id.q0f, qVar);
        ViewGroup.LayoutParams layoutParams = viewA.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -2;
        } else {
            layoutParams = new RecyclerView.LayoutParams(-1, -2);
        }
        viewA.setLayoutParams(layoutParams);
        return new r(viewA);
    }
}
