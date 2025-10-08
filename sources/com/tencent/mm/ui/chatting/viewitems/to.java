package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class to extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192740b;

    /* renamed from: c, reason: collision with root package name */
    public View f192741c;

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f192740b = (TextView) view.findViewById(R.id.bkl);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f192741c = view.findViewById(R.id.bo9);
        if (!z16) {
            this.stateIV = (ImageView) view.findViewById(R.id.bqx);
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        }
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192741c;
    }
}
