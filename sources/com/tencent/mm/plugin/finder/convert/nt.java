package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import wq4.sw0;

/* loaded from: classes.dex */
public final class nt extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b8m;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        sf2.v item = (sf2.v) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.mhu);
        TextView textView = (TextView) holder.n(R.id.mhy);
        TextView textView2 = (TextView) holder.n(R.id.mhx);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        sw0 sw0Var = item.f355627d;
        String string = sw0Var.getString(5);
        if (string == null) {
            string = "";
        }
        oe2.z3 z3Var = new oe2.z3(string, f40.f119621e);
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319025d));
        textView.setText(sw0Var.getString(2));
        String string2 = holder.itemView.getResources().getString(R.string.ciz, com.tencent.mm.plugin.finder.assist.w2.g(2, sw0Var.getInteger(4)));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        textView2.setText(string2);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
