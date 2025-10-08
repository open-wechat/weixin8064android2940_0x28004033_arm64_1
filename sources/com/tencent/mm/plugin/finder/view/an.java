package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class an implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f123823d;

    public an(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        this.f123823d = horizontalVideoPreviewLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f123823d;
        horizontalVideoPreviewLayout.getIconLayout().getLocationOnScreen(iArr);
        horizontalVideoPreviewLayout.getTopMask().getLayoutParams().height = horizontalVideoPreviewLayout.getIconLayout().getHeight() + iArr[1] + ((int) horizontalVideoPreviewLayout.getContext().getResources().getDimension(R.dimen.f36535df));
    }
}
