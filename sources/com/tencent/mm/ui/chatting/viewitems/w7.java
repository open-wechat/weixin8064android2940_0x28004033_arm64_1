package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class w7 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f192941b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192942c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192943d;

    public final w7 a(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.f192941b = (ImageView) view.findViewById(R.id.e_f);
        this.f192942c = (TextView) view.findViewById(R.id.fux);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f192943d = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }
}
