package qi0;

import android.content.res.Resources;
import android.graphics.Point;
import android.widget.FrameLayout;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import vt.i0;
import wt.e0;
import wt.f0;

/* loaded from: classes13.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final zh1.t f337192a;

    /* renamed from: b, reason: collision with root package name */
    public long f337193b;

    /* renamed from: c, reason: collision with root package name */
    public final e f337194c;

    public f(zh1.t tVar, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 1) != 0) {
            ((i0) ((f0) n0.c(f0.class))).getClass();
            tVar = new com.tencent.mm.plugin.ball.service.d();
        }
        this.f337192a = tVar;
        this.f337194c = new e(this);
        tVar.x(21, "LiveFloatBall");
        ((com.tencent.mm.plugin.ball.service.d) tVar).A1().f87673f = 15;
        tVar.g0();
    }

    public final void a(Point newSize) {
        kotlin.jvm.internal.o.g(newSize, "newSize");
        zh1.t tVar = this.f337192a;
        Point point = ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i;
        if (point != null && point.x == newSize.x) {
            Point point2 = ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i;
            if (point2 != null && point2.y == newSize.y) {
                m2.j("MicroMsg.LiveFloatBallHelper", "adjustFloatBallSize same donothing, width:" + newSize.x + ", height:" + newSize.y, null);
                return;
            }
        }
        e(newSize);
        tVar.G0();
        m2.j("MicroMsg.LiveFloatBallHelper", "adjustFloatBallSize width:" + newSize.x + ", height:" + newSize.y, null);
    }

    public final void b() {
        ((com.tencent.mm.plugin.ball.service.d) this.f337192a).f87720d.G.remove("is_pause_replace_state");
        ((i0) ((e0) n0.c(e0.class))).da().n0(21, this.f337194c);
    }

    public final void c() {
        zh1.t tVar = this.f337192a;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.M.f87677m = 3;
        ((i0) ((e0) n0.c(e0.class))).da().b0(((com.tencent.mm.plugin.ball.service.d) tVar).f87720d);
    }

    public final void d(FrameLayout frameLayout) {
        zh1.t tVar = this.f337192a;
        if (!((com.tencent.mm.plugin.ball.service.d) tVar).B1()) {
            m2.j("MicroMsg.LiveFloatBallHelper", "removeVoipView, no ball, view:%s", frameLayout);
            return;
        }
        m2.j("MicroMsg.LiveFloatBallHelper", "removeVoipView, has ball, view:%s", frameLayout);
        boolean z16 = x8.f182599a;
        this.f337193b = System.currentTimeMillis();
        tVar.a0();
    }

    public final void e(Point point) throws Resources.NotFoundException {
        zh1.t tVar = this.f337192a;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i = new Point();
        lk.e(a3.f181960a, R.dimen.f36550dv);
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i.x = point.x;
        ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i.y = point.y;
        Point point2 = ((com.tencent.mm.plugin.ball.service.d) tVar).f87720d.f87639i;
    }

    public final void f(t tVar) {
        zh1.t tVar2 = this.f337192a;
        ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87673f = tVar.f337237d;
        ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87674g = String.valueOf(tVar.f337234a);
        ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87675h = tVar.f337235b ? "1" : "2";
        ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87671d = tVar.f337236c;
        ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87677m = tVar.f337238e;
        int i16 = ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87673f;
        String str = ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87674g;
        String str2 = ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87675h;
        int i17 = ((com.tencent.mm.plugin.ball.service.d) tVar2).f87720d.M.f87671d;
    }
}
