package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import b13.c;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import js4.d;

/* loaded from: classes3.dex */
public class LoaddingView extends LinearLayout implements c {

    /* renamed from: d, reason: collision with root package name */
    public TextView f135931d;

    /* renamed from: e, reason: collision with root package name */
    public ProgressBar f135932e;

    /* renamed from: f, reason: collision with root package name */
    public Animation f135933f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f135934g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f135935h;

    /* renamed from: i, reason: collision with root package name */
    public String f135936i;

    public LoaddingView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135935h = false;
        this.f135936i = "";
        a(context);
    }

    public final void a(Context context) {
        this.f135933f = AnimationUtils.loadAnimation(context, R.anim.f34757ey);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bsr, (ViewGroup) this, true);
        this.f135932e = (ProgressBar) viewInflate.findViewById(R.id.ine);
        this.f135931d = (TextView) viewInflate.findViewById(R.id.inx);
        this.f135934g = (ImageView) viewInflate.findViewById(R.id.in6);
        if (d.b()) {
            this.f135934g.setImageResource(R.drawable.c8k);
        }
        this.f135931d.setText("");
        this.f135931d.setVisibility(0);
        this.f135932e.setVisibility(0);
    }

    @Override // b13.c
    public String getPreText() {
        return this.f135936i;
    }

    public void setPreText(String str) {
        if (x8.K0(str)) {
            return;
        }
        this.f135936i = str + "\n";
    }

    public void setProgressAlwaysGone(boolean z16) {
        this.f135935h = z16;
        this.f135932e.setVisibility(8);
        this.f135931d.setVisibility(8);
    }

    @Override // b13.c
    public void setText(String str) {
        if (this.f135931d == null || this.f135932e == null || this.f135935h) {
            return;
        }
        if (x8.K0(str)) {
            this.f135931d.setText("");
            this.f135931d.setVisibility(0);
            this.f135932e.setVisibility(0);
            return;
        }
        this.f135931d.setText(str + "");
        this.f135932e.setVisibility(8);
        this.f135931d.setVisibility(0);
    }

    public LoaddingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135935h = false;
        this.f135936i = "";
        a(context);
    }
}
