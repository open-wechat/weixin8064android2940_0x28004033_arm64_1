package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.tinker.loader.shareutil.ShareConstants;

/* loaded from: classes10.dex */
public class m0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200847d;

    public m0(WalletBaseUI walletBaseUI) {
        this.f200847d = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.a.c(this.f200847d, null, ShareConstants.ERROR_LOAD_GET_INTENT_FAIL);
    }
}
