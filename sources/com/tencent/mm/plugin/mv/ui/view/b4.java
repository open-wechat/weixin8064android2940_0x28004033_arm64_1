package com.tencent.mm.plugin.mv.ui.view;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f142973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f142975f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SliderSeekBar f142976g;

    public b4(SliderSeekBar sliderSeekBar, int i16, int i17, int i18) {
        this.f142976g = sliderSeekBar;
        this.f142973d = i16;
        this.f142974e = i17;
        this.f142975f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        SliderSeekBar sliderSeekBar = this.f142976g;
        int i16 = sliderSeekBar.f142931o * 2;
        int i17 = this.f142973d;
        if (i17 <= i16) {
            throw new IllegalStateException("MaxExtent can not less than sliderWidth * 2");
        }
        sliderSeekBar.f142923d = true;
        int i18 = this.f142974e;
        sliderSeekBar.f142941y = i18;
        sliderSeekBar.f142925f = Math.min(i17, sliderSeekBar.getWidth() - (i18 * 2));
        sliderSeekBar.f142926g = Math.max(this.f142975f, 0);
        if (sliderSeekBar.C) {
            Drawable drawable = sliderSeekBar.f142929m;
            int i19 = sliderSeekBar.f142941y;
            drawable.setBounds(i19, 0, sliderSeekBar.f142931o + i19, sliderSeekBar.getHeight());
            Drawable drawable2 = sliderSeekBar.f142930n;
            int i26 = sliderSeekBar.f142941y + sliderSeekBar.f142925f;
            drawable2.setBounds(i26 - sliderSeekBar.f142931o, 0, i26, sliderSeekBar.getHeight());
        } else {
            Drawable drawable3 = sliderSeekBar.f142929m;
            int i27 = sliderSeekBar.f142941y;
            drawable3.setBounds(i27 - sliderSeekBar.f142931o, 0, i27, sliderSeekBar.getHeight());
            Drawable drawable4 = sliderSeekBar.f142930n;
            int i28 = sliderSeekBar.f142941y + sliderSeekBar.f142925f;
            drawable4.setBounds(i28, 0, sliderSeekBar.f142931o + i28, sliderSeekBar.getHeight());
        }
        if (sliderSeekBar.A == null && sliderSeekBar.B == null) {
            sliderSeekBar.A = new Rect(sliderSeekBar.f142929m.getBounds().left, sliderSeekBar.f142929m.getBounds().top, sliderSeekBar.f142929m.getBounds().right, sliderSeekBar.f142929m.getBounds().bottom);
            sliderSeekBar.B = new Rect(sliderSeekBar.f142930n.getBounds().left, sliderSeekBar.f142930n.getBounds().top, sliderSeekBar.f142930n.getBounds().right, sliderSeekBar.f142930n.getBounds().bottom);
        }
        sliderSeekBar.invalidate();
    }
}
