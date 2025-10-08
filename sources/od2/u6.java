package od2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class u6 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f318616d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f318617e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f318618f;

    /* renamed from: g, reason: collision with root package name */
    public final String f318619g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f318620h;

    public u6(di5.l onItemAddClick, di5.p onItemLongClick, di5.l isItemAdded) {
        kotlin.jvm.internal.o.g(onItemAddClick, "onItemAddClick");
        kotlin.jvm.internal.o.g(onItemLongClick, "onItemLongClick");
        kotlin.jvm.internal.o.g(isItemAdded, "isItemAdded");
        this.f318616d = onItemAddClick;
        this.f318617e = onItemLongClick;
        this.f318618f = isItemAdded;
        this.f318619g = "FinderLivePromoteSubListAdapter";
        this.f318620h = new LinkedList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318620h.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        q6 holder = (q6) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318620h.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        rc2.n2 n2Var = (rc2.n2) obj;
        boolean z16 = n2Var instanceof rc2.s2;
        oe2.p1 p1Var = oe2.p1.f319052a;
        ij0.i iVarH = z16 ? p1Var.h(oe2.o1.K) : p1Var.h(oe2.o1.A);
        String strA = n2Var.a();
        boolean z17 = true;
        boolean z18 = strA == null || strA.length() == 0;
        ImageView imageView = holder.f318490g;
        ImageView imageView2 = holder.f318489f;
        if (z18) {
            imageView2.setVisibility(4);
            imageView.setVisibility(0);
            oh5.l lVarF = n2Var.f();
            if (lVarF != null) {
                imageView.setImageDrawable(gk.e(holder.itemView.getContext(), ((Number) lVarF.f319907d).intValue(), ((Number) lVarF.f319908e).intValue()));
            }
        } else {
            imageView2.setVisibility(0);
            imageView.setVisibility(4);
            new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).H).getValue()).c(new oe2.z3(n2Var.a(), f40.f119621e), imageView2, iVarH);
        }
        holder.f318487d.setText(n2Var.getTitle());
        holder.f318488e.setText(n2Var.c());
        r6 r6Var = new r6(this, n2Var);
        View view = holder.f318491h;
        view.setOnClickListener(r6Var);
        String strD = n2Var.d();
        if (strD != null && strD.length() != 0) {
            z17 = false;
        }
        TextView textView = holder.f318492i;
        if (z17) {
            textView.setVisibility(8);
        } else {
            textView.setText(n2Var.d());
            textView.setVisibility(0);
        }
        if (n2Var.getType() == 7) {
            holder.itemView.setOnLongClickListener(new s6(this, n2Var));
            imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else {
            imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        holder.itemView.setOnClickListener(new t6(this, n2Var));
        boolean zBooleanValue = ((Boolean) this.f318618f.invoke(n2Var)).booleanValue();
        TextView textView2 = holder.f318493m;
        if (!zBooleanValue) {
            textView2.setText(holder.itemView.getContext().getString(R.string.f47672e85));
            textView2.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.FG_0));
        } else {
            view.setOnClickListener(null);
            textView2.setText(holder.itemView.getContext().getString(R.string.e88));
            textView2.setTextColor(holder.itemView.getContext().getResources().getColor(R.color.FG_4));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.axu, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new q6(this, viewInflate);
    }
}
