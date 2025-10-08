package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class m8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMFBLoginUI f69695d;

    public m8(MMFBLoginUI mMFBLoginUI) {
        this.f69695d = mMFBLoginUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f69695d.finish();
    }
}
