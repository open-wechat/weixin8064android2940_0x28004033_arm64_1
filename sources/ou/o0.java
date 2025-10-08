package ou;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.BeforeAggressiveCleanCacheEvent;
import com.tencent.mm.feature.brandecs.flutter.magicbrush.biz.MagicEcsTLBaseFeatureService$preCleanFileEvent$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import kotlin.jvm.internal.o;
import ou.k0;
import rd5.t0;
import tq4.lf;

/* loaded from: classes8.dex */
public abstract class o0 extends bv4.w {

    /* renamed from: e, reason: collision with root package name */
    public c0 f322418e;

    /* renamed from: p, reason: collision with root package name */
    public final MagicEcsTLBaseFeatureService$preCleanFileEvent$1 f322426p;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f322417d = oh5.h.a(new j0(this));

    /* renamed from: f, reason: collision with root package name */
    public long f322419f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f322420g = oh5.h.a(new l0(this));

    /* renamed from: h, reason: collision with root package name */
    public boolean f322421h = true;

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f322422i = new h0(this);

    /* renamed from: m, reason: collision with root package name */
    public final q3 f322423m = new q3(Looper.getMainLooper());

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f322424n = new f0(this);

    /* renamed from: o, reason: collision with root package name */
    public final g0 f322425o = new g0(this);

    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.feature.brandecs.flutter.magicbrush.biz.MagicEcsTLBaseFeatureService$preCleanFileEvent$1] */
    public o0() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f322426p = new IListener<BeforeAggressiveCleanCacheEvent>(b0Var) { // from class: com.tencent.mm.feature.brandecs.flutter.magicbrush.biz.MagicEcsTLBaseFeatureService$preCleanFileEvent$1
            {
                this.__eventId = 1489935310;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BeforeAggressiveCleanCacheEvent event = (BeforeAggressiveCleanCacheEvent) iEvent;
                o.g(event, "event");
                ((t0) t0.f344539d).B(new k0(event, this.f62120d));
                return false;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String Ra() {
        return "MicroMsg.MagicEcsTLBaseFeatureService." + sa();
    }

    public static final boolean aa(o0 o0Var) {
        r4 r4VarH = r4.H(o0Var.Ca());
        int iN = r4VarH.n("crashCount", 0);
        long jP = r4VarH.p("lastCrashTimeStamp", -1L);
        int iN2 = r4VarH.n("lastCrashVersion", -1);
        m2.j(o0Var.Ra(), "hy: stability log: crashCount: " + iN + ", lastCrashTimeStamp: " + jP + ", lastCrashVersion: " + iN2, null);
        oh5.g gVar = o0Var.f322420g;
        boolean z16 = jP != -1 && (SystemClock.elapsedRealtime() - jP) / ((long) 1000) > ((e0) ((oh5.n) gVar).getValue()).f322381c;
        boolean z17 = (iN2 == -1 || iN2 == lf.f366626g) ? false : true;
        if (!z16 && !z17) {
            return iN < ((e0) ((oh5.n) gVar).getValue()).f322380b;
        }
        m2.j(o0Var.Ra(), "hy: recover status because shouldRecoverForTimeout " + z16 + ", shouldRecoverForVersion " + z17, null);
        r4 r4VarH2 = r4.H(o0Var.Ca());
        r4VarH2.x("crashCount", 0);
        r4VarH2.y("lastCrashTimeStamp", -1L);
        r4VarH2.x("lastCrashVersion", -1);
        return true;
    }

    public abstract lk0.a0 Ba();

    public final String Ca() {
        return "MagicBrushBrandStability_" + sa();
    }

    public abstract boolean Fa();

    public abstract boolean Ia();

    public synchronized void Ka(String eventName) {
        String string;
        kotlin.jvm.internal.o.g(eventName, "eventName");
        if (!((Boolean) ((oh5.n) this.f322417d).getValue()).booleanValue()) {
            m2.e(Ra(), "dispatch event not open!", null);
            return;
        }
        m2.j(Ra(), "notifyStateChange ".concat(eventName), null);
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
        Ra();
        i0 i0Var = new i0(this, string);
        if (kotlin.jvm.internal.o.b(eventName, "brandServiceBoxClick")) {
            fa(7);
            lk0.a0 a0VarBa = Ba();
            synchronized (a0VarBa) {
                if (a0VarBa.f298530g) {
                    i0Var.run();
                } else {
                    a0VarBa.f298531h.add(i0Var);
                }
            }
        } else {
            i0Var.run();
        }
    }

    public abstract void Ma();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void Na() {
        /*
            r9 = this;
            java.lang.String r0 = "has crashed for "
            monitor-enter(r9)
            ou.c0 r1 = r9.f322418e     // Catch: java.lang.Throwable -> Ld8
            r2 = 0
            if (r1 != 0) goto L13
            java.lang.String r0 = r9.Ra()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = "service already destroyed"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)     // Catch: java.lang.Throwable -> Ld8
            monitor-exit(r9)
            return
        L13:
            boolean r1 = com.tencent.mm.storage.i1.f183474d     // Catch: java.lang.Throwable -> Ld8
            if (r1 != 0) goto L26
            java.lang.String r0 = r9.Ra()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = "recreateBrandServiceBiz but not inBox, just destroy"
            com.tencent.mm.sdk.platformtools.m2.s(r0, r1, r2)     // Catch: java.lang.Throwable -> Ld8
            r0 = 3
            r9.ma(r0)     // Catch: java.lang.Throwable -> Ld8
            monitor-exit(r9)
            return
        L26:
            long r3 = r9.f322419f     // Catch: java.lang.Throwable -> Ld8
            r5 = -1
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r5 = 1
            r6 = 0
            if (r1 == 0) goto L49
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> Ld8
            long r7 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ld8
            long r7 = r7 - r3
            oh5.g r1 = r9.f322420g     // Catch: java.lang.Throwable -> Ld8
            oh5.n r1 = (oh5.n) r1     // Catch: java.lang.Throwable -> Ld8
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> Ld8
            ou.e0 r1 = (ou.e0) r1     // Catch: java.lang.Throwable -> Ld8
            long r3 = r1.f322379a     // Catch: java.lang.Throwable -> Ld8
            int r1 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r1 >= 0) goto L49
            r1 = r5
            goto L4a
        L49:
            r1 = r6
        L4a:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> Ld8
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ld8
            r9.f322419f = r3     // Catch: java.lang.Throwable -> Ld8
            if (r1 != 0) goto L90
            java.lang.String r0 = r9.Ra()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = "start recreation"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)     // Catch: java.lang.Throwable -> Ld8
            ou.c0 r0 = r9.f322418e     // Catch: java.lang.Throwable -> Ld8
            if (r0 == 0) goto L6c
            java.lang.ref.WeakReference r0 = r0.f322373z     // Catch: java.lang.Throwable -> Ld8
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> Ld8
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> Ld8
            goto L6d
        L6c:
            r0 = r2
        L6d:
            ou.c0 r1 = r9.f322418e     // Catch: java.lang.Throwable -> Ld8
            if (r1 == 0) goto L74
            r1.I()     // Catch: java.lang.Throwable -> Ld8
        L74:
            r9.f322418e = r2     // Catch: java.lang.Throwable -> Ld8
            r9.f322421h = r5     // Catch: java.lang.Throwable -> Ld8
            r1 = 9
            r9.fa(r1)     // Catch: java.lang.Throwable -> Ld8
            ou.c0 r1 = r9.f322418e     // Catch: java.lang.Throwable -> Ld8
            if (r1 == 0) goto L8b
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference     // Catch: java.lang.Throwable -> Ld8
            r2.<init>(r0)     // Catch: java.lang.Throwable -> Ld8
            r1.f322373z = r2     // Catch: java.lang.Throwable -> Ld8
            r1.S()     // Catch: java.lang.Throwable -> Ld8
        L8b:
            r9.Ma()     // Catch: java.lang.Throwable -> Ld8
            monitor-exit(r9)
            return
        L90:
            java.lang.String r1 = r9.Ca()     // Catch: java.lang.Throwable -> Ld8
            com.tencent.mm.sdk.platformtools.r4 r1 = com.tencent.mm.sdk.platformtools.r4.H(r1)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r3 = "crashCount"
            int r3 = r1.n(r3, r6)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r4 = r9.Ra()     // Catch: java.lang.Throwable -> Ld8
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Ld8
            r6.<init>(r0)     // Catch: java.lang.Throwable -> Ld8
            r6.append(r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Throwable -> Ld8
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r0 = "crashCount"
            int r3 = r3 + r5
            r1.x(r0, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r0 = "lastCrashVersion"
            int r3 = tq4.lf.f366626g     // Catch: java.lang.Throwable -> Ld8
            r1.x(r0, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r0 = "lastCrashTimeStamp"
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> Ld8
            r1.y(r0, r3)     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r0 = r9.Ra()     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = "reach currentRecreationCount, maybe appbrand1 incurable crash, no longer do recreation"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r1, r2)     // Catch: java.lang.Throwable -> Ld8
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Ld8
            java.lang.String r1 = "MagicBrandRecreationOutOfLimit"
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Ld8
            throw r0     // Catch: java.lang.Throwable -> Ld8
        Ld8:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ou.o0.Na():void");
    }

    public abstract boolean Pa();

    public final synchronized boolean fa(int i16) {
        if (!((Boolean) ((oh5.n) this.f322417d).getValue()).booleanValue()) {
            m2.e(Ra(), "create not open!", null);
            return false;
        }
        this.f322423m.removeCallbacksAndMessages(null);
        if (this.f322421h && !nu.k.f314672a.contains(Integer.valueOf(i16))) {
            m2.j(Ra(), "canDestroy set to false, scene: " + i16, null);
            this.f322421h = false;
        }
        if (this.f322421h) {
            Runnable task = this.f322422i;
            kotlin.jvm.internal.o.g(task, "task");
            q3 q3Var = this.f322423m;
            q3Var.removeCallbacksAndMessages(null);
            q3Var.postDelayed(task, 60000L);
        }
        if (this.f322418e != null) {
            m2.e(Ra(), "has created, skip biz create, scene: " + i16, null);
            return false;
        }
        m2.j(Ra(), "createBrandServiceBiz scene:" + i16, null);
        this.f322418e = ga(i16);
        return true;
    }

    public abstract c0 ga(int i16);

    public synchronized void ma(int i16) {
        if (this.f322418e == null) {
            m2.j(Ra(), "destroyBrandServiceBiz hasDestroy", null);
            return;
        }
        this.f322419f = -1L;
        m2.j(Ra(), "destroyBrandServiceBiz " + i16, null);
        c0 c0Var = this.f322418e;
        if (c0Var != null) {
            c0Var.I();
        }
        this.f322418e = null;
        this.f322421h = true;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(this.f322425o);
        alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        c0 c0Var = this.f322418e;
        if (c0Var != null) {
            c0Var.I();
        }
        this.f322418e = null;
        this.f322421h = true;
        AppExplicitBackgroundOwner.INSTANCE.removeLifecycleCallback(this.f322425o);
        dead();
    }

    public abstract String sa();

    public abstract String ya();
}
