package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s6 extends g0 {

    /* renamed from: b */
    public TextView f192373b;

    /* renamed from: c */
    public pp2.a6 f192374c;

    /* renamed from: d */
    public ImageView f192375d;

    public s6 a(View view, boolean z16) {
        super.create(view);
        this.f192373b = (TextView) view.findViewById(R.id.bo3);
        pp2.a6 a6Var = (pp2.a6) view.findViewById(R.id.dz4);
        this.f192374c = a6Var;
        a6Var.setItemViewWidth(is4.a.b(view.getContext(), 98));
        this.userTV = (TextView) view.findViewById(R.id.brc);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f192375d = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return (View) this.f192374c;
    }
}
