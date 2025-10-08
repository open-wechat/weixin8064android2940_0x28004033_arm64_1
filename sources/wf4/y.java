package wf4;

import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Calendar;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public final class y implements uf4.i {

    /* renamed from: a */
    public final /* synthetic */ WeakReference f391765a;

    public y(WeakReference weakReference) {
        this.f391765a = weakReference;
    }

    @Override // uf4.i
    public void a(int i16) {
        m2.j("MicroMsg.WalletLedgerMainUI", "onInitComplete state:" + i16, null);
        WalletLedgerMainUI walletLedgerMainUI = (WalletLedgerMainUI) this.f391765a.get();
        if (walletLedgerMainUI != null) {
            if (i16 != 3) {
                if (i16 != 4) {
                    walletLedgerMainUI.hideLoading();
                    return;
                } else {
                    walletLedgerMainUI.showLoading();
                    return;
                }
            }
            walletLedgerMainUI.hideLoading();
            uf4.p pVar = walletLedgerMainUI.f170411x;
            if (pVar == null) {
                kotlin.jvm.internal.o.o("ledgerDataCenter");
                throw null;
            }
            walletLedgerMainUI.f170398h = pVar.i("", 0);
            uf4.p pVar2 = walletLedgerMainUI.f170411x;
            if (pVar2 == null) {
                kotlin.jvm.internal.o.o("ledgerDataCenter");
                throw null;
            }
            int iJ = pVar2.j("");
            walletLedgerMainUI.f170399i = iJ;
            if (iJ > 0) {
                int i17 = (iJ / 100) * 100;
                int i18 = i17 + 1;
                walletLedgerMainUI.f170396f = i18;
                Pattern pattern = com.tencent.mm.wallet_core.ui.r1.f200865a;
                Calendar calendar = Calendar.getInstance();
                calendar.set(i18 / 10000, ((i18 % 10000) / 100) - 1, 1);
                walletLedgerMainUI.f170397g = i17 + calendar.getActualMaximum(5);
            }
            walletLedgerMainUI.O6(0);
        }
    }
}
