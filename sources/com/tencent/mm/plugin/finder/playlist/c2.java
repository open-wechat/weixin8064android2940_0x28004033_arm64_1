package com.tencent.mm.plugin.finder.playlist;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.List;
import nt0.kc;
import wq4.al2;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class c2 extends d {
    @Override // com.tencent.mm.plugin.finder.playlist.d, c75.r
    public int e() {
        return R.layout.b4y;
    }

    @Override // com.tencent.mm.plugin.finder.playlist.d, c75.r
    /* renamed from: n */
    public void h(c75.s0 holder, e item, int i16, int i17, boolean z16, List list) {
        String username;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        TextView textView = (TextView) holder.n(R.id.fvj);
        ss0 ss0Var = item.f115384d;
        long jF = kc.f(ss0Var.getInteger(7));
        Boolean bool = Boolean.TRUE;
        Context context = holder.f20431e;
        String strM = w2.m(context, ss0Var.getInteger(7) * 1000, bool);
        String string = context.getString(R.string.ets);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (jF < 31536000) {
            strM = strM + string;
        }
        String string2 = context.getString(R.string.etl, Integer.valueOf(ss0Var.getInteger(4)));
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = context.getString(R.string.etm, strM);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        kotlin.jvm.internal.o.d(strM);
        if ((strM.length() > 0) && jF <= 604800) {
            string2 = string2 + ' ' + string3;
        }
        textView.setText(string2);
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        com.tencent.mm.plugin.finder.profile.uic.n2 n2Var = (com.tencent.mm.plugin.finder.profile.uic.n2) zVar.a((AppCompatActivity) context).e(com.tencent.mm.plugin.finder.profile.uic.n2.class);
        if (n2Var == null || (username = n2Var.getUsername()) == null) {
            username = "";
        }
        View viewN = holder.n(R.id.d1y);
        ViewGroup.LayoutParams layoutParams = viewN.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams2 != null) {
            if (item.f115385e == item.f115386f - 1) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                marginLayoutParams2.leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36511cs);
            } else {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                marginLayoutParams2.leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.f36476bw);
            }
            marginLayoutParams = marginLayoutParams2;
        }
        viewN.setLayoutParams(marginLayoutParams);
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        lq1.a.h(itemView, "profile_collection_card");
        View itemView2 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView2, "itemView");
        lq1.a.a(itemView2, new b2(al2VarJ3, item, username, holder));
        View itemView3 = holder.itemView;
        kotlin.jvm.internal.o.f(itemView3, "itemView");
        lq1.a.k(itemView3, 40, 25496);
    }
}
