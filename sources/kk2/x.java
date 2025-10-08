package kk2;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.g4;
import com.tencent.mm.plugin.magicbrush.g5;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import j23.c0;
import j23.e0;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import p23.p0;
import p23.r0;
import ph5.n0;

@cv4.b
/* loaded from: classes8.dex */
public final class x extends bv4.w implements yb5.f, j23.q, c0 {

    /* renamed from: s, reason: collision with root package name */
    public static final AtomicInteger f290880s = new AtomicInteger(1);

    /* renamed from: t, reason: collision with root package name */
    public static final oh5.g f290881t = oh5.h.a(l.f290864d);

    /* renamed from: d, reason: collision with root package name */
    public e0 f290882d;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f290885g;

    /* renamed from: i, reason: collision with root package name */
    public View f290887i;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f290883e = oh5.h.a(new m(this));

    /* renamed from: f, reason: collision with root package name */
    public final HashSet f290884f = new HashSet();

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f290886h = oh5.h.a(w.f290879d);

    /* renamed from: m, reason: collision with root package name */
    public final Handler f290888m = new Handler(Looper.getMainLooper());

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f290889n = new o(this);

    /* renamed from: o, reason: collision with root package name */
    public final SparseArray f290890o = new SparseArray();

    /* renamed from: p, reason: collision with root package name */
    public String f290891p = FlattProperty.PROC_MM;

    /* renamed from: q, reason: collision with root package name */
    public String f290892q = FlattProperty.PROC_MM;

    /* renamed from: r, reason: collision with root package name */
    public final String f290893r = "ilinkres_1b31184b";

    @Override // j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        ga(new t(msg));
    }

    @Override // j23.c0
    public void J2(int i16, View view, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(view, "view");
    }

    @Override // j23.q
    public void S7() {
        ue.e.e(new s(this));
    }

    public boolean aa(String name, String data) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(data, "data");
        e0 e0Var = this.f290882d;
        if (e0Var != null) {
            ((r0) e0Var).o(name, data);
            return true;
        }
        m2.e("MagicRewardFeatureService", "try to dispatch " + name + " with data " + data + ", but biz not found", null);
        return false;
    }

    @Override // j23.q
    public void b() {
        ga(u.f290872d);
    }

    public final void da() {
        Handler handler = this.f290888m;
        Runnable runnable = this.f290889n;
        handler.removeCallbacks(runnable);
        if (this.f290882d == null) {
            String strFa = fa();
            if (strFa == null) {
                m2.e("MagicRewardFeatureService", "pkg not found, setup biz failed", null);
                return;
            }
            m2.j("MagicRewardFeatureService", "setup biz with version: ".concat(strFa), null);
            MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
            k bizContext = (k) ((oh5.n) this.f290883e).getValue();
            kotlin.jvm.internal.o.g(bizContext, "bizContext");
            mBBuildConfig.f139142v = bizContext;
            mBBuildConfig.f139136p = this;
            mBBuildConfig.a(n0.r0(((k5) ((w3) bv4.n0.c(w3.class))).ma("MagicReward"), ph5.c0.i(new lk2.a(), new lk2.c(), new lk2.b())));
            mBBuildConfig.f139140t = ((y33.i) bv4.n0.c(y33.i.class)).ah(0.001f);
            mBBuildConfig.f139131h = true;
            e0 e0VarAa = ((g5) ((g4) bv4.n0.c(g4.class))).aa("MagicReward");
            r0 r0Var = (r0) e0VarAa;
            r0Var.u(this);
            r0Var.A(mBBuildConfig);
            String str = (String) ((oh5.n) f290881t).getValue();
            kotlin.jvm.internal.o.f(str, "access$getBASIC_LIB(...)");
            e0.j(e0VarAa, str, null, 2, null);
            r0Var.w(new p0(r0Var));
            ma(e0VarAa);
        }
        if (this.f290885g == null) {
            handler.postDelayed(runnable, 30000L);
        }
    }

    public String fa() {
        WxUdrResource wxUdrResourceMa = ((com.tencent.mm.udr.r0) ((com.tencent.mm.udr.e0) bv4.n0.c(com.tencent.mm.udr.e0.class))).ma(this.f290893r, "MagicReward");
        if (wxUdrResourceMa != null) {
            return Integer.valueOf(wxUdrResourceMa.version).toString();
        }
        return null;
    }

    public final void ga(di5.l lVar) {
        HashSet hashSetO0;
        synchronized (this.f290884f) {
            hashSetO0 = n0.O0(this.f290884f);
        }
        ue.e.e(new p(hashSetO0, lVar));
    }

    @Override // j23.c0
    public void j7(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MagicRewardFeatureService", "canvas " + i16 + " destroy", null);
        FrameLayout frameLayout = this.f290885g;
        if (frameLayout != null) {
            frameLayout.removeView(view);
        }
        this.f290887i = null;
    }

    public final void ma(e0 e0Var) {
        if (e0Var == null && this.f290882d != null) {
            this.f290891p = FlattProperty.PROC_MM;
            this.f290892q = FlattProperty.PROC_MM;
            SparseArray sparseArray = this.f290890o;
            SparseArray sparseArrayClone = sparseArray.clone();
            kotlin.jvm.internal.o.f(sparseArrayClone, "clone(...)");
            sparseArray.clear();
            int size = sparseArrayClone.size();
            for (int i16 = 0; i16 < size; i16++) {
                sparseArrayClone.keyAt(i16);
                ((di5.l) sparseArrayClone.valueAt(i16)).invoke(yb5.h.f433687m);
            }
        }
        this.f290882d = e0Var;
    }

    @Override // j23.c0
    public void z6(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MagicRewardFeatureService", "canvas " + i16 + " created", null);
        this.f290887i = view;
        FrameLayout frameLayout = this.f290885g;
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }
}
