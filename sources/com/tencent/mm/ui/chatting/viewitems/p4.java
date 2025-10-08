package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;

/* loaded from: classes7.dex */
public class p4 extends g0 {

    /* renamed from: b */
    public CdnImageView f192035b;

    /* renamed from: c */
    public TextView f192036c;

    /* renamed from: d */
    public TextView f192037d;

    /* renamed from: e */
    public TextView f192038e;

    /* renamed from: f */
    public View f192039f;

    /* renamed from: g */
    public ImageView f192040g;

    /* renamed from: h */
    public ImageView f192041h;

    /* renamed from: i */
    public int f192042i = 0;

    /* renamed from: j */
    public int f192043j = 0;

    public p4 a(View view, boolean z16) throws Resources.NotFoundException {
        super.create(view);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.br1);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f192035b = (CdnImageView) this.convertView.findViewById(R.id.a3o);
        this.f192036c = (TextView) this.convertView.findViewById(R.id.a3u);
        this.f192037d = (TextView) this.convertView.findViewById(R.id.a3m);
        this.f192038e = (TextView) this.convertView.findViewById(R.id.a3y);
        this.f192039f = this.convertView.findViewById(R.id.a3n);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.f192040g = (ImageView) this.convertView.findViewById(R.id.bma);
        this.f192041h = (ImageView) this.convertView.findViewById(R.id.bmb);
        this.f192042i = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f192043j = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.a7);
        is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.a7);
        return this;
    }
}
