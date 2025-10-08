package ad4;

import android.content.res.Resources;
import android.graphics.Point;
import android.view.View;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import s95.m;
import s95.o;
import t50.q;
import t50.t;
import vt.i0;
import wt.e0;
import yc4.v;

/* loaded from: classes13.dex */
public class c extends com.tencent.mm.plugin.ball.service.d {

    /* renamed from: n */
    public long f2557n = 0;

    /* renamed from: o */
    public long f2558o = 0;

    public c(a aVar) {
        x(9, "VOIPFloatBall");
        A1().f87673f = 10;
        if (v.fa() != null) {
            A1().f87674g = String.valueOf(v.fa().n());
        }
        G0();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void P1() {
        m2.j("MicroMsg.VoipFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent, currentSituation:%s", Long.valueOf(this.f2558o));
        if (v.fa().f166578e) {
            return;
        }
        if (gp.b.H()) {
            ((t) ((q) n0.c(q.class))).getClass();
            e3.sa().C(false);
        } else if (gp.b.j() != 0) {
            if (((o) n0.c(o.class)).E8()) {
                ((o) n0.c(o.class)).S();
            } else {
                ((m) n0.c(m.class)).S();
            }
        }
    }

    public void g2(int i16, boolean z16, View view, long j16) throws Resources.NotFoundException {
        h2(i16, z16, view, j16, false);
    }

    public void h2(int i16, boolean z16, View view, long j16, boolean z17) throws Resources.NotFoundException {
        if (view != null) {
            if (i16 == 4 || i16 == 8) {
                if (!B1()) {
                    a aVar = new a(this, i16, view, z16, z17, j16);
                    long j17 = this.f2557n + 200;
                    boolean z18 = x8.f182599a;
                    long jCurrentTimeMillis = j17 - System.currentTimeMillis();
                    if (jCurrentTimeMillis <= 0) {
                        aVar.run();
                        return;
                    } else {
                        m2.j("MicroMsg.VoipFloatBallHelper", "addVoipView, no ball, add delayed:%s", Long.valueOf(jCurrentTimeMillis));
                        x3.i(aVar, jCurrentTimeMillis);
                        return;
                    }
                }
                if (this.f87720d.f87638h == view) {
                    m2.j("MicroMsg.VoipFloatBallHelper", "addVoipView, has ball, state:%s, view:%s", Integer.valueOf(i16), view);
                    return;
                }
                m2.j("MicroMsg.VoipFloatBallHelper", "addVoipView, has ball, but view is different, state:%s, view:%s, ballInfo.customView:%s", Integer.valueOf(i16), view, this.f87720d.f87638h);
                BallInfo ballInfo = this.f87720d;
                ballInfo.I = true;
                ballInfo.f87638h = view;
                ballInfo.f87633J = false;
                ballInfo.f87646s = false;
                ballInfo.F = true;
                if (!z16) {
                    ballInfo.H = i16;
                } else if (i16 == 4) {
                    ballInfo.H = 512;
                } else if (i16 == 8) {
                    ballInfo.H = 1024;
                }
                k2(i16, z16, z17);
                j2(i16, z16);
                ((i0) ((e0) n0.c(e0.class))).da().T(false);
                this.f2558o = j16;
                c1();
            }
        }
    }

    public void i2(FrameLayout frameLayout) {
        if (!B1()) {
            m2.j("MicroMsg.VoipFloatBallHelper", "removeVoipView, no ball, view:%s", frameLayout);
            return;
        }
        m2.j("MicroMsg.VoipFloatBallHelper", "removeVoipView, has ball, view:%s", frameLayout);
        boolean z16 = x8.f182599a;
        this.f2557n = System.currentTimeMillis();
        this.f2558o = 0L;
        a0();
    }

    public final void j2(int i16, boolean z16) throws Resources.NotFoundException {
        if (z16 || i16 == 4) {
            BallInfo ballInfo = this.f87720d;
            if (ballInfo.N == null) {
                ballInfo.N = new gi1.d();
            }
        }
        if (z16) {
            lk.e(a3.f181960a, R.dimen.dv);
            int iE = lk.e(a3.f181960a, R.dimen.a0y);
            int iE2 = lk.e(a3.f181960a, R.dimen.a0y);
            int iE3 = lk.e(a3.f181960a, R.dimen.a0x);
            this.f87720d.N.f247257a = new Point(iE, iE3);
            this.f87720d.N.f247258b = new Point(iE2, iE3);
            return;
        }
        if (i16 != 4) {
            this.f87720d.N = null;
            return;
        }
        lk.e(a3.f181960a, R.dimen.dv);
        int iE4 = lk.e(a3.f181960a, R.dimen.a10);
        int iE5 = lk.e(a3.f181960a, R.dimen.a0z);
        int iE6 = lk.e(a3.f181960a, R.dimen.a0w);
        int iE7 = lk.e(a3.f181960a, R.dimen.a0v);
        this.f87720d.N.f247257a = new Point(iE4, iE5);
        this.f87720d.N.f247258b = new Point(iE6, iE7);
        gi1.d dVar = this.f87720d.N;
        Point point = dVar.f247257a;
        Point point2 = dVar.f247258b;
    }

    public void k2(int i16, boolean z16, boolean z17) throws Resources.NotFoundException {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo.f87639i == null) {
            ballInfo.f87639i = new Point();
        }
        lk.e(a3.f181960a, R.dimen.dv);
        if (i16 == 8) {
            if (z16) {
                this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.a0y);
                this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.a0x);
            } else {
                this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.a0w);
                this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.a0v);
            }
        } else if (i16 == 4) {
            if (z16) {
                this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.a0y);
                this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.a0x);
            } else {
                this.f87720d.f87639i.x = lk.e(a3.f181960a, R.dimen.a10);
                this.f87720d.f87639i.y = lk.e(a3.f181960a, R.dimen.a0z);
            }
        }
        if (z17) {
            Point point = this.f87720d.f87639i;
            int i17 = point.x;
            point.x = point.y;
            point.y = i17;
        }
        Point point2 = this.f87720d.f87639i;
    }
}
