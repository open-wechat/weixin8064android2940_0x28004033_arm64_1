package com.tencent.mm.plugin.finder.view;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes.dex */
public final class vk extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f125194e;

    public vk(di5.l changeCurTypeClickCallback) {
        kotlin.jvm.internal.o.g(changeCurTypeClickCallback, "changeCurTypeClickCallback");
        this.f125194e = changeCurTypeClickCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.duf;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        String string;
        int i18;
        wk item = (wk) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        Object objX = list != null ? ph5.n0.X(list) : null;
        Integer num = objX instanceof Integer ? (Integer) objX : null;
        boolean z17 = num != null && num.intValue() == 1;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        h0Var.f292782d = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.ry8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.rhu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById4;
        kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
        View viewFindViewById5 = itemView.findViewById(R.id.rfl);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        h0Var2.f292782d = viewFindViewById5;
        if (z17) {
            ((WeImageView) viewFindViewById5).setVisibility(4);
            return;
        }
        String str = item.f125276f;
        int i19 = item.f125275e;
        if (i19 == 3) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((oe2.p3) ((oe2.r4) d05.u.f207372a.e(pp2.f5.class).c(oe2.r4.class))).M).getValue()).a(new oe2.w(str, null, 2, null));
            cVarA.f247285d = new tk(holder, h0Var);
            cVarA.f();
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            p1Var.l().c(new oe2.w(str, null, 2, null), (ImageView) h0Var.f292782d, p1Var.h(oe2.o1.f319033o));
        }
        textView.setText(item.f125274d);
        if (i19 == 1) {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.msc);
            kotlin.jvm.internal.o.d(string);
        } else if (i19 != 3) {
            string = "";
        } else {
            string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.msa);
            kotlin.jvm.internal.o.d(string);
        }
        if (string.length() == 0) {
            textView2.setVisibility(8);
            i18 = 0;
        } else {
            i18 = 0;
            textView2.setVisibility(0);
            textView2.setText(string);
        }
        if (i19 == xl.f125344b) {
            textView3.setVisibility(i18);
            ((WeImageView) h0Var2.f292782d).setVisibility(i18);
        } else {
            textView3.setVisibility(8);
            ((WeImageView) h0Var2.f292782d).setVisibility(4);
        }
        holder.itemView.setOnClickListener(new uk(h0Var2, this, item));
    }
}
