package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class g2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ClearCacheUI f195522d;

    public g2(ClearCacheUI clearCacheUI) {
        this.f195522d = clearCacheUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f195522d.finish();
    }
}
