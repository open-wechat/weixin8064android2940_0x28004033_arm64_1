package pe4;

import android.content.DialogInterface;
import android.os.Bundle;
import com.tencent.mm.wallet_core.ui.WalletBaseUI;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f326763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WalletBaseUI f326764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f326765f;

    public f(u uVar, int i16, WalletBaseUI walletBaseUI) {
        this.f326765f = uVar;
        this.f326763d = i16;
        this.f326764e = walletBaseUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        u uVar = this.f326765f;
        uVar.f200444c.putInt("key_pay_flag", 3);
        uVar.f200444c.putInt("key_err_code", this.f326763d);
        Bundle bundle = uVar.f200444c;
        WalletBaseUI walletBaseUI = this.f326764e;
        uVar.o(walletBaseUI, 0, bundle);
        if (walletBaseUI.isTransparent()) {
            walletBaseUI.finish();
        }
    }
}
