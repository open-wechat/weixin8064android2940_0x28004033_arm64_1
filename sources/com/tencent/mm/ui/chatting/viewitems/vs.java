package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class vs extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192916b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f192917c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f192918d;

    /* renamed from: e, reason: collision with root package name */
    public Button f192919e;

    /* renamed from: f, reason: collision with root package name */
    public Button f192920f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f192921g;

    public vs a(View view, boolean z16) {
        super.create(view);
        this.f192916b = (TextView) view.findViewById(R.id.f40323bj2);
        this.f192917c = (TextView) view.findViewById(R.id.f40321bj0);
        this.f192918d = (TextView) view.findViewById(R.id.bjt);
        this.f192919e = (Button) view.findViewById(R.id.box);
        this.f192920f = (Button) view.findViewById(R.id.bow);
        this.f192921g = (ImageView) view.findViewById(R.id.f40376br2);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }
}
