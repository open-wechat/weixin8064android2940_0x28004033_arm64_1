package com.tencent.mm.plugin.finder.ui;

import android.graphics.Bitmap;

/* loaded from: classes13.dex */
public final class yc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSelectCoverUI f122281d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f122282e;

    public yc(FinderSelectCoverUI finderSelectCoverUI, Bitmap bitmap) {
        this.f122281d = finderSelectCoverUI;
        this.f122282e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSelectCoverUI finderSelectCoverUI = this.f122281d;
        finderSelectCoverUI.Z = true;
        Bitmap imgBitmap = this.f122282e;
        kotlin.jvm.internal.o.f(imgBitmap, "$imgBitmap");
        FinderSelectCoverUI.V6(finderSelectCoverUI, imgBitmap);
    }
}
