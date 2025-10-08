package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class f2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ long f195453d;

    /* renamed from: e */
    public final /* synthetic */ ClearCacheUI f195454e;

    public f2(ClearCacheUI clearCacheUI, long j16) {
        this.f195454e = clearCacheUI;
        this.f195453d = j16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = ClearCacheUI.f185035f;
        ClearCacheUI clearCacheUI = this.f195454e;
        clearCacheUI.getClass();
        ot4.d.b(new i2(clearCacheUI, this.f195453d), "CleanCacheUIThread");
        clearCacheUI.finish();
    }
}
