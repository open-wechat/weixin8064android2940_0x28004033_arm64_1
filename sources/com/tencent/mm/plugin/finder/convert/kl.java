package com.tencent.mm.plugin.finder.convert;

import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import java.util.List;
import wq4.k52;

/* loaded from: classes3.dex */
public final class kl extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public k52 f98201e;

    public kl(k52 k52Var) {
        this.f98201e = k52Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.f45060b00;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        k52 k52Var;
        sf2.r2 item = (sf2.r2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.fmb);
        k52 k52Var2 = item.f355564d;
        if (textView != null) {
            textView.setText(k52Var2.getString(1));
        }
        k52 k52Var3 = this.f98201e;
        if ((k52Var3 == null || (k52Var = (k52) k52Var3.getCustom(3)) == null || k52Var.getInteger(0) != k52Var2.getInteger(0)) ? false : true) {
            LinearLayout linearLayout = (LinearLayout) holder.n(R.id.fmc);
            if (linearLayout == null) {
                return;
            }
            linearLayout.setVisibility(0);
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) holder.n(R.id.fmc);
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
