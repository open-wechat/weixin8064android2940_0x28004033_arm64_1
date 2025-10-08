package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class n6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PaylistAAUI f68540d;

    public n6(PaylistAAUI paylistAAUI) {
        this.f68540d = paylistAAUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.x3.i(new m6(this), 500L);
    }
}
