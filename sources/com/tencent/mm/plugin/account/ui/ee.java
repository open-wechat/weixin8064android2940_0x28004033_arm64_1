package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ee implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qu0.g f69507d;

    public ee(RegByMobileRegAIOUI regByMobileRegAIOUI, qu0.g gVar) {
        this.f69507d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        synchronized (this.f69507d) {
            try {
                rg0.j1.d().d(this.f69507d);
            } catch (Throwable unused) {
            }
        }
    }
}
