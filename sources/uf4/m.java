package uf4;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;
import gl.sb;
import java.util.ArrayList;
import java.util.LinkedList;
import lt4.g0;
import nt0.w1;
import rg0.j1;
import wq4.b0;

/* loaded from: classes10.dex */
public final class m implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f372661a;

    public m(p pVar) {
        this.f372661a = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        c1 c1VarA;
        c1 c1VarA2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        ((ArrayList) this.f372661a.f372676c).remove(Integer.valueOf(fVar.f66525f.hashCode()));
        m2.j("MicroMsg.WalletLedgerDataCenter", "queryAAOrder errCode:%s errMsg:%s errType:%s cgiCount:%d orders:%d", Integer.valueOf(fVar.f66521b), fVar.f66522c, Integer.valueOf(fVar.f66520a), Integer.valueOf(((ArrayList) this.f372661a.f372676c).size()), Integer.valueOf(((wq4.c) fVar.f66523d).f396012d.size()));
        Object[] objArr = null;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            LinkedList<wq4.t> orders = ((wq4.c) fVar.f66523d).f396012d;
            kotlin.jvm.internal.o.f(orders, "orders");
            p pVar = this.f372661a;
            for (wq4.t tVar : orders) {
                if (x8.K0(tVar.f410352d)) {
                    m2.e("MicroMsg.WalletLedgerDataCenter", "queryAAOrder error:bill_no is null", objArr);
                } else {
                    g0 g0VarO0 = sb.O0(tVar.f410352d);
                    synchronized (ug0.k.f372755i) {
                        j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                    }
                    sb sbVar = (sb) g0VarO0.o(((of4.b) c1VarA).L2(), sb.class);
                    if (sbVar == null) {
                        m2.s("MicroMsg.WalletLedgerDataCenter", "queryAAOrder order:" + tVar.f410352d + " record is empty", objArr);
                    } else if (sbVar.I0() == 1) {
                        LinkedList<b0> payer_list = tVar.f410355g;
                        kotlin.jvm.internal.o.f(payer_list, "payer_list");
                        for (b0 b0Var : payer_list) {
                            m2.j("MicroMsg.WalletLedgerDataCenter", "queryAAOrder receiver, sendId:" + tVar.f410352d + " user:" + b0Var.f395195d + " time:" + b0Var.f395197f + " msgid:" + sbVar.D0() + " amount:" + b0Var.f395196e, objArr);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(tVar.f410352d);
                            sb6.append('_');
                            sb6.append(b0Var.f395195d);
                            String string = sb6.toString();
                            g0 g0VarO02 = sb.O0(string);
                            synchronized (ug0.k.f372755i) {
                                j1.b().c();
                                if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                                }
                                c1VarA2 = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(of4.b.class);
                            }
                            sb sbVar2 = (sb) g0VarO02.o(((of4.b) c1VarA2).L2(), sb.class);
                            if (sbVar2 == null || sbVar2.G0() != b0Var.f395196e) {
                                sb sbVar3 = new sb();
                                sbVar3.c1(string);
                                sbVar3.S0(pVar.f372674a);
                                sbVar3.R0(b0Var.f395197f * 1000);
                                sbVar3.P0(r1.t(sbVar.E0()));
                                sbVar3.Q0(sbVar.D0());
                                sbVar3.Z0(b0Var.f395195d);
                                sbVar3.Y0(sbVar.J0());
                                sbVar3.V0(b0Var.f395196e);
                                sbVar3.W0(1);
                                pVar.q(sbVar3, sbVar2 == null);
                            }
                            objArr = null;
                        }
                        if (tVar.f410354f == 2) {
                            pVar.r(sbVar);
                        }
                    } else {
                        LinkedList<b0> payer_list2 = tVar.f410355g;
                        kotlin.jvm.internal.o.f(payer_list2, "payer_list");
                        for (b0 b0Var2 : payer_list2) {
                            if (w1.s().equals(b0Var2.f395195d)) {
                                m2.j("MicroMsg.WalletLedgerDataCenter", "queryAAOrder payer, sendId:" + tVar.f410352d + " time:" + b0Var2.f395197f + " msgid:" + sbVar.D0() + " amount:" + b0Var2.f395196e, null);
                                sbVar.V0(b0Var2.f395196e);
                                sbVar.R0(((long) b0Var2.f395197f) * ((long) 1000));
                                sbVar.P0(r1.t(sbVar.E0()));
                                pVar.q(sbVar, false);
                            }
                        }
                    }
                }
                objArr = null;
            }
        }
        p.d(this.f372661a);
        ((kotlinx.coroutines.sync.o) this.f372661a.f372677d).b();
        return null;
    }
}
