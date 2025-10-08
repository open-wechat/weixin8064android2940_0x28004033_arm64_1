package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class e7 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f190870b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f190871c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f190872d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f190873e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f190874f;

    public e7 a(View view, boolean z16) {
        super.create(view);
        this.f190870b = (ImageView) this.convertView.findViewById(R.id.f40329bk2);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.f40375br1);
        this.f190871c = (TextView) this.convertView.findViewById(R.id.br9);
        this.f190872d = (TextView) this.convertView.findViewById(R.id.brd);
        this.f190873e = (TextView) this.convertView.findViewById(R.id.bpv);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f190874f = (ImageView) view.findViewById(R.id.bqz);
        }
        com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return this;
    }
}
