package com.tencent.mm.plugin.backup.roambackup;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes7.dex */
public final class i2 {

    /* renamed from: b */
    public static volatile boolean f87202b;

    /* renamed from: c */
    public static volatile boolean f87203c;

    /* renamed from: a */
    public static final i2 f87201a = new i2();

    /* renamed from: d */
    public static final AtomicBoolean f87204d = new AtomicBoolean(false);

    /* renamed from: e */
    public static final AtomicBoolean f87205e = new AtomicBoolean(false);

    /* renamed from: f */
    public static final RoamServiceInitializer$wifiEventReceiver$1 f87206f = new RoamServiceInitializer$wifiEventReceiver$1();

    /* renamed from: g */
    public static final b2 f87207g = new b2();

    public final synchronized void a() {
        if (f87202b) {
            return;
        }
        m2.j("MM.RoamBackup.RoamServiceInitializer", "start basic initialize", null);
        u.f87310a.a();
        rd5.u0 u0Var = rd5.t0.f344539d;
        a2 a2Var = a2.f87145d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(a2Var, 5555L, null);
        f87202b = true;
    }

    public final synchronized void b() {
        if (f87203c) {
            return;
        }
        m2.j("MM.RoamBackup.RoamServiceInitializer", "start roam backup initialize", null);
        ah1.c.f3319a.a();
        rd5.u0 u0Var = rd5.t0.f344539d;
        f2 f2Var = f2.f87188d;
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(f2Var, 8000L, false);
        kh1.t tVar = kh1.t.f289494d;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        context.registerReceiver(kh1.t.f289497g, intentFilter);
        rd5.u0 u0Var2 = rd5.t0.f344539d;
        Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.backup.roambackup.g2
            @Override // java.lang.Runnable
            public final void run() {
                this.f87192d.getClass();
                if (rg0.j1.a() && a3.q()) {
                    m2.j("MM.RoamBackup.RoamServiceInitializer", "initAutoBackupEventAsync", null);
                    if (i2.f87204d.compareAndSet(false, true)) {
                        q0.f87256a.g(true, d2.f87163d);
                    }
                }
            }
        };
        rd5.t0 t0Var2 = (rd5.t0) u0Var2;
        t0Var2.getClass();
        t0Var2.t(runnable, 9110L, null);
        f87203c = true;
    }
}
