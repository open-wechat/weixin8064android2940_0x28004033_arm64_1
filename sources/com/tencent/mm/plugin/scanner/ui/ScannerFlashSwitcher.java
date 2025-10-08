package com.tencent.mm.plugin.scanner.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes13.dex */
public class ScannerFlashSwitcher extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f150132d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f150133e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f150134f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f150135g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f150136h;

    public ScannerFlashSwitcher(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f150134f = false;
        c();
    }

    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerFlashSwitcher", "closeFlashStatus", null);
        this.f150135g = false;
        this.f150132d.setImageResource(R.raw.scanner_flash_open_normal);
        this.f150133e.setText(R.string.i9k);
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerFlashSwitcher", "hide", null);
        setEnabled(false);
        this.f150136h = false;
        this.f150132d.animate().alpha(0.0f).setDuration(500L);
        this.f150133e.animate().alpha(0.0f).setDuration(500L).setListener(new w3(this));
        this.f150135g = false;
    }

    public final void c() {
        ad.b(getContext()).inflate(R.layout.f45438ci3, (ViewGroup) this, true);
        this.f150132d = (ImageView) findViewById(R.id.g87);
        this.f150133e = (TextView) findViewById(R.id.g7y);
        this.f150134f = true;
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScannerFlashSwitcher", "show, isFirstShow: %s", Boolean.valueOf(this.f150134f));
        this.f150136h = true;
        if (this.f150134f) {
            this.f150132d.setAlpha(0.0f);
            this.f150133e.setAlpha(0.0f);
            setVisibility(0);
            this.f150133e.animate().alpha(1.0f).setListener(null).setDuration(500L);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new u3(this));
            valueAnimatorOfFloat.setRepeatCount(3);
            valueAnimatorOfFloat.setRepeatMode(2);
            valueAnimatorOfFloat.setDuration(500L);
            valueAnimatorOfFloat.addListener(new v3(this));
            valueAnimatorOfFloat.start();
            this.f150134f = false;
        } else {
            setVisibility(0);
            this.f150133e.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
            this.f150132d.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        }
        setEnabled(true);
    }

    public ScannerFlashSwitcher(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f150134f = false;
        c();
    }
}
