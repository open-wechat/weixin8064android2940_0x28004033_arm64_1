package od2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class z1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public List f318746d = new ArrayList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318746d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        y1 holder = (y1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        wq4.d5 article = (wq4.d5) this.f318746d.get(i16);
        kotlin.jvm.internal.o.g(article, "article");
        holder.f318709e.setText(article.f397101d);
        ((gj0.b) new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).a(new oe2.z3(article.f397108m, f40.f119621e))).c(holder.f318710f);
        holder.f318711g.setText(qp4.m1.d("yyyy/MM/dd HH:mm", article.S));
        holder.f318708d.setOnClickListener(new x1(article));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aon, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new y1(this, viewInflate);
    }
}
