package com.tencent.mm.plugin.mmsight.segment;

import android.graphics.Rect;

/* loaded from: classes13.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f140234e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f140235f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SliderSeekBar f140236g;

    public i1(SliderSeekBar sliderSeekBar, int i16, int i17, int i18) {
        this.f140236g = sliderSeekBar;
        this.f140233d = i16;
        this.f140234e = i17;
        this.f140235f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        SliderSeekBar sliderSeekBar = this.f140236g;
        int i16 = sliderSeekBar.f140145p * 2;
        int i17 = this.f140233d;
        if (i17 <= i16) {
            throw new IllegalStateException("MaxExtent can not less than sliderWidth * 2");
        }
        sliderSeekBar.f140137e = true;
        int i18 = this.f140234e;
        sliderSeekBar.f140155z = i18;
        sliderSeekBar.f140139g = Math.min(i17, sliderSeekBar.getWidth() - (i18 * 2));
        sliderSeekBar.f140140h = Math.max(this.f140235f, 0);
        sliderSeekBar.e();
        if (sliderSeekBar.B == null && sliderSeekBar.C == null) {
            sliderSeekBar.B = new Rect(sliderSeekBar.f140143n.getBounds().left, sliderSeekBar.f140143n.getBounds().top, sliderSeekBar.f140143n.getBounds().right, sliderSeekBar.f140143n.getBounds().bottom);
            sliderSeekBar.C = new Rect(sliderSeekBar.f140144o.getBounds().left, sliderSeekBar.f140144o.getBounds().top, sliderSeekBar.f140144o.getBounds().right, sliderSeekBar.f140144o.getBounds().bottom);
        }
        sliderSeekBar.invalidate();
    }
}
