package com.tencent.mm.plugin.nearby.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class y0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143400d;

    public y0(NearbySayHiListUI nearbySayHiListUI) {
        this.f143400d = nearbySayHiListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rg0.j1.u().d().w(4104, Boolean.TRUE);
        NearbySayHiListUI nearbySayHiListUI = this.f143400d;
        nearbySayHiListUI.setResult(-1);
        nearbySayHiListUI.finish();
    }
}
