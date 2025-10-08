package k84;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.mm.plugin.ting.playapp.custom.TingCustomFlotBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.unit_rc.WeakPtr;
import java.util.Objects;
import ji1.v;
import kotlin.jvm.internal.o;
import oh5.n;
import pa0.d3;
import pa0.f3;
import pa0.i3;
import urgen.ur_2BA9.UR_882D;
import vj.aa;
import vj.ba;
import vj.s8;
import vj.t8;
import vj.v8;
import x74.m;
import zh1.y;
import zh1.z;

/* loaded from: classes9.dex */
public final class f extends com.tencent.mm.plugin.ball.service.d {
    public final d A;

    /* renamed from: n */
    public final g84.c f287698n;

    /* renamed from: o */
    public final WeakPtr f287699o;

    /* renamed from: p */
    public final String f287700p;

    /* renamed from: q */
    public q74.b f287701q;

    /* renamed from: r */
    public final boolean f287702r;

    /* renamed from: s */
    public boolean f287703s;

    /* renamed from: t */
    public final boolean f287704t;

    /* renamed from: u */
    public Integer f287705u;

    /* renamed from: v */
    public final v f287706v;

    /* renamed from: w */
    public final oh5.g f287707w;

    /* renamed from: x */
    public q74.a f287708x;

    /* renamed from: y */
    public final oh5.g f287709y;

    /* renamed from: z */
    public final a f287710z;

    public f(g84.c playAppConfig, WeakPtr playAppRef) {
        o.g(playAppConfig, "playAppConfig");
        o.g(playAppRef, "playAppRef");
        this.f287698n = playAppConfig;
        this.f287699o = playAppRef;
        this.f287700p = "MicroMsg.TingPlayAppMinimizeHelper." + playAppConfig.q();
        this.f287702r = true;
        this.f287704t = true;
        this.f287706v = new v();
        this.f287707w = oh5.h.a(e.f287697d);
        this.f287709y = oh5.h.a(new c(this));
        this.f287710z = new a(this);
        this.A = new d(this);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        boolean zAa = ((i3) ((v8) n0.c(v8.class))).aa();
        m2.j(this.f287700p, "onReceivedFinishWhenSwitchBallEvent fromFloatBall: " + zAa, null);
        if (zAa) {
            i3 i3Var = (i3) ((v8) n0.c(v8.class));
            TingFlutterActivity tingFlutterActivity = i3Var.f325980e;
            if (tingFlutterActivity != null) {
                tingFlutterActivity.finish();
            }
            i3Var.ga(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean T() {
        String str;
        if (B1()) {
            return false;
        }
        StringBuilder sb6 = new StringBuilder("addTingFloatBall type: ");
        q74.b bVar = this.f287701q;
        sb6.append(bVar != null ? bVar.f333582a : null);
        m2.j(this.f287700p, sb6.toString(), null);
        boolean zBooleanValue = ((Boolean) ((n) this.f287707w).getValue()).booleanValue();
        boolean z16 = this.f287702r;
        if (zBooleanValue) {
            q74.b bVar2 = this.f287701q;
            b2(bVar2 != null ? bVar2.f333585d : null);
            d2(2);
            U1(2);
            BallInfo.BallButtonInfo ballButtonInfo = this.f87720d.f87642o;
            q74.b bVar3 = this.f287701q;
            ballButtonInfo.f87657d = m.a(bVar3 != null ? bVar3.f333584c : 0);
            ballButtonInfo.f87658e = z16;
            BallInfo ballInfo = this.f87720d;
            ballInfo.f87633J = false;
            ballInfo.I = true;
        } else {
            U1(3);
            q74.a aVarG2 = g2();
            if (aVarG2 != 0) {
                this.f87720d.f87638h = (View) aVarG2;
                aVarG2.a(this.f287701q);
                aVarG2.setOnCoverClickListener((View.OnClickListener) ((n) this.f287709y).getValue());
            }
            BallInfo ballInfo2 = this.f87720d;
            if (ballInfo2.f87639i == null) {
                ballInfo2.f87639i = new Point();
            }
            this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.zy);
            this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.zx);
            BallInfo ballInfo3 = this.f87720d;
            ballInfo3.f87633J = false;
            ballInfo3.I = true;
            ballInfo3.F = true;
            ballInfo3.L = false;
            ballInfo3.f87646s = this.f287704t;
            ballInfo3.H = 2048;
            ballInfo3.f87641n = 2;
            q74.b bVar4 = this.f287701q;
            boolean zA = m.a(bVar4 != null ? bVar4.f333584c : 0);
            BallInfo.BallButtonInfo ballButtonInfo2 = ballInfo3.f87642o;
            ballButtonInfo2.f87657d = zA;
            ballButtonInfo2.f87658e = z16;
            ballButtonInfo2.f87661h = true;
            int iA = a3.a(R.color.FG_0);
            ballButtonInfo2.f87660g = iA;
            ballButtonInfo2.f87663m = iA;
            BallInfo.BallBlurInfo ballBlurInfo = this.f87720d.f87643p;
            ballBlurInfo.f87656f = Integer.valueOf(a3.a(R.color.f));
            q74.b bVar5 = this.f287701q;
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
        boolean z17 = this.f287703s;
        v vVar = this.f287706v;
        if (z17) {
            vVar.c(y.f444809m, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444807h, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444805f, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
        } else {
            vVar.c(y.f444803d, Long.valueOf(jCurrentTimeMillis));
            vVar.c(y.f444804e, Long.valueOf(jCurrentTimeMillis));
            q74.b bVar6 = this.f287701q;
            if (bVar6 != null) {
                t8 t8Var = (t8) n0.c(t8.class);
                int i16 = bVar6.f333584c;
                q74.b bVar7 = this.f287701q;
                ((f3) t8Var).ma(0, i16, bVar7 != null ? bVar7.f333587f : null, bVar7 != null ? bVar7.f333588g : null);
            }
        }
        q74.b bVar8 = this.f287701q;
        if (bVar8 != null) {
            t8 t8Var2 = (t8) n0.c(t8.class);
            int i17 = bVar8.f333584c;
            q74.b bVar9 = this.f287701q;
            ((f3) t8Var2).ga(0, i17, bVar9 != null ? bVar9.f333587f : null, bVar9 != null ? bVar9.f333588g : null);
        }
        this.f287703s = true;
        return true;
    }

    public final q74.a g2() {
        if (this.f287708x == null) {
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            this.f287708x = new TingCustomFlotBallView(context);
        }
        return this.f287708x;
    }

    public final do5.g h2() {
        WeakPtr weakPtr = this.f287699o;
        if (weakPtr != null) {
            return (do5.g) weakPtr.lock();
        }
        return null;
    }

    public final do5.m i2() {
        do5.g gVarH2 = h2();
        if (gVarH2 != null) {
            return ((do5.i) gVarH2).g0();
        }
        return null;
    }

    public final void j2(boolean z16, ba closeType) {
        do5.g gVar;
        o.g(closeType, "closeType");
        String str = this.f287700p;
        m2.j(str, "removeTingFloatBall stop: " + z16 + ", closeType: " + closeType, null);
        a0();
        if (z16) {
            StringBuilder sb6 = new StringBuilder("stop ");
            q74.b bVar = this.f287701q;
            sb6.append(bVar != null ? bVar.f333583b : null);
            sb6.append(", playApp: ");
            do5.g gVarH2 = h2();
            sb6.append(gVarH2 != null ? Integer.valueOf(gVarH2.hashCode()) : null);
            m2.j(str, sb6.toString(), null);
            do5.m mVarI2 = i2();
            if (mVarI2 != null) {
                ((do5.n) mVarI2).stop();
            }
            WeakPtr weakPtr = this.f287699o;
            if (weakPtr != null && (gVar = (do5.g) weakPtr.lock()) != null) {
                UR_882D.UR_07D7(((do5.i) gVar).getCppPointer());
            }
            y yVar = y.f444810n;
            v vVar = this.f287706v;
            z.a(vVar, yVar, null, 2, null);
            Objects.toString(closeType);
            vVar.b();
            q74.b bVar2 = this.f287701q;
            if (bVar2 != null) {
                t8 t8Var = (t8) n0.c(t8.class);
                int i16 = bVar2.f333584c;
                int i17 = closeType.f382968d;
                Integer num = this.f287705u;
                q74.b bVar3 = this.f287701q;
                ((f3) t8Var).da(0, i16, i17, num, bVar3 != null ? bVar3.f333587f : null, bVar3 != null ? bVar3.f333588g : null, this.f287706v);
            }
            this.f287705u = null;
            vVar.d();
            this.f287703s = false;
            this.f287701q = null;
            this.f287708x = null;
        }
    }

    public final void k2(aa aaVar) {
        do5.m mVarG0;
        do5.a aVarJ0;
        Objects.toString(aaVar);
        q74.b bVar = this.f287701q;
        if (bVar != null) {
            t8 t8Var = (t8) n0.c(t8.class);
            do5.g gVarH2 = h2();
            int iJ0 = (gVarH2 == null || (mVarG0 = ((do5.i) gVarH2).g0()) == null || (aVarJ0 = ((do5.n) mVarG0).j0()) == null) ? 0 : ((do5.c) aVarJ0).j0();
            int i16 = bVar.f333584c;
            q74.b bVar2 = this.f287701q;
            ((f3) t8Var).aa(iJ0, i16, aaVar, bVar2 != null ? bVar2.f333587f : null, bVar2 != null ? bVar2.f333588g : null);
        }
    }
}
