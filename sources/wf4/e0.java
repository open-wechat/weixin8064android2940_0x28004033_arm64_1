package wf4;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes10.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerMainUI f391642d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f391643e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f391644f;

    public e0(WalletLedgerMainUI walletLedgerMainUI, j jVar, int i16) {
        this.f391642d = walletLedgerMainUI;
        this.f391643e = jVar;
        this.f391644f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        List listM;
        WalletLedgerMainUI walletLedgerMainUI = this.f391642d;
        uf4.p pVar = walletLedgerMainUI.f170411x;
        if (pVar == null) {
            kotlin.jvm.internal.o.o("ledgerDataCenter");
            throw null;
        }
        List listN = pVar.n("", walletLedgerMainUI.f170404q, this.f391643e.f391668b.f391673b, 1, false);
        if (!((ArrayList) listN).isEmpty()) {
            m2.j("MicroMsg.WalletLedgerMainUI", "loadBottomMore pos:" + this.f391644f + ", more < " + this.f391643e.f391668b.f391673b + " tradeData:" + ((uf4.u) ph5.n0.V(listN)).f372698a, null);
            ArrayList arrayList = new ArrayList();
            uf4.t tVar = new uf4.t();
            int i16 = (((uf4.u) ph5.n0.V(listN)).f372698a / 100) * 100;
            tVar.f372693a = i16 + 1;
            tVar.f372694b = i16 + 31;
            arrayList.add(tVar);
            WalletLedgerMainUI walletLedgerMainUI2 = this.f391642d;
            if (walletLedgerMainUI2.f170403p == 1) {
                uf4.p pVar2 = walletLedgerMainUI2.f170411x;
                if (pVar2 == null) {
                    kotlin.jvm.internal.o.o("ledgerDataCenter");
                    throw null;
                }
                listM = pVar2.l(walletLedgerMainUI2.f170404q, arrayList);
            } else {
                uf4.p pVar3 = walletLedgerMainUI2.f170411x;
                if (pVar3 == null) {
                    kotlin.jvm.internal.o.o("ledgerDataCenter");
                    throw null;
                }
                listM = pVar3.m(walletLedgerMainUI2.f170404q, arrayList);
            }
            WalletLedgerMainUI walletLedgerMainUI3 = this.f391642d;
            int iM6 = walletLedgerMainUI3.M6(listM, walletLedgerMainUI3.f170408u);
            if (iM6 == 0) {
                m2.s("MicroMsg.WalletLedgerMainUI", "loadBottomMore pos:" + this.f391644f + ", getSectionData count is 0", null);
                i iVar = this.f391642d.f170409v;
                if (iVar != null) {
                    iVar.f391662h = 0;
                }
                if (iVar != null) {
                    iVar.notifyItemRemoved(this.f391644f);
                }
                RecyclerView recyclerView = this.f391642d.B;
                if (recyclerView == null) {
                    kotlin.jvm.internal.o.o("listView");
                    throw null;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                int i17 = this.f391644f - 1;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i17));
                Collections.reverse(arrayList2);
                ie0.a.d(linearLayoutManager, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$loadBottomMore$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
                linearLayoutManager.scrollToPosition(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(linearLayoutManager, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$loadBottomMore$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            } else {
                WalletLedgerMainUI walletLedgerMainUI4 = this.f391642d;
                i iVar2 = walletLedgerMainUI4.f170409v;
                if (iVar2 != null) {
                    List list = walletLedgerMainUI4.f170408u;
                    kotlin.jvm.internal.o.g(list, "<set-?>");
                    iVar2.f391659e = list;
                }
                i iVar3 = this.f391642d.f170409v;
                if (iVar3 != null) {
                    iVar3.notifyItemRangeInserted(this.f391644f, iM6);
                }
            }
        } else {
            m2.j("MicroMsg.WalletLedgerMainUI", "loadBottomMore pos:" + this.f391644f + ", more < " + this.f391643e.f391668b.f391673b, null);
            i iVar4 = this.f391642d.f170409v;
            if (iVar4 != null) {
                iVar4.f391662h = 0;
            }
            if (iVar4 != null) {
                iVar4.notifyItemRemoved(this.f391644f);
            }
            RecyclerView recyclerView2 = this.f391642d.B;
            if (recyclerView2 == null) {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
            RecyclerView.LayoutManager layoutManager2 = recyclerView2.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager2;
            int i18 = this.f391644f - 1;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(i18));
            Collections.reverse(arrayList3);
            ie0.a.d(linearLayoutManager2, arrayList3.toArray(), "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$loadBottomMore$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            linearLayoutManager2.scrollToPosition(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(linearLayoutManager2, "com/tencent/mm/plugin/wallet_core/ui/ledger/WalletLedgerMainUI$loadBottomMore$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        d0 d0Var = new d0(this.f391642d);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(d0Var, 20L, false);
    }
}
