package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.List;
import nt0.kc;
import oe2.z3;
import wq4.ss0;

/* loaded from: classes2.dex */
public class d extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b4x;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    @Override // c75.r
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void h(c75.s0 holder, e item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.fvh);
        ss0 ss0Var = item.f115384d;
        String string = ss0Var.getString(3);
        if (string == null || string.length() == 0) {
            imageView.setImageResource(R.color.BW_0_Alpha_0_1);
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            z3 z3Var = new z3(ss0Var.getString(3), f40.f119622f);
            kotlin.jvm.internal.o.d(imageView);
            dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319035q));
        }
        TextView textView = (TextView) holder.n(R.id.fvm);
        TextView textView2 = (TextView) holder.n(R.id.fvj);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String string2 = ss0Var.getString(1);
        ((w90.e) xVar).getClass();
        Context context = holder.f20431e;
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
        long jF = kc.f(ss0Var.getInteger(7));
        String strM = w2.m(context, ss0Var.getInteger(7) * 1000, Boolean.TRUE);
        String string3 = context.getString(R.string.ets);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        if (jF < 31536000) {
            strM = strM + string3;
        }
        String string4 = context.getString(R.string.etl, Integer.valueOf(ss0Var.getInteger(4)));
        kotlin.jvm.internal.o.f(string4, "getString(...)");
        String string5 = context.getString(R.string.etm, strM);
        kotlin.jvm.internal.o.f(string5, "getString(...)");
        kotlin.jvm.internal.o.d(strM);
        if (strM.length() > 0) {
            string4 = string4 + ' ' + string5;
        }
        textView2.setText(string4);
        o(holder, ss0Var, i16);
    }

    public void o(c75.s0 holder, ss0 info, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(info, "info");
        fk2.x1 x1Var = fk2.x1.f230685a;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        fk2.x1.l(x1Var, itemView, "collection_card", 0, 0, ph5.c1.j(new oh5.l("collection_id", ah0.v.t(info.getLong(0))), new oh5.l("collection_location_id", Integer.valueOf(i16))), null, 44, null);
    }
}
