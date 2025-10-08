package gv;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.feature.brandservice.flutter.magicbrush.biz.MagicBrandBaseFeatureService$preCleanFileEvent$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import gv.e1;
import kotlin.jvm.internal.o;
import rd5.t0;
import tq4.lf;

/* loaded from: classes8.dex */
public abstract class i1 extends bv4.w implements fv.t {

    /* renamed from: e */
    public v0 f256284e;

    /* renamed from: p */
    public final MagicBrandBaseFeatureService$preCleanFileEvent$1 f256292p;

    /* renamed from: d */
    public final oh5.g f256283d = oh5.h.a(new d1(this));

    /* renamed from: f */
    public long f256285f = -1;

    /* renamed from: g */
    public final oh5.g f256286g = oh5.h.a(new f1(this));

    /* renamed from: h */
    public boolean f256287h = true;

    /* renamed from: i */
    public final Runnable f256288i = new b1(this);

    /* renamed from: m */
    public final q3 f256289m = new q3(Looper.getMainLooper());

    /* renamed from: n */
    public final Runnable f256290n = new y0(this);

    /* renamed from: o */
    public final z0 f256291o = new z0(this);

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.feature.brandservice.flutter.magicbrush.biz.MagicBrandBaseFeatureService$preCleanFileEvent$1] */
    public i1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f256292p = new IListener<BeforeAggressiveCleanCacheEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.magicbrush.biz.MagicBrandBaseFeatureService$preCleanFileEvent$1
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
                o.g(event, "event");
                ((t0) t0.f344539d).B(new e1(event, this.f62123d));
                return false;
            }
        };
    }

    private final String Ma() {
        return "MagicBrushBrandStability_" + ya();
    }

    public static final void aa(i1 i1Var, int i16, String frameSetName, String data) {
        v0 v0Var = i1Var.f256284e;
        if (v0Var != null) {
            lf0.g gVar = new lf0.g();
            gVar.h("frameSetName", frameSetName);
            gVar.o("preLayoutScene", i16);
            String string = gVar.toString();
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            kotlin.jvm.internal.o.g(data, "data");
            ah0.v.V(new s0(i16, v0Var, frameSetName, data, string));
        }
    }

    public static final boolean da(i1 i1Var) {
        r4 r4VarH = r4.H(i1Var.Ma());
        int iN = r4VarH.n("crashCount", 0);
        long jP = r4VarH.p("lastCrashTimeStamp", -1L);
        int iN2 = r4VarH.n("lastCrashVersion", -1);
        m2.j(i1Var.hb(), "hy: stability log: crashCount: " + iN + ", lastCrashTimeStamp: " + jP + ", lastCrashVersion: " + iN2, null);
        oh5.g gVar = i1Var.f256286g;
        boolean z16 = jP != -1 && (SystemClock.elapsedRealtime() - jP) / ((long) 1000) > ((x0) ((oh5.n) gVar).getValue()).f256351c;
        boolean z17 = (iN2 == -1 || iN2 == lf.f366626g) ? false : true;
        if (!z16 && !z17) {
            boolean z18 = iN < ((x0) ((oh5.n) gVar).getValue()).f256350b;
            if (!z18) {
                ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandStabilityClose", 1, null, 1.0f);
            }
            return z18;
        }
        m2.j(i1Var.hb(), "hy: recover status because shouldRecoverForTimeout " + z16 + ", shouldRecoverForVersion " + z17, null);
        ((y33.i) bv4.n0.c(y33.i.class)).xb("MagicBrandStabilityRecover", 1, null, 1.0f);
        r4 r4VarH2 = r4.H(i1Var.Ma());
        r4VarH2.x("crashCount", 0);
        r4VarH2.y("lastCrashTimeStamp", -1L);
        r4VarH2.x("lastCrashVersion", -1);
        return true;
    }

    public final String hb() {
        return "MicroMsg.MagicBrandBaseFeatureService." + ya();
    }

    public String Ba() {
        j23.t tVarB0;
        String strE;
        v0 v0Var = this.f256284e;
        return (v0Var == null || (tVarB0 = v0Var.b0()) == null || (strE = tVarB0.e()) == null) ? ((w33.e) ((x33.i) bv4.n0.c(x33.i.class))).Ba(Ca()) : strE;
    }

    public abstract String Ca();

    public abstract lk0.a0 Fa();

    public abstract int Ia();

    public final boolean Ka() {
        return ((Boolean) ((oh5.n) this.f256283d).getValue()).booleanValue();
    }

    public abstract boolean Na();

    public void Pa(long j16, String frameSetName, String frameSetData) {
        kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
        kotlin.jvm.internal.o.g(frameSetData, "frameSetData");
        m2.j(hb(), "notifyFrameSetInfo " + j16 + ' ' + frameSetName + ' ' + frameSetData.length(), null);
        ah0.v.V(new a1(this, frameSetName, frameSetData));
    }

    public synchronized void Ra(String eventName) {
        String string;
        kotlin.jvm.internal.o.g(eventName, "eventName");
        if (!Ka()) {
            m2.e(hb(), "dispatch event not open!", null);
            return;
        }
        m2.j(hb(), "notifyStateChange ".concat(eventName), null);
        if (kotlin.jvm.internal.o.b(eventName, "brandServiceBoxClick")) {
            lf0.g gVar = new lf0.g();
            gVar.h("eventName", eventName);
            gVar.p(AppMeasurement.Param.TIMESTAMP, System.currentTimeMillis());
            string = gVar.toString();
        } else {
            lf0.g gVar2 = new lf0.g();
            gVar2.h("eventName", eventName);
            string = gVar2.toString();
        }
        kotlin.jvm.internal.o.d(string);
        hb();
        c1 c1Var = new c1(this, string);
        if (kotlin.jvm.internal.o.b(eventName, "brandServiceBoxClick")) {
            ga(7);
            lk0.a0 a0VarFa = Fa();
            synchronized (a0VarFa) {
                if (a0VarFa.f298530g) {
                    c1Var.run();
                } else {
                    a0VarFa.f298531h.add(c1Var);
                }
            }
        } else {
            c1Var.run();
        }
    }

    public abstract void Sa();

    /* JADX WARN: Removed duplicated region for block: B:66:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void Ta() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gv.i1.Ta():void");
    }

    public abstract boolean cb();

    public final synchronized boolean ga(int i16) {
        if (!Ka()) {
            m2.e(hb(), "create not open!", null);
            return false;
        }
        this.f256289m.removeCallbacksAndMessages(null);
        if (this.f256287h && !fv.y.f233757a.contains(Integer.valueOf(i16))) {
            m2.j(hb(), "canDestroy set to false, scene: " + i16, null);
            this.f256287h = false;
        }
        if (this.f256287h) {
            Runnable task = this.f256288i;
            kotlin.jvm.internal.o.g(task, "task");
            q3 q3Var = this.f256289m;
            q3Var.removeCallbacksAndMessages(null);
            q3Var.postDelayed(task, 60000L);
        }
        if (this.f256284e != null) {
            m2.e(hb(), "has created, skip biz create, scene: " + i16, null);
            return false;
        }
        m2.j(hb(), "createBrandServiceBiz scene:" + i16, null);
        this.f256284e = ma(i16);
        return true;
    }

    public abstract v0 ma(int i16);

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f256291o);
        alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        v0 v0Var = this.f256284e;
        if (v0Var != null) {
            v0Var.I();
        }
        this.f256284e = null;
        this.f256287h = true;
        AppExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(this.f256291o);
        dead();
    }

    public synchronized void sa(int i16) {
        if (this.f256284e == null) {
            m2.j(hb(), "destroyBrandServiceBiz hasDestroy", null);
            return;
        }
        tk0.l0 l0Var = tk0.l0.f365117a;
        m2.j("MicroMsg.MagicSclBrandReporter", "clearCardExposeKeys", null);
        tk0.l0.f365119c.clear();
        this.f256285f = -1L;
        m2.j(hb(), "destroyBrandServiceBiz " + i16, null);
        v0 v0Var = this.f256284e;
        if (v0Var != null) {
            v0Var.I();
        }
        this.f256284e = null;
        this.f256287h = true;
    }

    public abstract String ya();
}
