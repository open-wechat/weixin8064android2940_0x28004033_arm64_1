package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f150194d;

    /* renamed from: e */
    public final /* synthetic */ CategoryWithTitlePreference f150195e;

    public d(CategoryWithTitlePreference categoryWithTitlePreference, Bitmap bitmap) {
        this.f150195e = categoryWithTitlePreference;
        this.f150194d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        CategoryWithTitlePreference categoryWithTitlePreference = this.f150195e;
        categoryWithTitlePreference.M.setImageBitmap(this.f150194d);
        categoryWithTitlePreference.M.setVisibility(0);
        categoryWithTitlePreference.getClass();
    }
}
