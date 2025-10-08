package com.tencent.mm.plugin.nearby.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f143304d;

    public d(l lVar) {
        this.f143304d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().w(4104, Boolean.FALSE);
        l lVar = this.f143304d;
        oo4.a.a(lVar.f143330e, new Intent());
        ((Activity) lVar.f143330e).finish();
    }
}
