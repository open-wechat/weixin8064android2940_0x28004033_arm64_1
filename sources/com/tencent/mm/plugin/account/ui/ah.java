package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ah implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToFacebookRedirectUI f69418d;

    public ah(ShareToFacebookRedirectUI shareToFacebookRedirectUI) {
        this.f69418d = shareToFacebookRedirectUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f69418d.finish();
    }
}
