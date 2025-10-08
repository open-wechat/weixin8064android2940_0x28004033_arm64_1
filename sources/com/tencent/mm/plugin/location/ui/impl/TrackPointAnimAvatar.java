package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class TrackPointAnimAvatar extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f136052d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f136053e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f136054f;

    /* renamed from: g, reason: collision with root package name */
    public String f136055g;

    /* renamed from: h, reason: collision with root package name */
    public Animation f136056h;

    /* renamed from: i, reason: collision with root package name */
    public Animation f136057i;

    public TrackPointAnimAvatar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136052d = context;
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(this.f136052d, R.layout.d2_, this);
        this.f136053e = (LinearLayout) viewInflate.findViewById(R.id.f39778v1);
        this.f136054f = (ImageView) viewInflate.findViewById(R.id.f39777v0);
        TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -0.5f);
        this.f136056h = translateAnimation;
        translateAnimation.setDuration(500L);
        this.f136056h.setFillAfter(true);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, -0.5f, 1, 0.0f);
        this.f136057i = translateAnimation2;
        translateAnimation2.setDuration(500L);
        this.f136057i.setFillAfter(true);
        this.f136056h.setAnimationListener(new n2(this));
        this.f136057i.setAnimationListener(new o2(this));
    }

    public void setUser(String str) {
        if (x8.K0(str)) {
            return;
        }
        this.f136055g = str;
        if (this.f136054f != null) {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga(this.f136054f, this.f136055g);
        }
    }

    public TrackPointAnimAvatar(Context context) {
        super(context);
        this.f136052d = context;
        a();
    }
}
