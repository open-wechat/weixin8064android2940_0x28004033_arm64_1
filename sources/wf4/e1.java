package wf4;

import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerPersonDetailUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class e1 implements xf4.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerPersonDetailUI f391645a;

    public e1(WalletLedgerPersonDetailUI walletLedgerPersonDetailUI) {
        this.f391645a = walletLedgerPersonDetailUI;
    }

    @Override // xf4.y
    public Map a(int i16, int i17) {
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391645a;
        uf4.p pVar = walletLedgerPersonDetailUI.f170424r;
        if (pVar == null) {
            kotlin.jvm.internal.o.o("ledgerDataCenter");
            throw null;
        }
        uf4.s sVarK = pVar.k(walletLedgerPersonDetailUI.f170420n, walletLedgerPersonDetailUI.f170415f, i16, i17);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = sVarK.f372692e.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((uf4.u) it.next()).f372698a), Boolean.TRUE);
        }
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", "getDotMap result size " + linkedHashMap.size(), null);
        return linkedHashMap;
    }

    @Override // xf4.y
    public void b(int i16) {
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", "onSelectMonth month:" + i16, null);
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391645a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 4, 8, Integer.valueOf(walletLedgerPersonDetailUI.f170416g), Integer.valueOf(walletLedgerPersonDetailUI.f170417h));
        xf4.s0 s0Var = walletLedgerPersonDetailUI.f170423q;
        if (s0Var != null) {
            s0Var.e();
        }
        int i17 = i16 * 100;
        walletLedgerPersonDetailUI.f170416g = i17 + 1;
        walletLedgerPersonDetailUI.f170417h = i17 + 31;
        walletLedgerPersonDetailUI.f170432z = 1;
        walletLedgerPersonDetailUI.L6();
    }

    @Override // xf4.y
    public void c(int i16, int i17, int i18) {
        m2.j("MicroMsg.WalletLedgerPersonDetailUI", "onSelectSection start:" + i16 + " end:" + i17 + " quickDatePickBtnState:" + i18, null);
        WalletLedgerPersonDetailUI walletLedgerPersonDetailUI = this.f391645a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 4, 9, Integer.valueOf(walletLedgerPersonDetailUI.f170416g), Integer.valueOf(walletLedgerPersonDetailUI.f170417h), Integer.valueOf(i18));
        xf4.s0 s0Var = walletLedgerPersonDetailUI.f170423q;
        if (s0Var != null) {
            s0Var.e();
        }
        walletLedgerPersonDetailUI.f170416g = i16;
        walletLedgerPersonDetailUI.f170417h = i17;
        if (i16 == i17) {
            walletLedgerPersonDetailUI.f170432z = 2;
        } else {
            walletLedgerPersonDetailUI.f170432z = 3;
        }
        walletLedgerPersonDetailUI.L6();
    }
}
