package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.widget.TingCategoryView;

/* loaded from: classes7.dex */
public class yf extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TingCategoryView f193122b;

    public static void b(a0 a0Var, yf yfVar, com.tencent.mm.storage.i8 i8Var, boolean z16, com.tencent.mm.ui.chatting.adapter.q qVar, nx4.c cVar, String str) {
        if (yfVar == null) {
            return;
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        TingCategoryView tingCategoryView = yfVar.f193122b;
        TextView textView = tingCategoryView.f164886i;
        if (textView == null) {
            kotlin.jvm.internal.o.o("mTingCategoryTitle");
            throw null;
        }
        textView.setMaxLines(2);
        TextView textView2 = tingCategoryView.f164887m;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("mTingCategoryDesc");
            throw null;
        }
        textView2.setMaxLines(1);
        TextView textView3 = tingCategoryView.f164886i;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("mTingCategoryTitle");
            throw null;
        }
        textView3.setText("");
        TextView textView4 = tingCategoryView.f164887m;
        if (textView4 == null) {
            kotlin.jvm.internal.o.o("mTingCategoryDesc");
            throw null;
        }
        textView4.setText("");
        ImageView imageView = tingCategoryView.f164884g;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("mTingCategoryCover");
            throw null;
        }
        imageView.setImageResource(((s74.m0) ((qa0.t) bv4.n0.c(qa0.t.class))).Ba());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingCategoryItemHolder", "null == content", null);
            return;
        }
        if (93 == qVarU.f347435i) {
            x74.a aVar = (x74.a) qVarU.x(x74.a.class);
            yfVar.f193122b.setContainerBackgroundColor(cVar.g().getResources().getColor(R.color.BW_100));
            yfVar.f193122b.g(x74.d.b(cVar.g(), aVar, qVarU, i8Var));
            yfVar.clickArea.setTag(new gt(i8Var, cVar.B(), yfVar, null));
            yfVar.clickArea.setOnClickListener(a0Var.s(cVar));
            yfVar.clickArea.setOnLongClickListener(a0Var.q(cVar));
            yfVar.clickArea.setOnTouchListener(((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1);
        }
    }

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.f193122b = (TingCategoryView) view.findViewById(R.id.f40377br3);
        this.clickArea = view.findViewById(R.id.bkg);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        if (!z16) {
        }
        return this;
    }
}
