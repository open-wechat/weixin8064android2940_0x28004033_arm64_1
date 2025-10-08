package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class pe extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f192061b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192062c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f192063d;

    /* renamed from: e, reason: collision with root package name */
    public View f192064e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192065f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f192066g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192067h;

    /* renamed from: i, reason: collision with root package name */
    public int f192068i = 0;

    /* renamed from: j, reason: collision with root package name */
    public boolean f192069j = false;

    public pe a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.f40375br1);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f192064e = this.convertView.findViewById(R.id.gbh);
        this.f192065f = (ImageView) this.convertView.findViewById(R.id.d0v);
        this.f192066g = (TextView) this.convertView.findViewById(R.id.a46);
        this.f192067h = (TextView) this.convertView.findViewById(R.id.a47);
        this.f192061b = (ImageView) this.convertView.findViewById(R.id.f39996a45);
        this.f192062c = (TextView) this.convertView.findViewById(R.id.f39995a44);
        this.f192063d = (TextView) this.convertView.findViewById(R.id.a48);
        this.f192068i = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.ui.oj.o0(this.f192063d.getPaint(), 0.8f);
        return this;
    }
}
