package lm4;

import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wxcredit.ui.WalletWXCreditDetailUI;
import java.util.ArrayList;
import pb0.a3;
import rf4.x1;
import tw4.e1;

/* loaded from: classes10.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WalletWXCreditDetailUI f298789d;

    public t(WalletWXCreditDetailUI walletWXCreditDetailUI) {
        this.f298789d = walletWXCreditDetailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ArrayList arrayList = new ArrayList();
        x1 x1VarMa = ((a3) n0.c(a3.class)).Ma();
        WalletWXCreditDetailUI walletWXCreditDetailUI = this.f298789d;
        String str = walletWXCreditDetailUI.f178329m.field_bindSerial;
        x1VarMa.getClass();
        e1.h(this.f298789d, null, (String[]) arrayList.toArray(new String[arrayList.size()]), walletWXCreditDetailUI.getString(R.string.kn2), false, new s(this));
        return true;
    }
}
