package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class tm extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192728b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192729c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f192730d;

    /* renamed from: e, reason: collision with root package name */
    public View f192731e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192732f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f192733g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192734h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f192735i;

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f192728b = (TextView) view.findViewById(R.id.br9);
        this.f192729c = (TextView) view.findViewById(R.id.brd);
        this.f192730d = (TextView) view.findViewById(R.id.bkl);
        this.clickArea = view.findViewById(R.id.bkg);
        this.f192735i = (TextView) view.findViewById(R.id.bpd);
        this.f192731e = view.findViewById(R.id.blw);
        this.f192732f = (ImageView) view.findViewById(R.id.bgh);
        this.f192733g = (ImageView) view.findViewById(R.id.blx);
        this.f192734h = (TextView) view.findViewById(R.id.bgi);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }
}
