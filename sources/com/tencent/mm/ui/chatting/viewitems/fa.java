package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class fa extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f191015b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f191016c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f191017d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f191018e;

    public fa a(View view, boolean z16) {
        super.create(view);
        this.f191015b = (TextView) view.findViewById(R.id.f40361bo3);
        this.f191016c = (ImageView) view.findViewById(R.id.f40363bo5);
        this.f191017d = (TextView) view.findViewById(R.id.f40362bo4);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f191018e = (ImageView) view.findViewById(R.id.bqz);
        }
        return this;
    }
}
