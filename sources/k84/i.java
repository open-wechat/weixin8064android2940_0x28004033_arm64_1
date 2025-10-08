package k84;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.WeakPtr;
import f74.z4;
import gf5.cb0;
import gf5.gc0;
import gf5.yc0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import oh5.n;
import vt.i0;
import wt.e0;
import x74.m;

/* loaded from: classes9.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f287713d;

    /* renamed from: e */
    public final /* synthetic */ gc0 f287714e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, gc0 gc0Var) {
        super(0);
        this.f287713d = jVar;
        this.f287714e = gc0Var;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar;
        cb0 cb0VarB;
        j jVar = this.f287713d;
        if (jVar.f287717f == null) {
            StringBuilder sb6 = new StringBuilder("createFloatBallHelper type: ");
            g84.c cVar = jVar.f287715d;
            sb6.append(cVar.q());
            sb6.append(", playApp: ");
            WeakPtr weakPtr = jVar.f287716e;
            sb6.append(weakPtr);
            sb6.append(", hashCode: ");
            sb6.append(jVar.hashCode());
            m2.j("MicroMsg.TingPlayAppMinimizeModule", sb6.toString(), null);
            f fVar2 = new f(cVar, weakPtr);
            m2.j(fVar2.f287700p, "onCreate playAppRef: " + fVar2.f287699o.hashCode(), null);
            g84.c cVar2 = fVar2.f287698n;
            fVar2.x(cVar2.l(), cVar2.n());
            ((i0) ((e0) n0.c(e0.class))).da().a0(cVar2.l(), fVar2.A);
            ((i0) ((e0) n0.c(e0.class))).da().g0(cVar2.l(), fVar2.f287710z);
            jVar.f287717f = fVar2;
        }
        q74.b bVar = jVar.f287718g;
        gc0 gc0Var = this.f287714e;
        if (bVar == null) {
            g74.a aVar = g74.a.f236588e;
            String strA = z4.a(gc0Var);
            int i16 = gc0Var.f240304e;
            String title = gc0Var.b().d().getTitle();
            o.f(title, "getTitle(...)");
            String strF = gc0Var.b().d().f();
            o.f(strF, "getCover(...)");
            jVar.f287718g = new q74.b(aVar, strA, i16, title, strF, null, 32, null);
        } else {
            bVar.f333582a = g74.a.f236588e;
            bVar.f333583b = z4.a(gc0Var);
            bVar.f333584c = gc0Var.f240304e;
            String title2 = gc0Var.b().d().getTitle();
            o.f(title2, "getTitle(...)");
            bVar.f333585d = title2;
            String strF2 = gc0Var.b().d().f();
            o.f(strF2, "getCover(...)");
            bVar.f333586e = strF2;
        }
        q74.b bVar2 = jVar.f287718g;
        if (bVar2 != null) {
            bVar2.f333587f = gc0Var.b();
        }
        q74.b bVar3 = jVar.f287718g;
        if (bVar3 != null) {
            yc0 yc0VarC = gc0Var.c();
            bVar3.f333588g = (yc0VarC == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b();
        }
        m2.j("MicroMsg.TingPlayAppMinimizeModule", "onViewInfoUpdate info: " + jVar.f287718g, null);
        f fVar3 = jVar.f287717f;
        if (fVar3 != null) {
            q74.b bVar4 = jVar.f287718g;
            o.d(bVar4);
            fVar3.f287701q = bVar4;
            if (fVar3.f287703s) {
                if (((Boolean) ((n) fVar3.f287707w).getValue()).booleanValue()) {
                    fVar3.b2(bVar4.f333585d);
                    fVar3.f87720d.f87642o.f87657d = m.a(bVar4.f333584c);
                    fVar3.G0();
                } else {
                    q74.a aVarG2 = fVar3.g2();
                    if (aVarG2 != null) {
                        aVarG2.a(bVar4);
                    }
                    int i17 = bVar4.f333584c;
                    BallInfo.BallButtonInfo ballButtonInfo = fVar3.f87720d.f87642o;
                    ballButtonInfo.f87657d = m.a(i17);
                    ballButtonInfo.f87658e = fVar3.f287702r;
                    ballButtonInfo.f87661h = true;
                    int iA = a3.a(R.color.FG_0);
                    ballButtonInfo.f87660g = iA;
                    ballButtonInfo.f87663m = iA;
                    fVar3.W1(fVar3.f87720d.f87642o);
                    String str = bVar4.f333586e;
                    fVar3.f87720d.f87643p.f87656f = Integer.valueOf(a3.a(R.color.f));
                    if (!o.b(fVar3.f87720d.f87643p.f87654d, str)) {
                        BallInfo.BallBlurInfo ballBlurInfo = fVar3.f87720d.f87643p;
                        ballBlurInfo.f87654d = str;
                        fVar3.V1(ballBlurInfo);
                    }
                }
            }
        }
        if (!o.b(jVar.f287719h, Boolean.TRUE) && gc0Var.f240304e == 1 && (fVar = jVar.f287717f) != null) {
            fVar.T();
        }
        return f0.f319900a;
    }
}
