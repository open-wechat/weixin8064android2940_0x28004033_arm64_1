package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class sc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122069d;

    public sc(FinderSelectCoverUI finderSelectCoverUI) {
        this.f122069d = finderSelectCoverUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = FinderSelectCoverUI.H1;
        FinderSelectCoverUI finderSelectCoverUI = this.f122069d;
        Bitmap bitmapX6 = finderSelectCoverUI.X6();
        if (bitmapX6 != null) {
            finderSelectCoverUI.Z = true;
            FinderSelectCoverUI.V6(finderSelectCoverUI, bitmapX6);
        }
    }
}
