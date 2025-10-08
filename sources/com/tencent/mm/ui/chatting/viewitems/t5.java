package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class t5 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public View f192627b;

    /* renamed from: c, reason: collision with root package name */
    public View f192628c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192629d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192630e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f192631f;

    /* renamed from: g, reason: collision with root package name */
    public View f192632g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192633h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f192634i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f192635j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f192636k;

    public t5 a(View view) {
        super.create(view);
        this.f192627b = view.findViewById(R.id.f42596kp1);
        this.f192628c = view.findViewById(R.id.che);
        this.f192629d = (ImageView) view.findViewById(R.id.f39963a15);
        this.f192630e = (TextView) view.findViewById(R.id.a1o);
        this.f192631f = (TextView) view.findViewById(R.id.a1w);
        this.f192632g = view.findViewById(R.id.pl6);
        this.f192633h = (TextView) view.findViewById(R.id.f42660ky4);
        this.f192634i = (ImageView) view.findViewById(R.id.kxt);
        this.f192635j = (TextView) view.findViewById(R.id.f43854pl3);
        this.f192636k = (TextView) view.findViewById(R.id.ata);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192628c;
    }
}
