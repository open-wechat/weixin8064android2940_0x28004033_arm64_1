package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class v0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88384d;

    public v0(WXEntryActivity wXEntryActivity) {
        this.f88384d = wXEntryActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        int i16 = WXEntryActivity.f88266z;
        WXEntryActivity wXEntryActivity = this.f88384d;
        wXEntryActivity.X6();
        wXEntryActivity.finish();
    }
}
