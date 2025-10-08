package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes15.dex */
public class r0 {

    /* renamed from: e */
    private static String f202261e = "SDI";

    /* renamed from: f */
    public static String f202262f = "SI";

    /* renamed from: a */
    public b f202263a;

    /* renamed from: b */
    private ServiceConnection f202264b;

    /* renamed from: c */
    private Context f202265c;

    /* renamed from: d */
    public q0 f202266d;

    public interface b {
        void a(r0 r0Var);
    }

    public r0(Context context, b bVar) {
        this.f202263a = null;
        this.f202265c = null;
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f202265c = context;
        this.f202263a = bVar;
        this.f202264b = new t1(this);
    }

    public String a() {
        Context context = this.f202265c;
        if (context == null) {
            t0.b(f202262f + " Context is null.");
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
        String packageName = context.getPackageName();
        t0.c(f202262f + "apackage\uff1a" + packageName);
        if (packageName == null || packageName.equals("")) {
            t0.b(f202262f + " input package is null!");
            return null;
        }
        try {
            q0 q0Var = this.f202266d;
            if (q0Var == null) {
                return null;
            }
            String strA = q0Var.a(packageName);
            t0.c(f202262f + " getAAID Package: " + packageName);
            return strA;
        } catch (Exception unused) {
            t0.b(f202262f + " geta error, RemoteException!");
            return null;
        }
    }

    public String b() {
        if (this.f202265c == null) {
            t0.b(f202262f + " Context is null.");
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
        try {
            q0 q0Var = this.f202266d;
            if (q0Var == null) {
                return null;
            }
            String strA = q0Var.a();
            t0.b(f202261e + " geto call");
            return strA;
        } catch (Exception unused) {
            t0.b(f202262f + " geto error, RemoteException!");
            return null;
        }
    }

    public void c() {
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (this.f202265c.bindService(intent, this.f202264b, 1)) {
            t0.b(f202262f + " bindService Successful!");
            return;
        }
        this.f202263a.a(this);
        t0.b(f202262f + " bindService Failed!");
    }

    public boolean d() {
        try {
            if (this.f202266d == null) {
                t0.b(f202262f + " Device not support opendeviceid");
                return false;
            }
            t0.b(f202262f + " Device support opendeviceid");
            return true;
        } catch (Exception unused) {
            t0.b(f202262f + " isSupport error, RemoteException!");
            return false;
        }
    }

    public void e() {
        try {
            this.f202265c.unbindService(this.f202264b);
            t0.b(f202262f + " unBind Service successful");
        } catch (IllegalArgumentException unused) {
            t0.b(f202262f + " unBind Service exception");
        }
        this.f202266d = null;
    }
}
