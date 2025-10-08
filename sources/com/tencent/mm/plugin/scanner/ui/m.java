package com.tencent.mm.plugin.scanner.ui;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bitmap f150247d;

    /* renamed from: e */
    public final /* synthetic */ n f150248e;

    public m(n nVar, Bitmap bitmap) {
        this.f150248e = nVar;
        this.f150247d = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f150248e;
        nVar.L.setImageBitmap(this.f150247d);
        nVar.L.setBackgroundColor(0);
        com.tencent.mm.ui.base.preference.r rVar = nVar.P;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
