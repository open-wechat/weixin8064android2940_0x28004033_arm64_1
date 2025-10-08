package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import java.util.Map;
import wq4.tb2;

/* loaded from: classes.dex */
public final class uq extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e6w;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        c42.a item = (c42.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.n(R.id.tie);
        TextView textView = (TextView) holder.n(R.id.tif);
        TextView textView2 = (TextView) holder.n(R.id.tic);
        tb2 tb2Var = item.f19512d;
        oe2.z3 z3Var = new oe2.z3(tb2Var.getString(6), f40.f119622f);
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        kotlin.jvm.internal.o.d(imageView);
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.C));
        textView.setText(tb2Var.getString(1));
        textView2.setText(holder.f20431e.getString(R.string.mgw, String.valueOf(tb2Var.getInteger(3))));
        Map mapJ = ph5.c1.j(new oh5.l("native_drama_id", ah0.v.t(tb2Var.getLong(0))), new oh5.l("profile_tabid", 1));
        tq tqVar = new tq(holder);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        j42.o0.e(itemView, "native_drama_card", 0, 0, false, false, mapJ, tqVar, 30, null);
    }
}
