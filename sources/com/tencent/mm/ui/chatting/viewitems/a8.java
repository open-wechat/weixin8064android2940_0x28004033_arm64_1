package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a8 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f190583b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f190584c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f190585d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f190586e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f190587f;

    public a8 a(View view, boolean z16) {
        super.create(view);
        this.f190583b = (TextView) view.findViewById(R.id.f40361bo3);
        this.f190584c = (ImageView) view.findViewById(R.id.f40363bo5);
        this.f190585d = (TextView) view.findViewById(R.id.f40362bo4);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f190587f = (TextView) view.findViewById(R.id.bnm);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f190586e = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }
}
