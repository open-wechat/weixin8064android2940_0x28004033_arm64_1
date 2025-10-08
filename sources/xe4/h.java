package xe4;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.d1;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.hm3;
import wq4.r73;
import wq4.s73;

/* loaded from: classes10.dex */
public class h extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public s73 f422894d;

    /* renamed from: e, reason: collision with root package name */
    public f f422895e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f422896f;

    /* renamed from: g, reason: collision with root package name */
    public u0 f422897g;

    public h() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new r73();
        lVar.f66575b = new s73();
        lVar.f66576c = "/cgi-bin/mmpay-bin/ftfhb/gethbrefundconfig";
        lVar.f66577d = 1477;
        this.f422896f = lVar.a();
    }

    public f K() {
        if (this.f422895e == null) {
            f fVar = new f();
            this.f422895e = fVar;
            s73 s73Var = this.f422894d;
            fVar.f422879a = s73Var.f409652d;
            fVar.f422880b = s73Var.f409654f;
            fVar.f422881c = s73Var.f409655g;
            fVar.f422882d = s73Var.f409656h;
            fVar.f422883e = s73Var.f409657i;
            fVar.f422884f = s73Var.f409658m;
            fVar.f422885g = s73Var.f409659n;
            fVar.f422886h = s73Var.f409660o;
            fVar.f422887i = s73Var.f409661p;
            fVar.f422889k = s73Var.f409663r;
            fVar.f422888j = new ArrayList();
            Iterator it = this.f422894d.f409662q.iterator();
            while (it.hasNext()) {
                hm3 hm3Var = (hm3) it.next();
                this.f422895e.f422888j.add(new g(hm3Var.f400898d, hm3Var.f400899e, hm3Var.f400900f, hm3Var.f400901g));
            }
        }
        return this.f422895e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f422897g = u0Var;
        return dispatch(sVar, this.f422896f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1477;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.s("MicroMsg.NetSceneGetHbRefundConfig", "errType = %s errCode = %s errMsg = %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            this.f422894d = (s73) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        }
        this.f422897g.onSceneEnd(i17, i18, str, this);
    }
}
