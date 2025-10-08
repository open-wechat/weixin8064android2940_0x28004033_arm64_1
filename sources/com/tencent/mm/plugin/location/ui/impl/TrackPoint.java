package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.location_soso.ViewManager;

/* loaded from: classes13.dex */
public class TrackPoint extends LinearLayout {

    /* renamed from: d */
    public final Context f136042d;

    /* renamed from: e */
    public FrameLayout f136043e;

    /* renamed from: f */
    public ImageView f136044f;

    /* renamed from: g */
    public double f136045g;

    /* renamed from: h */
    public String f136046h;

    /* renamed from: i */
    public final double f136047i;

    /* renamed from: m */
    public final double f136048m;

    /* renamed from: n */
    public final double f136049n;

    /* renamed from: o */
    public final double f136050o;

    /* renamed from: p */
    public final ViewManager f136051p;

    public TrackPoint(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136045g = 0.0d;
        this.f136047i = -1.0d;
        this.f136048m = -1.0d;
        this.f136049n = -1.0d;
        this.f136050o = -1.0d;
        this.f136042d = context;
        b(0);
    }

    public void a() {
        this.f136043e.setVisibility(4);
        ViewManager viewManager = this.f136051p;
        if (viewManager != null) {
            viewManager.toggleViewVisible(this.f136043e);
        }
    }

    public final void b(int i16) {
        Context context = this.f136042d;
        this.f136043e = (FrameLayout) View.inflate(context, R.layout.d2_, null);
        ImageView imageView = new ImageView(context);
        this.f136044f = imageView;
        if (i16 > 0) {
            imageView.setImageResource(i16);
        } else {
            imageView.setImageResource(R.drawable.cja);
        }
        this.f136044f.setBackgroundResource(R.drawable.ap3);
        this.f136044f.setFocusable(true);
        this.f136044f.setFocusableInTouchMode(true);
    }

    public double getHeading() {
        return this.f136045g;
    }

    public double getLatOffest() {
        return this.f136047i - this.f136049n;
    }

    public double getLongOffset() {
        return this.f136048m - this.f136050o;
    }

    public void setAvatar(String str) {
        if (str.equals(this.f136046h)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackPoint", "skip this set avatar", null);
            return;
        }
        this.f136046h = str;
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ga((ImageView) this.f136043e.findViewById(R.id.v0), str);
        ViewManager viewManager = this.f136051p;
        if (viewManager != null) {
            viewManager.updateMarkerView(this.f136043e);
        }
    }

    public void setHeading(double d16) {
        this.f136045g = d16;
    }

    public void setOnAvatarOnClickListener(View.OnClickListener onClickListener) {
    }

    public void setOnLocationOnClickListener(View.OnClickListener onClickListener) {
    }

    public TrackPoint(Context context, ViewManager viewManager) {
        super(context);
        this.f136045g = 0.0d;
        this.f136047i = -1.0d;
        this.f136048m = -1.0d;
        this.f136049n = -1.0d;
        this.f136050o = -1.0d;
        this.f136042d = context;
        this.f136051p = viewManager;
        b(0);
    }

    public TrackPoint(Context context, ViewManager viewManager, int i16) {
        super(context);
        this.f136045g = 0.0d;
        this.f136047i = -1.0d;
        this.f136048m = -1.0d;
        this.f136049n = -1.0d;
        this.f136050o = -1.0d;
        this.f136042d = context;
        this.f136051p = viewManager;
        b(i16);
    }
}
