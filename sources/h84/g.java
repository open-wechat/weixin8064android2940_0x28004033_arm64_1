package h84;

import android.graphics.Point;
import android.view.View;
import b94.a2;
import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import b94.z1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.unit_rc.BaseObjectDef;
import com.tencent.unit_rc.WeakPtr;
import java.util.Objects;
import ji1.j0;
import ji1.v;
import kotlin.jvm.internal.o;
import oh5.n;
import pa0.d3;
import pa0.f3;
import pa0.i3;
import urgen.ur_2BA9.UR_882D;
import urgen.ur_2BA9.UR_C8FE;
import vj.aa;
import vj.ba;
import vj.s8;
import vj.t8;
import vj.v8;
import vt.i0;
import wt.e0;
import x74.m;
import zh1.y;
import zh1.z;

/* loaded from: classes9.dex */
public abstract class g extends com.tencent.mm.plugin.ball.service.d implements a {

    /* renamed from: n */
    public final String f259899n;

    /* renamed from: o */
    public q74.b f259900o;

    /* renamed from: p */
    public WeakPtr f259901p;

    /* renamed from: q */
    public boolean f259902q;

    /* renamed from: r */
    public boolean f259903r;

    /* renamed from: s */
    public boolean f259904s;

    /* renamed from: t */
    public Integer f259905t;

    /* renamed from: u */
    public final v f259906u;

    /* renamed from: v */
    public final oh5.g f259907v;

    /* renamed from: w */
    public q74.a f259908w;

    /* renamed from: x */
    public final oh5.g f259909x;

    /* renamed from: y */
    public final b f259910y;

    /* renamed from: z */
    public final e f259911z;

    public g(g74.a tingBizType) {
        o.g(tingBizType, "tingBizType");
        this.f259899n = "MicroMsg.TingBaseFloatBallHelper." + tingBizType;
        this.f259902q = true;
        this.f259904s = true;
        this.f259906u = new v();
        this.f259907v = oh5.h.a(f.f259898d);
        this.f259909x = oh5.h.a(new d(this));
        this.f259910y = new b(this);
        this.f259911z = new e(this);
    }

    @Override // h84.a
    public void A(q74.b info) {
        o.g(info, "info");
        this.f259900o = info;
        if (a()) {
            d();
        }
        if (this.f259903r) {
            if (a()) {
                b2(info.f333585d);
                y2(info.f333584c);
                return;
            }
            if (this.f259908w == null) {
                this.f259908w = h2();
            }
            q74.a aVar = this.f259908w;
            if (aVar != null) {
                aVar.a(info);
            }
            y2(info.f333584c);
            String str = info.f333586e;
            this.f87720d.f87643p.f87656f = Integer.valueOf(a3.a(R.color.f));
            if (o.b(this.f87720d.f87643p.f87654d, str)) {
                return;
            }
            BallInfo.BallBlurInfo ballBlurInfo = this.f87720d.f87643p;
            ballBlurInfo.f87654d = str;
            V1(ballBlurInfo);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        boolean zAa = ((i3) ((v8) n0.c(v8.class))).aa();
        m2.j(this.f259899n, "onReceivedFinishWhenSwitchBallEvent fromFloatBall: " + zAa, null);
        if (zAa) {
            i3 i3Var = (i3) ((v8) n0.c(v8.class));
            TingFlutterActivity tingFlutterActivity = i3Var.f325980e;
            if (tingFlutterActivity != null) {
                tingFlutterActivity.finish();
            }
            i3Var.ga(null);
        }
    }

    @Override // h84.a
    public boolean T() {
        return g2();
    }

    @Override // h84.a
    public void Z0(boolean z16) {
        if (this.f259900o == null) {
            return;
        }
        g2();
    }

    public final boolean a() {
        return ((Boolean) ((n) this.f259907v).getValue()).booleanValue();
    }

    public void d() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g2() {
        String str;
        z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        z1 z1VarV12;
        BaseObjectDef baseObjectDefG02;
        int iJ0 = 0;
        if (B1()) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("addTingFloatBall type: ");
        q74.b bVar = this.f259900o;
        sb6.append(bVar != null ? bVar.f333582a : null);
        m2.j(this.f259899n, sb6.toString(), null);
        if (a()) {
            BallInfo ballInfo = this.f87720d;
            q74.b bVar2 = this.f259900o;
            ballInfo.f87651x = bVar2 != null ? bVar2.f333585d : null;
            ballInfo.H = 2;
            U1(2);
            BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
            q74.b bVar3 = this.f259900o;
            ballButtonInfo.f87657d = v2(bVar3 != null ? bVar3.f333584c : 0);
            ballButtonInfo.f87658e = this.f259902q;
            BallInfo ballInfo2 = this.f87720d;
            ballInfo2.f87633J = false;
            ballInfo2.I = true;
            ballInfo2.f87646s = this.f259904s;
        } else {
            U1(3);
            if (this.f259908w == null) {
                this.f259908w = h2();
            }
            q74.a aVar = this.f259908w;
            if (aVar != 0) {
                this.f87720d.f87638h = (View) aVar;
                aVar.a(this.f259900o);
                aVar.setOnCoverClickListener((View.OnClickListener) ((n) this.f259909x).getValue());
            }
            BallInfo ballInfo3 = this.f87720d;
            if (ballInfo3.f87639i == null) {
                ballInfo3.f87639i = new Point();
            }
            this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.zy);
            this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.zx);
            BallInfo ballInfo4 = this.f87720d;
            ballInfo4.f87633J = false;
            ballInfo4.I = true;
            ballInfo4.F = true;
            ballInfo4.L = false;
            ballInfo4.f87646s = this.f259904s;
            ballInfo4.H = 2048;
            ballInfo4.f87641n = 2;
            q74.b bVar4 = this.f259900o;
            boolean zV2 = v2(bVar4 != null ? bVar4.f333584c : 0);
            BallInfo.BallButtonInfo ballButtonInfo2 = ballInfo4.f87642o;
            ballButtonInfo2.f87657d = zV2;
            ballButtonInfo2.f87658e = this.f259902q;
            ballButtonInfo2.f87661h = true;
            int iA = a3.a(R.color.FG_0);
            ballButtonInfo2.f87660g = iA;
            ballButtonInfo2.f87663m = iA;
            BallInfo.BallBlurInfo ballBlurInfo = this.f87720d.f87643p;
            ballBlurInfo.f87656f = Integer.valueOf(a3.a(R.color.f));
            q74.b bVar5 = this.f259900o;
            if (bVar5 == null || (str = bVar5.f333586e) == null) {
                str = "";
            }
            ballBlurInfo.f87654d = str;
            BallInfo.BallCollapseInfo ballCollapseInfo = this.f87720d.f87644q;
            ballCollapseInfo.f87669d = ((Boolean) ((n) ((d3) ((s8) n0.c(s8.class))).f325943d).getValue()).booleanValue();
            ballCollapseInfo.f87670e = ((d3) ((s8) n0.c(s8.class))).aa();
        }
        c1();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z16 = this.f259903r;
        v vVar = this.f259906u;
        if (z16) {
            vVar.c(y.f444809m, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444807h, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444805f, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
        } else {
            vVar.c(y.f444803d, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
            q74.b bVar6 = this.f259900o;
            if (bVar6 != null) {
                t8 t8Var = (t8) n0.c(t8.class);
                e2 e2VarL2 = l2();
                int iJ02 = (e2VarL2 == null || (z1VarV12 = ((k2) e2VarL2).v1()) == null || (baseObjectDefG02 = ((a2) z1VarV12).g0()) == null) ? 0 : ((do5.c) baseObjectDefG02).j0();
                int i16 = bVar6.f333584c;
                q74.b bVar7 = this.f259900o;
                ((f3) t8Var).ma(iJ02, i16, bVar7 != null ? bVar7.f333587f : null, bVar7 != null ? bVar7.f333588g : null);
            }
        }
        q74.b bVar8 = this.f259900o;
        if (bVar8 != null) {
            t8 t8Var2 = (t8) n0.c(t8.class);
            e2 e2VarL22 = l2();
            if (e2VarL22 != null && (z1VarV1 = ((k2) e2VarL22).v1()) != null && (baseObjectDefG0 = ((a2) z1VarV1).g0()) != null) {
                iJ0 = ((do5.c) baseObjectDefG0).j0();
            }
            int i17 = bVar8.f333584c;
            q74.b bVar9 = this.f259900o;
            ((f3) t8Var2).ga(iJ0, i17, bVar9 != null ? bVar9.f333587f : null, bVar9 != null ? bVar9.f333588g : null);
        }
        this.f259903r = true;
        return true;
    }

    public abstract q74.a h2();

    public abstract String i2();

    public abstract int j2();

    public final n1 k2() {
        WeakPtr weakPtr = this.f259901p;
        if (weakPtr != null) {
            return (n1) weakPtr.lock();
        }
        return null;
    }

    public final e2 l2() {
        n1 n1VarK2 = k2();
        if (n1VarK2 != null) {
            return ((p1) n1VarK2).o0();
        }
        return null;
    }

    public void m2() {
    }

    public void n2(j0 permissionCheckResult) {
        o.g(permissionCheckResult, "permissionCheckResult");
    }

    @Override // h84.a
    public void o0(WeakPtr weakPtr) {
        StringBuilder sb6 = new StringBuilder("onCreate playAppRef: ");
        sb6.append(weakPtr != null ? weakPtr.hashCode() : 0);
        m2.j(this.f259899n, sb6.toString(), null);
        this.f259901p = weakPtr;
        x(j2(), i2());
        ((i0) ((e0) n0.c(e0.class))).da().a0(j2(), this.f259911z);
        ((i0) ((e0) n0.c(e0.class))).da().g0(j2(), this.f259910y);
    }

    @Override // h84.a
    public void p() {
        w2(false, ba.f382966g);
    }

    public void p2() {
    }

    public void q2() {
    }

    public void r2() {
    }

    public void s2() {
        BaseObjectDef baseObjectDefO0;
        BaseObjectDef baseObjectDefO02;
        BaseObjectDef baseObjectDefO03;
        q74.b bVar = this.f259900o;
        if (bVar != null) {
            boolean zA = m.a(bVar.f333584c);
            String str = this.f259899n;
            if (zA) {
                x2(aa.f382943f);
                StringBuilder sb6 = new StringBuilder("pause ");
                q74.b bVar2 = this.f259900o;
                sb6.append(bVar2 != null ? bVar2.f333583b : null);
                sb6.append(", playApp: ");
                n1 n1VarK2 = k2();
                sb6.append(n1VarK2 != null ? Integer.valueOf(n1VarK2.hashCode()) : null);
                m2.j(str, sb6.toString(), null);
                n1 n1VarK22 = k2();
                if (n1VarK22 == null || (baseObjectDefO03 = ((p1) n1VarK22).o0()) == null) {
                    return;
                }
                ((do5.n) baseObjectDefO03).o0();
                return;
            }
            if (bVar.f333584c == 3) {
                x2(aa.f382945h);
                StringBuilder sb7 = new StringBuilder("resume ");
                q74.b bVar3 = this.f259900o;
                sb7.append(bVar3 != null ? bVar3.f333583b : null);
                sb7.append(", playApp: ");
                n1 n1VarK23 = k2();
                sb7.append(n1VarK23 != null ? Integer.valueOf(n1VarK23.hashCode()) : null);
                m2.j(str, sb7.toString(), null);
                n1 n1VarK24 = k2();
                if (n1VarK24 == null || (baseObjectDefO02 = ((p1) n1VarK24).o0()) == null) {
                    return;
                }
                ((do5.n) baseObjectDefO02).Z0();
                return;
            }
            x2(aa.f382945h);
            q74.b bVar4 = this.f259900o;
            if (bVar4 != null) {
                StringBuilder sb8 = new StringBuilder("play id: ");
                sb8.append(bVar4.f333583b);
                sb8.append(", playApp: ");
                n1 n1VarK25 = k2();
                sb8.append(n1VarK25 != null ? Integer.valueOf(n1VarK25.hashCode()) : null);
                m2.j(str, sb8.toString(), null);
                n1 n1VarK26 = k2();
                if (n1VarK26 == null || (baseObjectDefO0 = ((p1) n1VarK26).o0()) == null) {
                    return;
                }
                String clientId = bVar4.f333583b;
                o.g(clientId, "clientId");
                UR_C8FE.UR_9146(((do5.n) baseObjectDefO0).getCppPointer(), clientId);
            }
        }
    }

    public final void stop() {
        BaseObjectDef baseObjectDefO0;
        StringBuilder sb6 = new StringBuilder("stop ");
        q74.b bVar = this.f259900o;
        sb6.append(bVar != null ? bVar.f333583b : null);
        sb6.append(", playApp: ");
        n1 n1VarK2 = k2();
        sb6.append(n1VarK2 != null ? Integer.valueOf(n1VarK2.hashCode()) : null);
        m2.j(this.f259899n, sb6.toString(), null);
        n1 n1VarK22 = k2();
        if (n1VarK22 == null || (baseObjectDefO0 = ((p1) n1VarK22).o0()) == null) {
            return;
        }
        ((do5.n) baseObjectDefO0).stop();
    }

    public void t2(BallInfo ballInfo) {
    }

    public void u2(BallInfo ballInfo, BallInfo ballInfo2) {
    }

    public boolean v2(int i16) {
        return m.a(i16);
    }

    public void w2(boolean z16, ba closeType) {
        z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        do5.g gVar;
        o.g(closeType, "closeType");
        m2.j(this.f259899n, "removeTingFloatBall stop: " + z16 + ", closeType: " + closeType, null);
        a0();
        if (z16) {
            stop();
            WeakPtr weakPtr = this.f259901p;
            if (weakPtr != null && (gVar = (n1) weakPtr.lock()) != null) {
                UR_882D.UR_07D7(((do5.i) gVar).getCppPointer());
            }
            y yVar = y.f444810n;
            v vVar = this.f259906u;
            z.a(vVar, yVar, null, 2, null);
            Objects.toString(closeType);
            vVar.b();
            q74.b bVar = this.f259900o;
            if (bVar != null) {
                t8 t8Var = (t8) n0.c(t8.class);
                e2 e2VarL2 = l2();
                int iJ0 = (e2VarL2 == null || (z1VarV1 = ((k2) e2VarL2).v1()) == null || (baseObjectDefG0 = ((a2) z1VarV1).g0()) == null) ? 0 : ((do5.c) baseObjectDefG0).j0();
                int i16 = bVar.f333584c;
                int i17 = closeType.f382968d;
                Integer num = this.f259905t;
                q74.b bVar2 = this.f259900o;
                ((f3) t8Var).da(iJ0, i16, i17, num, bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null, this.f259906u);
            }
            this.f259905t = null;
            vVar.d();
            this.f259903r = false;
            this.f259900o = null;
            this.f259908w = null;
        }
    }

    public final void x2(aa aaVar) {
        z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        Objects.toString(aaVar);
        q74.b bVar = this.f259900o;
        if (bVar != null) {
            t8 t8Var = (t8) n0.c(t8.class);
            e2 e2VarL2 = l2();
            int iJ0 = (e2VarL2 == null || (z1VarV1 = ((k2) e2VarL2).v1()) == null || (baseObjectDefG0 = ((a2) z1VarV1).g0()) == null) ? 0 : ((do5.c) baseObjectDefG0).j0();
            int i16 = bVar.f333584c;
            q74.b bVar2 = this.f259900o;
            ((f3) t8Var).aa(iJ0, i16, aaVar, bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null);
        }
    }

    public final void y2(int i16) {
        BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
        ballButtonInfo.f87657d = v2(i16);
        ballButtonInfo.f87658e = this.f259902q;
        ballButtonInfo.f87661h = true;
        int iA = a3.a(R.color.FG_0);
        ballButtonInfo.f87660g = iA;
        ballButtonInfo.f87663m = iA;
        W1(this.f87720d.f87642o);
    }
}
