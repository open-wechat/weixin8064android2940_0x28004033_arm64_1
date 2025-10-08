package com.tencent.mm.plugin.finder.view;

import android.widget.FrameLayout;
import android.widget.SeekBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class qn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124867d;

    public qn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        this.f124867d = horizontalVideoPreviewLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f124867d;
        FinderThumbPlayerProxy finderThumbPlayerProxy = horizontalVideoPreviewLayout.f123698t;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.getLocationOnScreen(iArr);
        }
        SeekBar seekBar = new SeekBar(horizontalVideoPreviewLayout.getContext());
        FinderThumbPlayerProxy finderThumbPlayerProxy2 = horizontalVideoPreviewLayout.f123698t;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(finderThumbPlayerProxy2 != null ? finderThumbPlayerProxy2.getWidth() : 0, (int) seekBar.getContext().getResources().getDimension(R.dimen.f36459bj));
        layoutParams.setMargins(iArr[0], 0, 0, 0);
        seekBar.setPadding(0, 0, 0, 0);
        layoutParams.gravity = 80;
        seekBar.setLayoutParams(layoutParams);
        seekBar.setMax(2000);
        seekBar.setProgressDrawable(seekBar.getContext().getDrawable(R.drawable.d4l));
        seekBar.setThumbOffset(0);
        seekBar.setThumb(null);
        horizontalVideoPreviewLayout.addView(seekBar, seekBar.getLayoutParams());
        horizontalVideoPreviewLayout.L = seekBar;
        horizontalVideoPreviewLayout.f();
    }
}
