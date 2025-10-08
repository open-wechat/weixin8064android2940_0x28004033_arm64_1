package com.tencent.mm.plugin.appbrand.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class ya implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f85124d;

    public ya(di5.a aVar) {
        this.f85124d = aVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f85124d.invoke();
    }
}
