package com.tencent.mm.plugin.shake.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f152569d;

    /* renamed from: e */
    public final /* synthetic */ TVThumbPreference f152570e;

    public p1(TVThumbPreference tVThumbPreference, Bitmap bitmap) {
        this.f152570e = tVThumbPreference;
        this.f152569d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        TVThumbPreference tVThumbPreference = this.f152570e;
        tVThumbPreference.L.setImageBitmap(this.f152569d);
        com.tencent.mm.ui.base.preference.r rVar = tVThumbPreference.N;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
