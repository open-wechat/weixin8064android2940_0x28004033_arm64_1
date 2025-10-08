package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class mh implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SimpleLoginUI f69706d;

    public mh(SimpleLoginUI simpleLoginUI) {
        this.f69706d = simpleLoginUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f69706d.f69357n = null;
    }
}
