package com.tencent.mm.plugin.wallet_index.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l f171152d;

    public m(l lVar) {
        this.f171152d = lVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l lVar = this.f171152d;
        lVar.f171149c.setResult(0);
        lVar.f171149c.finish();
    }
}
