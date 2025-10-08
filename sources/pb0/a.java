package pb0;

import com.tencent.mm.autogen.events.DelWalletAppMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import gl.sb;

/* loaded from: classes7.dex */
public final class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        androidx.lifecycle.c1 c1VarA;
        DelWalletAppMsgEvent event = (DelWalletAppMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        lt4.i0 i0Var = sb.f252515p;
        lt4.h0 h0VarI = sb.f252520u.i(Long.valueOf(event.f51429g.f214331a));
        lt4.i0 i0Var2 = sb.f252515p;
        i0Var2.getClass();
        if (i0Var2 instanceof lt4.v) {
            throw new IllegalArgumentException("Not support multi table delete");
        }
        String table = i0Var2.c();
        lt4.e eVar = (lt4.e) h0VarI;
        String strC = eVar.c();
        String[] strArrE = eVar.e();
        kotlin.jvm.internal.o.g(table, "table");
        synchronized (ug0.k.f372755i) {
            rg0.j1.b().c();
            if (!ug0.k.class.isAssignableFrom(of4.b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(of4.b.class);
        }
        ht4.i0 i0VarL2 = ((of4.b) c1VarA).L2();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLedger", "try delete record msgId:%s ret:%s", Long.valueOf(event.f51429g.f214331a), Integer.valueOf(i0VarL2 != null ? i0VarL2.delete(table, strC, strArrE) : -1));
        return true;
    }
}
