package wg;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.tencent.matrix.batterycanary.BatteryEventDelegate$startListening$receiver$1;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import dh.e1;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.atomic.AtomicBoolean;
import xg.f0;

/* loaded from: classes11.dex */
public final class t {

    /* renamed from: k */
    public static volatile t f391875k;

    /* renamed from: l */
    public static long f391876l;

    /* renamed from: m */
    public static final e f391877m = new e(null);

    /* renamed from: a */
    public final Context f391878a;

    /* renamed from: b */
    public final oh5.g f391879b;

    /* renamed from: c */
    public final oh5.g f391880c;

    /* renamed from: d */
    public final oh5.g f391881d;

    /* renamed from: e */
    public boolean f391882e;

    /* renamed from: f */
    public long f391883f;

    /* renamed from: g */
    public long f391884g;

    /* renamed from: h */
    public d f391885h;

    /* renamed from: i */
    public volatile AtomicBoolean f391886i;

    /* renamed from: j */
    public f0 f391887j;

    public t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f391878a = context;
        this.f391879b = oh5.h.a(j.f391857d);
        this.f391880c = oh5.h.a(k.f391858d);
        this.f391881d = oh5.h.a(new i(this));
        this.f391882e = true;
        this.f391883f = dh.m.j(context);
        this.f391884g = dh.m.l(context);
    }

    public static final void a(t tVar, boolean z16) {
        tVar.getClass();
        if (kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            tVar.e(z16);
        } else {
            tVar.m().post(new n(tVar, z16));
        }
    }

    public static final t k() {
        return f391877m.a();
    }

    public static final boolean o() {
        return f391877m.b();
    }

    public final void b(h listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (l()) {
            if (!l().contains(listener)) {
                l().add(listener);
            }
        }
    }

    public final c c() {
        c cVar = new c(this.f391878a);
        f0 f0Var = this.f391887j;
        if (f0Var != null) {
            cVar.f391847a = f0Var;
        }
        return cVar;
    }

    public final void d(long j16) {
        vi.j.c("Matrix.battery.LifeCycle", "onAppLowEnergy >> " + (j16 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + "min", new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                if (((h) it.next()).e(cVarC, j16)) {
                    it.remove();
                }
            }
        }
    }

    public final void e(boolean z16) {
        vi.j.c("Matrix.battery.LifeCycle", "dispatchBatteryChargingChanged", new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if ((hVar instanceof g) && ((g) hVar).d(cVarC, z16)) {
                    it.remove();
                }
            }
        }
    }

    public final void f() {
        vi.j.c("Matrix.battery.LifeCycle", "dispatchBatteryFullCharged", new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if ((hVar instanceof g) && ((g) hVar).f(cVarC)) {
                    it.remove();
                }
            }
        }
    }

    public final void g(int i16) {
        vi.j.c("Matrix.battery.LifeCycle", "onBatteryPowerChanged >> " + i16 + '%', new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if ((hVar instanceof g) && ((g) hVar).b(cVarC, i16)) {
                    it.remove();
                }
            }
        }
    }

    public final void h(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        String action = intent.getAction();
        if (!kotlin.jvm.internal.o.b("android.intent.action.BATTERY_OKAY", action) && !kotlin.jvm.internal.o.b("android.intent.action.BATTERY_LOW", action)) {
            throw new IllegalStateException("Illegal battery state: " + action);
        }
        vi.j.c("Matrix.battery.LifeCycle", "onBatteryStateChanged >> " + action, new Object[0]);
        synchronized (l()) {
            c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar instanceof g) {
                    kotlin.jvm.internal.o.b("android.intent.action.BATTERY_LOW", action);
                    ((f) ((g) hVar)).getClass();
                    if (!r2.f391855a) {
                        it.remove();
                    }
                }
            }
        }
    }

    public final void i(int i16) {
        vi.j.c("Matrix.battery.LifeCycle", "onBatteryTemperatureChanged >> " + (i16 / 10.0f) + "\u00b0C", new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if ((hVar instanceof g) && ((g) hVar).g(cVarC, i16)) {
                    it.remove();
                }
            }
        }
    }

    public final void j(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        vi.j.c("Matrix.battery.LifeCycle", "onSateChanged >> " + intent.getAction(), new Object[0]);
        synchronized (l()) {
            c cVarC = c();
            Iterator it = l().iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar instanceof g) {
                    if (((g) hVar).c(cVarC, String.valueOf(intent.getAction()))) {
                        it.remove();
                    }
                } else if (hVar.a(String.valueOf(intent.getAction()))) {
                    it.remove();
                }
            }
        }
    }

    public final List l() {
        return (List) ((oh5.n) this.f391879b).getValue();
    }

    public final Handler m() {
        return (Handler) ((oh5.n) this.f391880c).getValue();
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:92:0x0057. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(java.lang.String r9, boolean r10) {
        /*
            r8 = this;
            java.lang.String r0 = "}, charging="
            java.lang.String r1 = "#handleChargingEvents: in-consistent, action="
            java.util.concurrent.atomic.AtomicBoolean r2 = r8.f391886i
            r3 = 1
            if (r2 != 0) goto L23
            monitor-enter(r8)
            java.util.concurrent.atomic.AtomicBoolean r2 = r8.f391886i     // Catch: java.lang.Throwable -> L20
            if (r2 != 0) goto L1e
            android.content.Context r9 = r8.f391878a     // Catch: java.lang.Throwable -> L20
            boolean r9 = dh.m.w(r9)     // Catch: java.lang.Throwable -> L20
            java.util.concurrent.atomic.AtomicBoolean r10 = new java.util.concurrent.atomic.AtomicBoolean     // Catch: java.lang.Throwable -> L20
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L20
            r8.f391886i = r10     // Catch: java.lang.Throwable -> L20
            monitor-exit(r8)
            return r3
        L1e:
            monitor-exit(r8)
            goto L23
        L20:
            r9 = move-exception
            monitor-exit(r8)
            throw r9
        L23:
            java.util.concurrent.atomic.AtomicBoolean r2 = r8.f391886i
            kotlin.jvm.internal.o.d(r2)
            monitor-enter(r2)
            android.content.Context r4 = r8.f391878a     // Catch: java.lang.Throwable -> Lce
            boolean r4 = dh.m.w(r4)     // Catch: java.lang.Throwable -> Lce
            java.util.concurrent.atomic.AtomicBoolean r5 = r8.f391886i     // Catch: java.lang.Throwable -> Lce
            kotlin.jvm.internal.o.d(r5)     // Catch: java.lang.Throwable -> Lce
            boolean r5 = r5.get()     // Catch: java.lang.Throwable -> Lce
            r6 = 0
            if (r5 == r4) goto L3d
            r5 = r3
            goto L3e
        L3d:
            r5 = r6
        L3e:
            if (r5 == 0) goto L51
            java.util.concurrent.atomic.AtomicBoolean r9 = r8.f391886i     // Catch: java.lang.Throwable -> Lce
            kotlin.jvm.internal.o.d(r9)     // Catch: java.lang.Throwable -> Lce
            r9.set(r4)     // Catch: java.lang.Throwable -> Lce
            wg.d r9 = r8.f391885h     // Catch: java.lang.Throwable -> Lce
            if (r9 == 0) goto L4f
            r9.a()     // Catch: java.lang.Throwable -> Lce
        L4f:
            monitor-exit(r2)
            return r3
        L51:
            if (r10 == 0) goto Lcc
            int r10 = r9.hashCode()     // Catch: java.lang.Throwable -> Lce
            switch(r10) {
                case -1886648615: goto L78;
                case -54942926: goto L6f;
                case 948344062: goto L64;
                case 1019184907: goto L5b;
                default: goto L5a;
            }     // Catch: java.lang.Throwable -> Lce
        L5a:
            goto L83
        L5b:
            java.lang.String r10 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r10 = r9.equals(r10)     // Catch: java.lang.Throwable -> Lce
            if (r10 == 0) goto L83
            goto L6c
        L64:
            java.lang.String r10 = "android.os.action.CHARGING"
            boolean r10 = r9.equals(r10)     // Catch: java.lang.Throwable -> Lce
            if (r10 == 0) goto L83
        L6c:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> Lce
            goto L84
        L6f:
            java.lang.String r10 = "android.os.action.DISCHARGING"
            boolean r10 = r9.equals(r10)     // Catch: java.lang.Throwable -> Lce
            if (r10 == 0) goto L83
            goto L80
        L78:
            java.lang.String r10 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r10 = r9.equals(r10)     // Catch: java.lang.Throwable -> Lce
            if (r10 == 0) goto L83
        L80:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> Lce
            goto L84
        L83:
            r10 = 0
        L84:
            if (r10 == 0) goto L8f
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> Lce
            boolean r10 = kotlin.jvm.internal.o.b(r10, r7)     // Catch: java.lang.Throwable -> Lce
            goto L90
        L8f:
            r10 = r3
        L90:
            if (r10 != 0) goto Lcc
            java.lang.String r10 = "Matrix.battery.LifeCycle"
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lce
            r7.<init>(r1)     // Catch: java.lang.Throwable -> Lce
            r7.append(r9)     // Catch: java.lang.Throwable -> Lce
            r7.append(r0)     // Catch: java.lang.Throwable -> Lce
            r7.append(r4)     // Catch: java.lang.Throwable -> Lce
            java.lang.String r0 = ", hasChanged="
            r7.append(r0)     // Catch: java.lang.Throwable -> Lce
            r7.append(r5)     // Catch: java.lang.Throwable -> Lce
            java.lang.String r0 = r7.toString()     // Catch: java.lang.Throwable -> Lce
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Lce
            vi.j.f(r10, r0, r1)     // Catch: java.lang.Throwable -> Lce
            android.content.Context r10 = r8.f391878a     // Catch: java.lang.Throwable -> Lce
            java.lang.String r0 = "onEvent"
            dh.m.b(r10, r0)     // Catch: java.lang.Throwable -> Lce
            wg.d r10 = r8.f391885h     // Catch: java.lang.Throwable -> Lce
            if (r10 != 0) goto Lcc
            wg.d r10 = new wg.d     // Catch: java.lang.Throwable -> Lce
            if (r4 != 0) goto Lc3
            goto Lc4
        Lc3:
            r3 = r6
        Lc4:
            r10.<init>(r8, r9, r3)     // Catch: java.lang.Throwable -> Lce
            r8.f391885h = r10     // Catch: java.lang.Throwable -> Lce
            r10.c()     // Catch: java.lang.Throwable -> Lce
        Lcc:
            monitor-exit(r2)
            return r6
        Lce:
            r9 = move-exception
            monitor-exit(r2)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: wg.t.n(java.lang.String, boolean):boolean");
    }

    public final void p(h listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        synchronized (l()) {
            ListIterator listIterator = l().listIterator();
            while (listIterator.hasNext()) {
                if (((h) listIterator.next()) == listener) {
                    listIterator.remove();
                }
            }
        }
    }

    public final void q() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        int i16 = Build.VERSION.SDK_INT;
        intentFilter.addAction("android.os.action.CHARGING");
        intentFilter.addAction("android.os.action.DISCHARGING");
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
        f0 f0Var = this.f391887j;
        kotlin.jvm.internal.o.d(f0Var);
        Context contextD = f0Var.d();
        kotlin.jvm.internal.o.f(contextD, "mCore!!.context");
        intentFilter.addAction(e1.a(contextD));
        intentFilter.addAction("android.os.action.DEVICE_IDLE_MODE_CHANGED");
        BatteryEventDelegate$startListening$receiver$1 batteryEventDelegate$startListening$receiver$1 = new BatteryEventDelegate$startListening$receiver$1(this);
        Context context = this.f391878a;
        if (i16 < 33 || context.getApplicationInfo().targetSdkVersion < 34) {
            context.registerReceiver(batteryEventDelegate$startListening$receiver$1, intentFilter);
        } else {
            context.registerReceiver(batteryEventDelegate$startListening$receiver$1, intentFilter, 4);
        }
    }
}
