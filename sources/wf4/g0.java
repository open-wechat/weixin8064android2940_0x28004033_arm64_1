package wf4;

import android.database.Cursor;
import com.tencent.mm.plugin.wallet_core.ui.ledger.WalletLedgerMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import gl.sb;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes10.dex */
public final class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WalletLedgerMainUI f391650d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f391651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f391652f;

    public g0(WalletLedgerMainUI walletLedgerMainUI, j jVar, int i16) {
        this.f391650d = walletLedgerMainUI;
        this.f391651e = jVar;
        this.f391652f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        androidx.lifecycle.c1 c1VarA;
        List listM;
        WalletLedgerMainUI walletLedgerMainUI = this.f391650d;
        uf4.p pVar = walletLedgerMainUI.f170411x;
        if (pVar == null) {
            kotlin.jvm.internal.o.o("ledgerDataCenter");
            throw null;
        }
        int i16 = walletLedgerMainUI.f170404q;
        int i17 = this.f391651e.f391668b.f391674c;
        ArrayList arrayList = new ArrayList();
        String str = "";
        String[] strArr = {pVar.f372674a, String.valueOf(i17), String.valueOf(1)};
        if (i16 > 0) {
            str = "AND tradeType = ?";
            strArr = new String[]{pVar.f372674a, String.valueOf(i17), String.valueOf(i16), String.valueOf(1)};
        }
        String str2 = String.format("SELECT DISTINCT msgDate FROM WalletLedgerRecord WHERE ((talker = ?) AND msgDate %s ?) AND tradeAmount > 0 %s ORDER BY msgTime DESC LIMIT ? OFFSET 0", Arrays.copyOf(new Object[]{">", str}, 2));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        ht4.i0 i0VarL2 = ((of4.b) c1VarA).L2();
        Cursor cursorJ = i0VarL2 != null ? i0VarL2.j(str2, strArr) : null;
        if (cursorJ != null) {
            while (cursorJ.moveToNext()) {
                try {
                    sb sbVar = new sb();
                    sbVar.convertFrom(cursorJ);
                    uf4.u uVar = new uf4.u();
                    uVar.f372698a = sbVar.y0();
                    arrayList.add(uVar);
                } finally {
                }
            }
            ai5.b.a(cursorJ, null);
        }
        if (!arrayList.isEmpty()) {
            m2.j("MicroMsg.WalletLedgerMainUI", "loadTopMore pos:" + this.f391652f + ", more > " + this.f391651e.f391668b.f391674c + " tradeData:" + ((uf4.u) ph5.n0.V(arrayList)).f372698a, null);
            ArrayList arrayList2 = new ArrayList();
            uf4.t tVar = new uf4.t();
            int i18 = (((uf4.u) ph5.n0.V(arrayList)).f372698a / 100) * 100;
            tVar.f372693a = i18 + 1;
            tVar.f372694b = i18 + 31;
            arrayList2.add(tVar);
            WalletLedgerMainUI walletLedgerMainUI2 = this.f391650d;
            if (walletLedgerMainUI2.f170403p == 1) {
                uf4.p pVar2 = walletLedgerMainUI2.f170411x;
                if (pVar2 == null) {
                    kotlin.jvm.internal.o.o("ledgerDataCenter");
                    throw null;
                }
                listM = pVar2.l(walletLedgerMainUI2.f170404q, arrayList2);
            } else {
                uf4.p pVar3 = walletLedgerMainUI2.f170411x;
                if (pVar3 == null) {
                    kotlin.jvm.internal.o.o("ledgerDataCenter");
                    throw null;
                }
                listM = pVar3.m(walletLedgerMainUI2.f170404q, arrayList2);
            }
            WalletLedgerMainUI walletLedgerMainUI3 = this.f391650d;
            int iM6 = walletLedgerMainUI3.M6(listM, walletLedgerMainUI3.f170408u);
            if (iM6 == 0) {
                m2.s("MicroMsg.WalletLedgerMainUI", "loadTopMore pos:" + this.f391652f + ", getSectionData count is 0", null);
                i iVar = this.f391650d.f170409v;
                if (iVar != null) {
                    iVar.f391661g = 0;
                }
                if (iVar != null) {
                    iVar.notifyItemRemoved(this.f391652f);
                }
            } else {
                WalletLedgerMainUI walletLedgerMainUI4 = this.f391650d;
                i iVar2 = walletLedgerMainUI4.f170409v;
                if (iVar2 != null) {
                    List list = walletLedgerMainUI4.f170408u;
                    kotlin.jvm.internal.o.g(list, "<set-?>");
                    iVar2.f391659e = list;
                }
                i iVar3 = this.f391650d.f170409v;
                if (iVar3 != null) {
                    iVar3.notifyItemRangeInserted(this.f391652f, iM6);
                }
            }
        } else {
            m2.j("MicroMsg.WalletLedgerMainUI", "loadTopMore pos:" + this.f391652f + ", more > " + this.f391651e.f391668b.f391674c, null);
            i iVar4 = this.f391650d.f170409v;
            if (iVar4 != null) {
                iVar4.f391661g = 0;
            }
            if (iVar4 != null) {
                iVar4.notifyItemRemoved(this.f391652f);
            }
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        f0 f0Var = new f0(this.f391650d);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(f0Var, 20L, false);
    }
}
