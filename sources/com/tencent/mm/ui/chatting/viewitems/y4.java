package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class y4 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f193085b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f193086c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f193087d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f193088e;

    /* renamed from: f, reason: collision with root package name */
    public int f193089f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f193090g = 0;

    public y4 a(View view, boolean z16) throws Resources.NotFoundException {
        super.create(view);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.f40375br1);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f193085b = (ImageView) this.convertView.findViewById(R.id.a3o);
        this.f193086c = (TextView) this.convertView.findViewById(R.id.a3u);
        this.f193087d = (TextView) this.convertView.findViewById(R.id.a3m);
        this.f193088e = (TextView) this.convertView.findViewById(R.id.a3y);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.f193089f = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f193090g = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36410a7);
        is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36410a7);
        return this;
    }
}
