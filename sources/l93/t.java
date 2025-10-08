package l93;

import android.R;
import android.content.Context;
import android.os.Looper;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.q0;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import ji1.c0;
import lq1.v;
import ph5.c1;

/* loaded from: classes9.dex */
public final class t implements b93.f {

    /* renamed from: o */
    public static final g f296880o = new g(null);

    /* renamed from: p */
    public static volatile t f296881p;

    /* renamed from: d */
    public d f296882d;

    /* renamed from: e */
    public boolean f296883e;

    /* renamed from: f */
    public final s93.f f296884f;

    /* renamed from: g */
    public final s93.f f296885g;

    /* renamed from: h */
    public final oh5.g f296886h;

    /* renamed from: i */
    public int f296887i;

    /* renamed from: m */
    public h f296888m;

    /* renamed from: n */
    public final Map f296889n;

    public t() {
        s93.f fVar = new s93.f();
        this.f296884f = fVar;
        s93.f fVar2 = new s93.f();
        this.f296885g = fVar2;
        this.f296886h = oh5.h.a(i.f296859d);
        h hVar = h.f296855d;
        this.f296888m = hVar;
        this.f296889n = c1.j(new oh5.l(hVar, Float.valueOf(0.0f)), new oh5.l(h.f296856e, Float.valueOf(0.4f)), new oh5.l(h.f296857f, Float.valueOf(1.0f)));
        k kVar = new k(this);
        l lVar = new l(this);
        fVar.f354106c = kVar;
        fVar2.f354106c = lVar;
    }

    public static final void k(t tVar) {
        s93.f fVar = tVar.f296884f;
        fVar.f354104a.removeCallbacks(fVar.f354105b);
        fVar.a(fVar.f354107d);
        s93.f fVar2 = tVar.f296885g;
        fVar2.f354104a.removeCallbacks(fVar2.f354105b);
        fVar2.a(fVar2.f354107d);
        tVar.s(System.currentTimeMillis());
        zs4.b.g(new p(tVar, 1.0f));
        tVar.f296888m = h.f296857f;
    }

    public static void t(t tVar, MultiTaskInfo multiTaskInfo, k75.a aVar, boolean z16, int i16, Object obj) {
        d dVar;
        if ((i16 & 2) != 0) {
            aVar = null;
        }
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        if (!tVar.p() || (dVar = tVar.f296882d) == null) {
            return;
        }
        if (multiTaskInfo != null) {
            Object[] objArr = new Object[1];
            MultiTaskNewFloatBallView multiTaskNewFloatBallView = dVar.f296846a;
            objArr[0] = multiTaskNewFloatBallView != null ? Boolean.valueOf(multiTaskNewFloatBallView.f141744z) : null;
            m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "onFloatBallInfoChanged, show FloatBallView %b", objArr);
            MultiTaskNewFloatBallView multiTaskNewFloatBallView2 = dVar.f296846a;
            if (multiTaskNewFloatBallView2 != null && !multiTaskNewFloatBallView2.f141744z) {
                multiTaskNewFloatBallView2.u(z16, false, aVar);
            }
        } else {
            MultiTaskNewFloatBallView multiTaskNewFloatBallView3 = dVar.f296846a;
            if (multiTaskNewFloatBallView3 != null && multiTaskNewFloatBallView3.getVisibility() == 0) {
                m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "onFloatBallInfoChanged, hide FloatBallView", null);
                MultiTaskNewFloatBallView multiTaskNewFloatBallView4 = dVar.f296846a;
                if (multiTaskNewFloatBallView4 != null) {
                    multiTaskNewFloatBallView4.p(false, false, aVar);
                }
            }
        }
        MultiTaskNewFloatBallView multiTaskNewFloatBallView5 = dVar.f296846a;
        if (multiTaskNewFloatBallView5 != null) {
            multiTaskNewFloatBallView5.h(multiTaskInfo, aVar);
        }
    }

    @Override // b93.f
    public void g(boolean z16, boolean z17) {
        zs4.b.g(new r(this, z16));
    }

    @Override // c93.c
    public void h(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        if (kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            n(multiTaskInfo, aVar);
        } else {
            zs4.b.g(new o(this, multiTaskInfo, aVar));
        }
    }

    public final void l() {
        d dVar;
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d dVar2 = new d(context);
        this.f296882d = dVar2;
        WindowManager windowManager = dVar2.f296848c;
        if (windowManager != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            if (eo.h.c(26)) {
                layoutParams.type = 2038;
            } else {
                layoutParams.type = 2002;
            }
            layoutParams.format = 1;
            layoutParams.packageName = a3.f181960a.getPackageName();
            layoutParams.flags = R.style.DialogWindowTitle;
            layoutParams.gravity = 8388659;
            layoutParams.width = -2;
            layoutParams.height = -2;
            layoutParams.x = q0.f141684l + c0.f280165q;
            layoutParams.y = q0.f141685m - c0.f280162n;
            try {
                windowManager.addView(dVar2.f296846a, layoutParams);
                m2.j("MicroMsg.MultiTaskNewFloatBallContainer", "attachFloatBallViewToWindow success", null);
            } catch (Exception e16) {
                m2.n("MicroMsg.MultiTaskNewFloatBallContainer", e16, "attachFloatBallViewToWindow fail", new Object[0]);
            }
        } else {
            m2.e("MicroMsg.MultiTaskNewFloatBallContainer", "attachFloatBallViewToWindow, window manager is null", null);
        }
        boolean z16 = this.f296883e;
        if (z16) {
            d dVar3 = this.f296882d;
            if (dVar3 != null && (multiTaskNewFloatBallView = dVar3.f296846a) != null) {
                multiTaskNewFloatBallView.setNeedTranslateAnimation(z16);
            }
            this.f296883e = false;
        }
        if (!p() || (dVar = this.f296882d) == null) {
            return;
        }
        j jVar = new j(this);
        MultiTaskNewFloatBallView multiTaskNewFloatBallView2 = dVar.f296846a;
        if (multiTaskNewFloatBallView2 != null) {
            ((CopyOnWriteArraySet) multiTaskNewFloatBallView2.f141730i).add(jVar);
        }
    }

    public final void m(int i16) {
        m2.j("MicroMsg.MultiTaskNewUIManager", "ball detachFloatBallContainer", null);
        zs4.b.g(new m(this, i16));
    }

    public final void n(MultiTaskInfo multiTaskInfo, k75.a aVar) {
        try {
            this.f296883e = false;
            if (multiTaskInfo == null) {
                m2.j("MicroMsg.MultiTaskNewUIManager", "empty ball info list", null);
                m(0);
                if (aVar != null) {
                    aVar.a(null);
                    return;
                }
                return;
            }
            if (p()) {
                m2.j("MicroMsg.MultiTaskNewUIManager", "float ball already created", null);
                t(this, multiTaskInfo, aVar, false, 4, null);
            } else {
                m2.j("MicroMsg.MultiTaskNewUIManager", "float ball did not create", null);
                l();
                t(this, multiTaskInfo, aVar, false, 4, null);
                q();
            }
            r(o());
        } catch (Exception e16) {
            m2.e("MicroMsg.MultiTaskNewUIManager", "doOnFloatBallInfoChanged exp:%s", e16);
            if (aVar != null) {
                aVar.a(null);
            }
        }
    }

    public final long o() {
        return ((Number) ((oh5.n) this.f296886h).getValue()).longValue();
    }

    public final boolean p() {
        return this.f296882d != null;
    }

    public final void q() {
        Map map = f93.c.f227527a;
        f93.c.f227530d = this.f296887i;
        f93.c.f227528b = String.valueOf(System.currentTimeMillis());
        f93.c.f227529c = System.currentTimeMillis();
        Map map2 = f93.c.f227527a;
        ((LinkedHashMap) map2).clear();
        map2.put("suspended_ball_sid", f93.c.f227528b);
        map2.put("suspended_ball_startms", Long.valueOf(f93.c.f227529c));
        map2.put("suspended_ball_source", Integer.valueOf(f93.c.f227530d));
        ((kq1.a) ((v) n0.c(v.class))).lc("generate_suspended_ball", map2, 33488);
    }

    public final void r(long j16) {
        this.f296884f.a(j16);
        if (7000 < j16) {
            j16 = 7000;
        }
        this.f296885g.a(j16);
        s(System.currentTimeMillis());
        zs4.b.g(new p(this, 1.0f));
        this.f296888m = h.f296857f;
        m2.j("MicroMsg.MultiTaskNewUIManager", "start timer", null);
    }

    public final void s(long j16) {
        if (j16 > System.currentTimeMillis()) {
            j16 = System.currentTimeMillis();
        }
        r4.H("multi_task_ui_storage").y("multi_task_float_ball_create_time", j16);
    }
}
