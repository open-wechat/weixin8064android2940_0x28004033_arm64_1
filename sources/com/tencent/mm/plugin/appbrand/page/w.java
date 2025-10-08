package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class w extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f82082d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f82083e;

    /* renamed from: f, reason: collision with root package name */
    public Button f82084f;

    public w(Context context, ge.n nVar) {
        super(context);
        View.inflate(getContext(), R.layout.f44121ep, this);
        this.f82082d = (ImageView) findViewById(R.id.f39849wu);
        this.f82083e = (TextView) findViewById(R.id.f39851ww);
        this.f82084f = (Button) findViewById(R.id.f39848wt);
        this.f82083e.setText(getResources().getString(R.string.goi, nVar.i0().f258266d));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f82082d.getLayoutParams();
        if ((nVar.P() == null || nVar.P().a() == null || !"custom".equalsIgnoreCase(nVar.P().a().f258318c)) ? false : true) {
            layoutParams.topMargin = is4.a.f(getContext(), R.dimen.f36861mj);
            this.f82082d.setLayoutParams(layoutParams);
            requestLayout();
        }
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        this.f82082d.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        wt0.d0.f417016a.b(this.f82082d, nVar.i0().f258268f, ((com.tencent.mm.plugin.appbrand.widget.h0) nVar.i1(com.tencent.mm.plugin.appbrand.widget.h0.class)).T5(), wt0.q0.f417042d);
        this.f82084f.setVisibility(8);
        setBackgroundColor(-1);
    }
}
