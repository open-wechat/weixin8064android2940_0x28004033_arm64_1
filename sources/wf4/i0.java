package wf4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class i0 implements xf4.y {

    /* renamed from: a */
    public final /* synthetic */ WalletLedgerMainUI f391666a;

    public i0(WalletLedgerMainUI walletLedgerMainUI) {
        this.f391666a = walletLedgerMainUI;
    }

    @Override // xf4.y
    public Map a(int i16, int i17) {
        WalletLedgerMainUI walletLedgerMainUI = this.f391666a;
        uf4.p pVar = walletLedgerMainUI.f170411x;
        if (pVar == null) {
            kotlin.jvm.internal.o.o("ledgerDataCenter");
            throw null;
        }
        uf4.s sVarK = pVar.k(walletLedgerMainUI.f170404q, "", i16, i17);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = sVarK.f372692e.iterator();
        while (it.hasNext()) {
            linkedHashMap.put(Integer.valueOf(((uf4.u) it.next()).f372698a), Boolean.TRUE);
        }
        m2.j("MicroMsg.WalletLedgerMainUI", "getDotMap result size " + linkedHashMap.size(), null);
        return linkedHashMap;
    }

    @Override // xf4.y
    public void b(int i16) {
        m2.j("MicroMsg.WalletLedgerMainUI", "onSelectMonth month:" + i16, null);
        WalletLedgerMainUI walletLedgerMainUI = this.f391666a;
        walletLedgerMainUI.f170400m = -1;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 8, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g));
        xf4.s0 s0Var = walletLedgerMainUI.f170407t;
        if (s0Var != null) {
            s0Var.e();
        }
        walletLedgerMainUI.f170396f = (i16 * 100) + 1;
        walletLedgerMainUI.f170397g = walletLedgerMainUI.f170399i;
        walletLedgerMainUI.f170405r = 1;
        i iVar = walletLedgerMainUI.f170409v;
        if (iVar != null) {
            iVar.f391663i = true;
        }
        walletLedgerMainUI.O6(i16);
        i iVar2 = walletLedgerMainUI.f170409v;
        if (iVar2 != null && iVar2.f391661g == 1) {
            RecyclerView recyclerView = walletLedgerMainUI.B;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$showDateDialog$1", "onSelectMonth", "(I)V", "Undefined", "scrollToPosition", "(I)V");
            linearLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$showDateDialog$1", "onSelectMonth", "(I)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    @Override // xf4.y
    public void c(int i16, int i17, int i18) {
        m2.j("MicroMsg.WalletLedgerMainUI", "onSelectSection start:" + i16 + " end:" + i17 + " quickDatePickBtnState:" + i18, null);
        WalletLedgerMainUI walletLedgerMainUI = this.f391666a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(30027, 1, 1, 9, Integer.valueOf(walletLedgerMainUI.f170396f), Integer.valueOf(walletLedgerMainUI.f170397g), Integer.valueOf(i18));
        xf4.s0 s0Var = walletLedgerMainUI.f170407t;
        if (s0Var != null) {
            s0Var.e();
        }
        walletLedgerMainUI.f170396f = i16;
        walletLedgerMainUI.f170397g = i17;
        if (i16 == i17) {
            walletLedgerMainUI.f170405r = 2;
            i iVar = walletLedgerMainUI.f170409v;
            if (iVar != null) {
                iVar.f391663i = false;
            }
        } else {
            walletLedgerMainUI.f170405r = 3;
            i iVar2 = walletLedgerMainUI.f170409v;
            if (iVar2 != null) {
                iVar2.f391663i = true;
            }
        }
        walletLedgerMainUI.O6(0);
        i iVar3 = walletLedgerMainUI.f170409v;
        if (iVar3 != null && iVar3.f391661g == 1) {
            RecyclerView recyclerView = walletLedgerMainUI.B;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            Collections.reverse(arrayList);
            ie0.a.d(linearLayoutManager, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$showDateDialog$1", "onSelectSection", "(III)V", "Undefined", "scrollToPosition", "(I)V");
            linearLayoutManager.scrollToPosition(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$showDateDialog$1", "onSelectSection", "(III)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }
}
