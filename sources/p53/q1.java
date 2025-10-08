package p53;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import wq4.oh5;
import wq4.ok5;
import wq4.sj5;
import wq4.tj5;
import wq4.uj5;

/* loaded from: classes7.dex */
public class q1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, z40.l {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f324455d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f324456e;

    /* renamed from: f */
    public final boolean f324457f;

    /* renamed from: g */
    public final int f324458g;

    public q1(String str, int i16) {
        this(str, 1, i16, false);
    }

    public uj5 K() {
        uj5 uj5Var = (uj5) this.f324456e.f66621b.f66604a;
        if (uj5Var != null) {
            Iterator it = uj5Var.E.iterator();
            while (it.hasNext()) {
                sj5 sj5Var = (sj5) it.next();
                ((nr.a) ((or.e) bv4.n0.c(or.e.class))).da(sj5Var.f409907d.f406577d, 0, sj5Var.F);
            }
        }
        return uj5Var;
    }

    public boolean L() {
        return this.f324457f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f324455d = u0Var;
        return dispatch(sVar, this.f324456e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 106;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        uj5 uj5Var = (uj5) this.f324456e.f66621b.f66604a;
        if (uj5Var != null && uj5Var.D > 0) {
            Iterator it = uj5Var.E.iterator();
            while (it.hasNext()) {
                sj5 sj5Var = (sj5) it.next();
                oh5 oh5Var = sj5Var.f409907d;
                com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
                q0Var.f66410a = yy0.j1.g(oh5Var);
                q0Var.f66414e = sj5Var.D;
                q0Var.f66413d = sj5Var.E;
                q0Var.f66418i = -1;
                q0Var.f66411b = 3;
                q0Var.f66415f = 1;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
                or.e eVar = (or.e) bv4.n0.c(or.e.class);
                ((nr.a) eVar).da(yy0.j1.g(sj5Var.f409907d), this.f324458g, sj5Var.F);
            }
        } else if (uj5Var != null && !x8.K0(yy0.j1.g(uj5Var.f411670d))) {
            String strG = yy0.j1.g(uj5Var.f411670d);
            com.tencent.mm.modelavatar.q0 q0Var2 = new com.tencent.mm.modelavatar.q0();
            q0Var2.f66410a = strG;
            q0Var2.f66414e = uj5Var.F;
            q0Var2.f66413d = uj5Var.G;
            q0Var2.f66418i = -1;
            q0Var2.f66411b = 3;
            q0Var2.f66415f = 1;
            ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.b1.ma().x0(q0Var2);
        }
        if (uj5Var != null) {
            Iterator it5 = uj5Var.N.iterator();
            while (it5.hasNext()) {
                ok5 ok5Var = (ok5) it5.next();
                com.tencent.mm.modelavatar.q0 q0Var3 = new com.tencent.mm.modelavatar.q0();
                q0Var3.f66410a = ok5Var.f406625d;
                q0Var3.f66414e = ok5Var.f406630i;
                q0Var3.f66413d = ok5Var.f406631m;
                q0Var3.f66418i = -1;
                q0Var3.f66411b = 3;
                q0Var3.f66415f = 1;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.b1.ma().x0(q0Var3);
            }
        }
        this.f324455d.onSceneEnd(i17, i18, str, this);
    }

    public q1(String str, int i16, int i17, boolean z16) {
        this(str, i16, i17, z16, 1);
    }

    public q1(String str, int i16, int i17, boolean z16, int i18) {
        this.f324457f = z16;
        this.f324458g = i17;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new tj5();
        lVar.f66575b = new uj5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/searchcontact";
        lVar.f66577d = 106;
        lVar.f66578e = 34;
        lVar.f66579f = 1000000034;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f324456e = oVarA;
        tj5 tj5Var = (tj5) oVarA.f66620a.f66594a;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        tj5Var.f410809d = oh5Var;
        tj5Var.f410812g = i16;
        tj5Var.f410813h = i17;
        tj5Var.f410814i = i18;
    }
}
