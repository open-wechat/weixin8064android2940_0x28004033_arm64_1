package com.tencent.mm.plugin.collect.reward.ui;

import android.content.DialogInterface;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f90885d;

    public h(i iVar) {
        this.f90885d = iVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        i iVar = this.f90885d;
        if (((WalletBaseUI) iVar.f90889b).mKindaEnable) {
            iVar.f90889b.hideLoading();
        }
    }
}
