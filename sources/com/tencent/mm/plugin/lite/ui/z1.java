package com.tencent.mm.plugin.lite.ui;

import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class z1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f135843d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppSheetUI f135844e;

    public z1(WeakReference weakReference, WxaLiteAppSheetUI wxaLiteAppSheetUI) {
        this.f135843d = weakReference;
        this.f135844e = wxaLiteAppSheetUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((WxaLiteAppSheetUI) this.f135843d.get()) != null) {
            super/*com.tencent.mm.hellhoundlib.activities.HellActivity*/.finish();
        }
    }
}
