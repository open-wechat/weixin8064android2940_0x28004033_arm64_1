package com.tencent.mm.wallet_core.ui;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.WalletErrorCodeDialogClickEvent;

/* loaded from: classes10.dex */
public class s1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f200873d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.n1 f200874e;

    public s1(WalletBaseUI walletBaseUI, com.tencent.mm.modelbase.n1 n1Var) {
        this.f200873d = walletBaseUI;
        this.f200874e = n1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        v1.a(this.f200873d);
        com.tencent.mm.modelbase.n1 n1Var = this.f200874e;
        if (n1Var == null || n1Var.getReqResp() == null) {
            return;
        }
        WalletErrorCodeDialogClickEvent walletErrorCodeDialogClickEvent = new WalletErrorCodeDialogClickEvent();
        walletErrorCodeDialogClickEvent.f52295g.f212894a = n1Var.getReqResp().getUri();
        walletErrorCodeDialogClickEvent.e();
    }
}
