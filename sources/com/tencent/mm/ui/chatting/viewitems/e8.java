package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class e8 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f190875b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f190876c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f190877d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f190878e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f190879f;

    public e8 a(View view, boolean z16) {
        super.create(view);
        this.f190875b = (ImageView) view.findViewById(R.id.e_f);
        this.f190876c = (TextView) view.findViewById(R.id.fux);
        this.f190877d = (ImageView) view.findViewById(R.id.ei8);
        this.f190878e = (TextView) view.findViewById(R.id.ei9);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f190879f = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }
}
