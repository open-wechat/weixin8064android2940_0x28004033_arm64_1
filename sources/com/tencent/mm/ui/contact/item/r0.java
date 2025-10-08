package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class r0 implements c {

    /* renamed from: a */
    public final /* synthetic */ u0 f193999a;

    public r0(u0 u0Var) {
        this.f193999a = u0Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ck5, viewGroup, false);
        o0 o0Var = (o0) ((oh5.n) this.f193999a.M).getValue();
        kotlin.jvm.internal.o.e(o0Var, "null cannot be cast to non-null type com.tencent.mm.ui.contact.item.HeaderViewDataItem.HeaderViewHolder");
        View viewFindViewById = viewInflate.findViewById(R.id.gzk);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.RelativeLayout");
        o0Var.f193987a = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R.id.gze);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        o0Var.f193988b = (TextView) viewFindViewById2;
        float f16 = is4.a.f(context, R.dimen.j4) * is4.a.m(context);
        TextView textView = o0Var.f193988b;
        if (textView != null) {
            textView.setTextSize(0, f16);
        }
        TextView textView2 = o0Var.f193988b;
        oj.p0(textView2 != null ? textView2.getPaint() : null);
        View viewFindViewById3 = viewInflate.findViewById(R.id.chj);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.LinearLayout");
        o0Var.f193989c = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R.id.h6y);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        o0Var.f193990d = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R.id.ci2);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) viewFindViewById5;
        o0Var.f193991e = textView3;
        textView3.setTextSize(0, f16);
        View viewFindViewById6 = viewInflate.findViewById(R.id.omr);
        kotlin.jvm.internal.o.e(viewFindViewById6, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView4 = (TextView) viewFindViewById6;
        o0Var.f193992f = textView4;
        textView4.setTextSize(0, f16);
        View viewFindViewById7 = viewInflate.findViewById(R.id.d0v);
        kotlin.jvm.internal.o.e(viewFindViewById7, "null cannot be cast to non-null type android.view.View");
        o0Var.f193993g = viewFindViewById7;
        viewInflate.setTag(o0Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, d dVar) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x005f  */
    @Override // com.tencent.mm.ui.contact.item.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r11, com.tencent.mm.ui.contact.item.b r12, com.tencent.mm.ui.contact.item.d r13, boolean r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.contact.item.r0.c(android.content.Context, com.tencent.mm.ui.contact.item.b, com.tencent.mm.ui.contact.item.d, boolean, boolean):void");
    }
}
