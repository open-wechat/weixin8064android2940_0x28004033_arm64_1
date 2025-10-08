package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class y6 extends g0 {

    /* renamed from: b */
    public TextView f193097b;

    /* renamed from: c */
    public TextView f193098c;

    /* renamed from: d */
    public ImageView f193099d;

    /* renamed from: e */
    public TextView f193100e;

    public final y6 a(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.f193097b = (TextView) view.findViewById(R.id.t5k);
        this.f193098c = (TextView) view.findViewById(R.id.sw3);
        this.f193099d = (ImageView) view.findViewById(R.id.swi);
        this.f193100e = (TextView) view.findViewById(R.id.sye);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        }
        return this;
    }
}
