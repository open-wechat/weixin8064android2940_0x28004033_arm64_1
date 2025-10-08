package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class eh implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToFacebookRedirectUI f69511d;

    public eh(ShareToFacebookRedirectUI shareToFacebookRedirectUI) {
        this.f69511d = shareToFacebookRedirectUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ShareToFacebookRedirectUI shareToFacebookRedirectUI = this.f69511d;
        Intent intent = new Intent(shareToFacebookRedirectUI.getContext(), (Class<?>) MMFBAuthUI.class);
        intent.putExtra("is_force_unbind", true);
        shareToFacebookRedirectUI.getContext().startActivityForResult(intent, 0);
    }
}
