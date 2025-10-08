package com.tencent.mm.plugin.scanner.ui;

import android.view.MenuItem;

/* loaded from: classes11.dex */
public class v2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150318d;

    public v2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150318d = scanTranslationCaptureUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ScanTranslationCaptureUI.T;
        this.f150318d.N6();
        return true;
    }
}
