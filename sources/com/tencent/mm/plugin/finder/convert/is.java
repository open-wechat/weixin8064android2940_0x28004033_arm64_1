package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.profile.uic.FinderProfileUiStyleUIC;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.LinkedList;
import java.util.List;
import wq4.cu2;

/* loaded from: classes2.dex */
public final class is extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.b7c;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.b5 item = (sf2.b5) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.f42749l75);
        cu2 cu2Var = item.f355273d;
        LinkedList list2 = cu2Var.getList(2);
        kotlin.jvm.internal.o.f(list2, "getImg_urls(...)");
        Object objY = ph5.n0.Y(list2, 0);
        if (viewN != null && objY != null) {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.f().c(new oe2.z3((String) objY, f40.f119622f), (ImageView) viewN, p1Var.h(oe2.o1.C));
        }
        String strSa = ((dz0.p7) ((v52.d5) bv4.n0.c(v52.d5.class))).sa(cu2Var.getInteger(5));
        TextView textView = (TextView) holder.n(R.id.l7i);
        if (textView != null) {
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eef, strSa));
        }
        TextView textView2 = (TextView) holder.n(R.id.l6o);
        if (textView2 != null) {
            textView2.setText(cu2Var.getString(1));
        }
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((FinderProfileUiStyleUIC) zVar.a((AppCompatActivity) context).a(FinderProfileUiStyleUIC.class)).o1()) {
            View viewN2 = holder.n(R.id.l6n);
            if (viewN2 != null) {
                viewN2.setBackgroundResource(R.color.f35355w);
            }
            TextView textView3 = (TextView) holder.n(R.id.l6o);
            if (textView3 != null) {
                textView3.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
            }
            TextView textView4 = (TextView) holder.n(R.id.l7i);
            if (textView4 != null) {
                textView4.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9_Night_Mode));
            }
        } else {
            View viewN3 = holder.n(R.id.l6n);
            if (viewN3 != null) {
                viewN3.setBackgroundResource(R.color.aaw);
            }
            TextView textView5 = (TextView) holder.n(R.id.l6o);
            if (textView5 != null) {
                textView5.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
            }
            TextView textView6 = (TextView) holder.n(R.id.l7i);
            if (textView6 != null) {
                textView6.setTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_9));
            }
        }
        View viewN4 = holder.n(R.id.lam);
        if (viewN4 != null) {
            viewN4.setTag(R.id.e7k, cu2Var.getString(1));
            viewN4.setTag(R.id.e7h, strSa);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.l7i);
        if (textView != null) {
            j42.n.b(textView, false);
        }
    }
}
