package qg;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes11.dex */
public final class r extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public CancellationSignal f336672a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f336673b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f336674c;

    /* renamed from: d, reason: collision with root package name */
    public final f0 f336675d;

    /* renamed from: e, reason: collision with root package name */
    public final long f336676e;

    /* renamed from: f, reason: collision with root package name */
    public final Set f336677f = new HashSet();

    public r(Context context, Handler handler, f0 f0Var, long j16) {
        this.f336674c = context;
        this.f336673b = handler;
        this.f336675d = f0Var;
        this.f336676e = j16;
    }

    public synchronized void a(Context context) {
        int intExtra;
        boolean zIsInteractive = ((PowerManager) context.getSystemService("power")).isInteractive();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = (Build.VERSION.SDK_INT < 33 || context.getApplicationInfo().targetSdkVersion < 34) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        boolean z16 = false;
        if (intentRegisterReceiver != null && ((intExtra = intentRegisterReceiver.getIntExtra("status", -1)) == 2 || intExtra == 5)) {
            z16 = true;
        }
        b(zIsInteractive, z16);
    }

    public final synchronized void b(boolean z16, boolean z17) {
        vi.j.c("Matrix.WarmUpScheduler", "Idle status changed: interactive = %s, charging = %s", Boolean.valueOf(z16), Boolean.valueOf(z17));
        boolean z18 = !z16 && (this.f336675d == f0.WhileScreenOff || !z17);
        if (z18 && this.f336672a == null) {
            this.f336672a = new CancellationSignal();
            Iterator it = ((HashSet) this.f336677f).iterator();
            while (it.hasNext()) {
                int iOrdinal = ((s) it.next()).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        if (a0.g(this.f336674c)) {
                            Handler handler = this.f336673b;
                            handler.sendMessageDelayed(Message.obtain(handler, 3, this.f336672a), 3000L);
                        } else {
                            it.remove();
                        }
                        vi.j.c("Matrix.WarmUpScheduler", "System idle, trigger clean up in %s seconds.", 3L);
                    } else if (iOrdinal == 2) {
                        Handler handler2 = this.f336673b;
                        handler2.sendMessageDelayed(Message.obtain(handler2, 2, this.f336672a), this.f336676e);
                        vi.j.c("Matrix.WarmUpScheduler", "System idle, trigger consume requested qut in %s seconds.", Long.valueOf(this.f336676e / 1000));
                    } else if (iOrdinal == 3) {
                        if (a0.i(this.f336674c)) {
                            Handler handler3 = this.f336673b;
                            handler3.sendMessageDelayed(Message.obtain(handler3, 4, this.f336672a), 3000L);
                        } else {
                            it.remove();
                        }
                        vi.j.c("Matrix.WarmUpScheduler", "System idle, trigger disk usage in %s seconds.", 3L);
                    }
                } else if (a0.l(this.f336674c).exists()) {
                    it.remove();
                } else {
                    Handler handler4 = this.f336673b;
                    handler4.sendMessageDelayed(Message.obtain(handler4, 1, this.f336672a), this.f336676e);
                    vi.j.c("Matrix.WarmUpScheduler", "System idle, trigger warm up in %s seconds.", Long.valueOf(this.f336676e / 1000));
                }
            }
        } else if (!z18 && this.f336672a != null) {
            this.f336673b.removeMessages(1);
            this.f336673b.removeMessages(2);
            this.f336673b.removeMessages(3);
            this.f336673b.removeMessages(4);
            this.f336672a.cancel();
            this.f336672a = null;
            vi.j.c("Matrix.WarmUpScheduler", "Exit idle state, task cancelled.", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onReceive(android.content.Context r5, android.content.Intent r6) {
        /*
            r4 = this;
            java.lang.String r5 = r6.getAction()
            if (r5 != 0) goto L7
            return
        L7:
            monitor-enter(r4)
            int r6 = r5.hashCode()     // Catch: java.lang.Throwable -> L4c
            r0 = 2
            r1 = 1
            r2 = 0
            switch(r6) {
                case -2128145023: goto L31;
                case -1886648615: goto L27;
                case -1454123155: goto L1d;
                case 1019184907: goto L13;
                default: goto L12;
            }     // Catch: java.lang.Throwable -> L4c
        L12:
            goto L3b
        L13:
            java.lang.String r6 = "android.intent.action.ACTION_POWER_CONNECTED"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L3b
            r5 = r0
            goto L3c
        L1d:
            java.lang.String r6 = "android.intent.action.SCREEN_ON"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L3b
            r5 = r2
            goto L3c
        L27:
            java.lang.String r6 = "android.intent.action.ACTION_POWER_DISCONNECTED"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L3b
            r5 = 3
            goto L3c
        L31:
            java.lang.String r6 = "android.intent.action.SCREEN_OFF"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L4c
            if (r5 == 0) goto L3b
            r5 = r1
            goto L3c
        L3b:
            r5 = -1
        L3c:
            if (r5 == 0) goto L47
            if (r5 == r1) goto L42
            if (r5 == r0) goto L44
        L42:
            r1 = r2
            goto L47
        L44:
            r3 = r2
            r2 = r1
            r1 = r3
        L47:
            r4.b(r1, r2)     // Catch: java.lang.Throwable -> L4c
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4c
            return
        L4c:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L4c
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: qg.r.onReceive(android.content.Context, android.content.Intent):void");
    }
}
