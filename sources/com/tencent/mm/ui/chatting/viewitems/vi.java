package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class vi extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f192883b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192884c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f192885d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192886e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192887f;

    /* renamed from: g, reason: collision with root package name */
    public int f192888g;

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.f192883b = (ImageView) view.findViewById(R.id.f40329bk2);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f192884c = (TextView) view.findViewById(R.id.br9);
        this.f192885d = (TextView) view.findViewById(R.id.brd);
        this.f192886e = (TextView) view.findViewById(R.id.bpv);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.clickArea = view.findViewById(R.id.bkg);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f192887f = (ImageView) view.findViewById(R.id.f40302sj1);
        if (!z16) {
            this.stateIV = (ImageView) view.findViewById(R.id.bqx);
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        }
        this.f192888g = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return this;
    }
}
