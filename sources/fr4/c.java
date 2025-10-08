package fr4;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.hp.util.TinkerSyncResponse;
import hr4.u;
import wq4.nr4;
import wq4.or4;
import wq4.rr4;
import wq4.tg0;

/* loaded from: classes9.dex */
public class c implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f232975d;

    /* renamed from: e, reason: collision with root package name */
    public final d f232976e;

    /* renamed from: f, reason: collision with root package name */
    public final nr4 f232977f;

    public c(nr4 nr4Var, d dVar) {
        if (nr4Var == null) {
            String str = vj0.a.f383350j;
            u.b("MicroMsg.NetSceneNotLoginTinkerCheck", "baseTinkerId = " + str, new Object[0]);
            nr4 nr4Var2 = new nr4();
            nr4Var2.f405948d = str;
            nr4Var2.f405949e = vj0.a.a();
            nr4Var2.f405950f = b.b();
            nr4Var2.f405955n = 1;
            nr4Var = nr4Var2;
        }
        this.f232977f = nr4Var;
        this.f232976e = dVar;
        l lVar = new l();
        lVar.f66574a = new tg0();
        lVar.f66575b = new or4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/secencryptprconfig";
        lVar.f66577d = 3824;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f232975d = oVarA;
        oVarA.f66624e = 1;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws InterruptedException {
        d dVar = this.f232976e;
        if (i17 != 0 || i18 != 0) {
            u.b("MicroMsg.NetSceneNotLoginTinkerCheck", "errType %s, errCode %s.", Integer.valueOf(i17), Integer.valueOf(i18));
            ((dr4.o) dVar).a(-1, null);
            return;
        }
        try {
            or4 or4Var = (or4) this.f232975d.f66621b.f66604a;
            if (or4Var != null) {
                rr4 rr4Var = or4Var.f406751d;
                if (rr4Var != null) {
                    TinkerSyncResponse tinkerSyncResponse = new TinkerSyncResponse(rr4Var);
                    u.b("MicroMsg.NetSceneNotLoginTinkerCheck", "errType %s, errCode %s.", Integer.valueOf(i17), Integer.valueOf(i18));
                    ((dr4.o) dVar).a(0, tinkerSyncResponse);
                } else {
                    u.d("MicroMsg.NetSceneNotLoginTinkerCheck", "empty node. code:%d", Integer.valueOf(or4Var.f406756i));
                    ((dr4.o) dVar).a(-5, null);
                }
            } else {
                u.d("MicroMsg.NetSceneNotLoginTinkerCheck", "empty response.", new Object[0]);
                ((dr4.o) dVar).a(-4, null);
            }
        } catch (Exception e16) {
            u.c("MicroMsg.NetSceneNotLoginTinkerCheck", "debugMMTLSCheck", e16, new Object[0]);
            ((dr4.o) dVar).a(-2, null);
        }
    }
}
