package lm4;

import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI;
import pb0.a3;
import rf4.x1;
import tw4.c1;

/* loaded from: classes10.dex */
public class s implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f298788a;

    public s(t tVar) {
        this.f298788a = tVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        t tVar = this.f298788a;
        if (i16 == 0) {
            x1 x1VarMa = ((a3) n0.c(a3.class)).Ma();
            String str = tVar.f298789d.f178329m.field_bindSerial;
            x1VarMa.getClass();
            tVar.f298789d.getClass();
            return;
        }
        if (i16 != 1) {
            return;
        }
        WalletWXCreditDetailUI walletWXCreditDetailUI = tVar.f298789d;
        Bundle bundle = walletWXCreditDetailUI.f178328i.f200444c;
        bundle.putBoolean("offline_pay", false);
        bundle.putBoolean("key_is_show_detail", false);
        com.tencent.mm.wallet_core.a.j(walletWXCreditDetailUI, jm4.s.class, bundle, null);
    }
}
