package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes15.dex */
public class x {

    /* renamed from: e, reason: collision with root package name */
    private static String f202295e = "LXOP";

    /* renamed from: a, reason: collision with root package name */
    private Context f202296a;

    /* renamed from: b, reason: collision with root package name */
    public v f202297b;

    /* renamed from: c, reason: collision with root package name */
    private ServiceConnection f202298c;

    /* renamed from: d, reason: collision with root package name */
    public b f202299d;

    public interface b {
        void a(x xVar);
    }

    public x(Context context, b bVar) {
        this.f202296a = null;
        this.f202299d = null;
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f202296a = context;
        this.f202299d = bVar;
        this.f202298c = new x1(this);
        Intent intent = new Intent();
        intent.setClassName("com.zui.deviceidservice", "com.zui.deviceidservice.DeviceidService");
        if (this.f202296a.bindService(intent, this.f202298c, 1)) {
            b("bindService Successful!");
            return;
        }
        b bVar2 = this.f202299d;
        if (bVar2 != null) {
            bVar2.a(this);
        }
        b("bindService Failed!!!");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(String str) {
        t0.c(f202295e + " " + str);
    }

    public String c() {
        Context context = this.f202296a;
        if (context == null) {
            b("Context is null.");
            throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
        }
        String packageName = context.getPackageName();
        b("liufeng, getAAID package\uff1a".concat(String.valueOf(packageName)));
        if (packageName == null || packageName.equals("")) {
            b("input package is null!");
            return null;
        }
        try {
            v vVar = this.f202297b;
            if (vVar != null) {
                return vVar.c(packageName);
            }
            return null;
        } catch (Exception unused) {
            a("getAAID error, RemoteException!");
            return null;
        }
    }

    public void d() {
        try {
            this.f202296a.unbindService(this.f202298c);
            b("unBind Service successful");
        } catch (IllegalArgumentException unused) {
            a("unBind Service exception");
        }
        this.f202297b = null;
    }

    private void a(String str) {
        t0.a(f202295e + " " + str);
    }

    public boolean b() {
        try {
            if (this.f202297b == null) {
                return false;
            }
            b("Device support opendeviceid");
            return this.f202297b.c();
        } catch (Exception unused) {
            a("isSupport error, RemoteException!");
            return false;
        }
    }

    public String a() {
        if (this.f202296a != null) {
            try {
                v vVar = this.f202297b;
                if (vVar != null) {
                    return vVar.b();
                }
                return null;
            } catch (Exception unused) {
                a("getOAID error, RemoteException!");
                return null;
            }
        }
        a("Context is null.");
        throw new IllegalArgumentException("Context is null, must be new OpenDeviceId first");
    }
}
