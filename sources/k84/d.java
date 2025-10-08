package k84;

import bv4.n0;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.model.BallReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import do5.n;
import kotlin.jvm.internal.o;
import pa0.f3;
import urgen.ur_2BA9.UR_C8FE;
import vj.aa;
import vj.ba;
import vj.t8;
import x74.m;
import zh1.d0;
import zh1.y;

/* loaded from: classes9.dex */
public final class d extends d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f287696a;

    public d(f fVar) {
        this.f287696a = fVar;
    }

    @Override // zh1.d0, zh1.c0
    public void C0(BallInfo ballInfo) {
        f fVar = this.f287696a;
        m2.j(fVar.f287700p, "onFloatBallDeleteButtonClick", null);
        fVar.getClass();
        fVar.k2(aa.f382944g);
        fVar.j2(true, ba.f382964e);
    }

    @Override // zh1.d0, zh1.c0
    public void K0(BallInfo ballInfo) {
        f fVar = this.f287696a;
        String str = fVar.f287700p;
        StringBuilder sb6 = new StringBuilder("onFloatBallPlayButtonClick status: ");
        q74.b bVar = fVar.f287701q;
        sb6.append(bVar != null ? Integer.valueOf(bVar.f333584c) : null);
        m2.j(str, sb6.toString(), null);
        q74.b bVar2 = fVar.f287701q;
        if (bVar2 != null) {
            boolean zA = m.a(bVar2.f333584c);
            String str2 = fVar.f287700p;
            if (zA) {
                fVar.k2(aa.f382943f);
                StringBuilder sb7 = new StringBuilder("pause ");
                q74.b bVar3 = fVar.f287701q;
                sb7.append(bVar3 != null ? bVar3.f333583b : null);
                sb7.append(", playApp: ");
                do5.g gVarH2 = fVar.h2();
                sb7.append(gVarH2 != null ? Integer.valueOf(gVarH2.hashCode()) : null);
                m2.j(str2, sb7.toString(), null);
                do5.m mVarI2 = fVar.i2();
                if (mVarI2 != null) {
                    ((n) mVarI2).o0();
                    return;
                }
                return;
            }
            if (bVar2.f333584c == 3) {
                fVar.k2(aa.f382945h);
                StringBuilder sb8 = new StringBuilder("resume ");
                q74.b bVar4 = fVar.f287701q;
                sb8.append(bVar4 != null ? bVar4.f333583b : null);
                sb8.append(", playApp: ");
                do5.g gVarH22 = fVar.h2();
                sb8.append(gVarH22 != null ? Integer.valueOf(gVarH22.hashCode()) : null);
                m2.j(str2, sb8.toString(), null);
                do5.m mVarI22 = fVar.i2();
                if (mVarI22 != null) {
                    ((n) mVarI22).Z0();
                    return;
                }
                return;
            }
            fVar.k2(aa.f382945h);
            q74.b bVar5 = fVar.f287701q;
            if (bVar5 != null) {
                StringBuilder sb9 = new StringBuilder("play id: ");
                sb9.append(bVar5.f333583b);
                sb9.append(", playApp: ");
                do5.g gVarH23 = fVar.h2();
                sb9.append(gVarH23 != null ? Integer.valueOf(gVarH23.hashCode()) : null);
                m2.j(str2, sb9.toString(), null);
                do5.m mVarI23 = fVar.i2();
                if (mVarI23 != null) {
                    String clientId = bVar5.f333583b;
                    o.g(clientId, "clientId");
                    UR_C8FE.UR_9146(((n) mVarI23).getCppPointer(), clientId);
                }
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k(BallInfo ballInfo, int i16, int i17, int i18, int i19) {
        f fVar = this.f287696a;
        String str = fVar.f287700p;
        q74.b bVar = fVar.f287701q;
        if (bVar != null) {
            t8 t8Var = (t8) n0.c(t8.class);
            int i26 = bVar.f333584c;
            q74.b bVar2 = fVar.f287701q;
            ((f3) t8Var).fa(0, i26, i17, i18, i19, bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null);
        }
        if (!zh1.j.a(i17)) {
            if ((i17 == 0) || zh1.j.b(i17)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                fVar.f287706v.c(y.f444807h, Long.valueOf(jCurrentTimeMillis));
                fVar.f287706v.c(y.f444809m, Long.valueOf(jCurrentTimeMillis));
                fVar.f287706v.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (i18 == 2 || i18 == 3) {
            fVar.f287706v.c(y.f444805f, Long.valueOf(jCurrentTimeMillis2));
            fVar.f287706v.c(y.f444809m, Long.valueOf(jCurrentTimeMillis2));
            fVar.f287706v.c(y.f444806g, Long.valueOf(jCurrentTimeMillis2));
        } else {
            if (i18 == 1) {
                fVar.f287706v.c(y.f444805f, Long.valueOf(jCurrentTimeMillis2));
                fVar.f287706v.c(y.f444807h, Long.valueOf(jCurrentTimeMillis2));
                fVar.f287706v.c(y.f444808i, Long.valueOf(jCurrentTimeMillis2));
            }
        }
    }

    @Override // zh1.d0, zh1.c0
    public void k0(BallInfo ballInfo) {
        f fVar = this.f287696a;
        if (((Boolean) ((oh5.n) fVar.f287707w).getValue()).booleanValue()) {
            fVar.k2(aa.f382942e);
            fVar.f287698n.k();
        }
    }

    @Override // zh1.d0, zh1.c0
    public void v0(BallInfo ballInfo, BallInfo ballInfo2) {
        BallReportInfo ballReportInfo;
        f fVar = this.f287696a;
        String str = fVar.f287700p;
        Object[] objArr = new Object[1];
        Integer numValueOf = null;
        boolean z16 = false;
        objArr[0] = ballInfo != null ? Integer.valueOf(ballInfo.f87634d) : null;
        m2.j(str, "onFloatBallInfoReplaced type: %s", objArr);
        if (ballInfo != null && ballInfo.f87634d == fVar.f287698n.l()) {
            z16 = true;
        }
        if (z16) {
            if (ballInfo2 != null && (ballReportInfo = ballInfo2.M) != null) {
                numValueOf = Integer.valueOf(ballReportInfo.f87673f);
            }
            fVar.f287705u = numValueOf;
            fVar.j2(true, ba.f382965f);
        }
    }
}
