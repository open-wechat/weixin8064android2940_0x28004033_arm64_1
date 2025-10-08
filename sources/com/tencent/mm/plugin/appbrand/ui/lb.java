package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class lb implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f84621d;

    public lb(di5.a aVar) {
        this.f84621d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f84621d.invoke();
    }
}
