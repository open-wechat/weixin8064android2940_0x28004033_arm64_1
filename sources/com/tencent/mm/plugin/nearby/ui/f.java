package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class f implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f143309d;

    public f(g gVar) {
        this.f143309d = gVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f143309d.f143312d.f143333h);
    }
}
