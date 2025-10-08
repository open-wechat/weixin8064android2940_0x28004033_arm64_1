package com.tencent.mm.plugin.base.stub;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public class x0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88398d;

    public x0(WXEntryActivity wXEntryActivity) {
        this.f88398d = wXEntryActivity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f88398d.finish();
    }
}
