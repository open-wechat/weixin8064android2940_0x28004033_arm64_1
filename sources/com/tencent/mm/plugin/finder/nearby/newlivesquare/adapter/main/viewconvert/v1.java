package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import wq4.i52;
import wq4.x22;

/* loaded from: classes2.dex */
public class v1 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.c6t;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        ImageView imageView;
        String string2;
        ug2.r item = (ug2.r) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.itemView.setTag(Integer.valueOf(i16));
        holder.f20434h = item;
        x22 x22Var = item.f372872d;
        i52 i52Var = (i52) x22Var.getCustom(0);
        if (i52Var != null && i52Var.getInteger(0) == 0) {
            WeImageView weImageView = (WeImageView) holder.n(R.id.jr6);
            if (weImageView != null) {
                weImageView.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView = (TextView) holder.n(R.id.hnz);
        if (textView != null) {
            i52 i52Var2 = (i52) x22Var.getCustom(0);
            if (i52Var2 == null || (string2 = i52Var2.getString(1)) == null) {
                string2 = "";
            }
            textView.setText(string2);
        }
        i52 i52Var3 = (i52) x22Var.getCustom(0);
        if (i52Var3 == null || (string = i52Var3.getString(9)) == null || (imageView = (ImageView) holder.n(R.id.hny)) == null) {
            return;
        }
        oe2.p1 p1Var = oe2.p1.f319052a;
        p1Var.e().c(new oe2.z3(string, f40.f119621e), imageView, p1Var.h(oe2.o1.f319037s));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
