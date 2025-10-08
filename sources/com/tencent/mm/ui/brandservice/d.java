package com.tencent.mm.ui.brandservice;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BrandServiceNotifyUI f186427d;

    public d(BrandServiceNotifyUI brandServiceNotifyUI) {
        this.f186427d = brandServiceNotifyUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f186427d.f186420v = true;
    }
}
