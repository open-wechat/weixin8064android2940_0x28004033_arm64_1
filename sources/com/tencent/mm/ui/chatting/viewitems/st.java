package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class st extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192433b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f192434c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f192435d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f192436e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f192437f;

    /* renamed from: g, reason: collision with root package name */
    public WeImageView f192438g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192439h;

    public g0 a(View view) {
        super.create(view);
        this.f192433b = (TextView) view.findViewById(R.id.bia);
        this.f192434c = (RelativeLayout) view.findViewById(R.id.bhz);
        this.f192435d = (ImageView) view.findViewById(R.id.bht);
        this.f192436e = (TextView) view.findViewById(R.id.bi8);
        this.f192437f = (TextView) view.findViewById(R.id.bi9);
        this.f192438g = (WeImageView) view.findViewById(R.id.bhu);
        this.f192439h = (TextView) view.findViewById(R.id.bi_);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192434c;
    }
}
