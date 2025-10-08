package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import b13.f;
import bv4.n0;
import c13.h;
import com.tencent.mm.R;
import n20.e;
import o20.g;
import ru0.c;
import ru0.p;

/* loaded from: classes13.dex */
public class MyLocationButton extends FrameLayout {

    /* renamed from: d */
    public final Context f135937d;

    /* renamed from: e */
    public ImageButton f135938e;

    /* renamed from: f */
    public LinearLayout f135939f;

    /* renamed from: g */
    public h f135940g;

    /* renamed from: h */
    public boolean f135941h;

    /* renamed from: i */
    public final c f135942i;

    public MyLocationButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135941h = true;
        this.f135942i = new f(this);
        this.f135937d = context;
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(this.f135937d, R.layout.c5t, this);
        this.f135938e = (ImageButton) viewInflate.findViewById(R.id.in1);
        this.f135939f = (LinearLayout) viewInflate.findViewById(R.id.lbl);
    }

    public ImageButton getMyLocationBtn() {
        return this.f135938e;
    }

    public LinearLayout getProgressBar() {
        return this.f135939f;
    }

    public void setAnimToSelf(boolean z16) {
        this.f135941h = z16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f135938e.setOnClickListener(onClickListener);
    }

    public void setProgressBar(h hVar) {
        this.f135940g = hVar;
        this.f135939f.setVisibility(0);
        this.f135938e.setVisibility(8);
        ((e) ((g) n0.c(g.class))).getClass();
        p.d().h(this.f135942i, true);
    }

    public MyLocationButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135941h = true;
        this.f135942i = new f(this);
        this.f135937d = context;
        a();
    }
}
