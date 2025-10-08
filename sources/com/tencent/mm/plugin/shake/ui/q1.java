package com.tencent.mm.plugin.shake.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class q1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f152574d;

    /* renamed from: e */
    public final /* synthetic */ TVThumbPreference f152575e;

    public q1(TVThumbPreference tVThumbPreference, Bitmap bitmap) {
        this.f152575e = tVThumbPreference;
        this.f152574d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        TVThumbPreference tVThumbPreference = this.f152575e;
        tVThumbPreference.M.setImageBitmap(this.f152574d);
        com.tencent.mm.ui.base.preference.r rVar = tVThumbPreference.N;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
