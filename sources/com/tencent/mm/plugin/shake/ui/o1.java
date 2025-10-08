package com.tencent.mm.plugin.shake.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class o1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f152564d;

    /* renamed from: e */
    public final /* synthetic */ TVThumbPreference f152565e;

    public o1(TVThumbPreference tVThumbPreference, Bitmap bitmap) {
        this.f152565e = tVThumbPreference;
        this.f152564d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        TVThumbPreference tVThumbPreference = this.f152565e;
        tVThumbPreference.K.setImageBitmap(this.f152564d);
        com.tencent.mm.ui.base.preference.r rVar = tVThumbPreference.N;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
