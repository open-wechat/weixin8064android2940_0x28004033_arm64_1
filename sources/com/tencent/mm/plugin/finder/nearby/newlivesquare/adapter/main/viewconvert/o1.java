package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;

/* loaded from: classes2.dex */
public class o1 extends c75.r {
    public o1(rg2.j outsideOperator) {
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6q;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.r item = (ug2.r) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.onq);
        if (textView != null) {
            textView.setText(item.f372872d.getString(1));
        }
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "live_square_column_more_card");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 25388);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = holder.itemView;
        oh5.l[] lVarArr = new oh5.l[2];
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
        lVarArr[1] = new oh5.l("live_label_type", Integer.valueOf(item.f372873e.f406996d));
        ((kq1.a) vVar).Xd(view, ph5.c1.j(lVarArr));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new n1(holder));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
