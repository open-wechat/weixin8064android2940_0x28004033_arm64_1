package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.SeekBar;

/* loaded from: classes10.dex */
public final class tc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122116e;

    public tc(FinderSelectCoverUI finderSelectCoverUI, Bitmap bitmap) {
        this.f122115d = finderSelectCoverUI;
        this.f122116e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSelectCoverUI finderSelectCoverUI = this.f122115d;
        SeekBar seekBar = finderSelectCoverUI.C;
        if (seekBar == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        seekBar.setVisibility(0);
        if (finderSelectCoverUI.G1) {
            SeekBar seekBar2 = finderSelectCoverUI.C;
            if (seekBar2 == null) {
                kotlin.jvm.internal.o.o("seekBar");
                throw null;
            }
            seekBar2.setProgressDrawable(new BitmapDrawable(finderSelectCoverUI.getResources(), this.f122116e));
            finderSelectCoverUI.G1 = false;
            return;
        }
        SeekBar seekBar3 = finderSelectCoverUI.C;
        if (seekBar3 == null) {
            kotlin.jvm.internal.o.o("seekBar");
            throw null;
        }
        Drawable progressDrawable = seekBar3.getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.invalidateSelf();
        }
    }
}
