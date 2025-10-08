package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;

/* loaded from: classes15.dex */
public class z {

    /* renamed from: e, reason: collision with root package name */
    private static String f202302e = "com.mdid.msa";

    /* renamed from: a, reason: collision with root package name */
    private a0 f202303a;

    /* renamed from: b, reason: collision with root package name */
    private ServiceConnection f202304b;

    /* renamed from: c, reason: collision with root package name */
    private Context f202305c;

    /* renamed from: d, reason: collision with root package name */
    private y f202306d;

    public z(Context context, a0 a0Var) {
        if (context == null) {
            throw new NullPointerException("Context can not be null.");
        }
        this.f202305c = context;
        this.f202303a = a0Var;
        this.f202304b = new z1(this, a0Var);
    }

    public String b() {
        try {
            y yVar = this.f202306d;
            return yVar == null ? "" : yVar.a();
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean c() {
        try {
            y yVar = this.f202306d;
            if (yVar == null) {
                return false;
            }
            return yVar.g();
        } catch (Exception unused) {
            return false;
        }
    }

    public void d() {
        y yVar = this.f202306d;
        if (yVar != null) {
            try {
                yVar.f();
                ServiceConnection serviceConnection = this.f202304b;
                if (serviceConnection != null) {
                    this.f202305c.unbindService(serviceConnection);
                }
            } catch (Exception unused) {
            }
            this.f202304b = null;
            this.f202306d = null;
        }
    }

    public void a(String str) {
        a0 a0Var;
        Intent intent = new Intent();
        intent.setClassName("com.mdid.msa", "com.mdid.msa.service.MsaIdService");
        intent.setAction("com.bun.msa.action.bindto.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        if (this.f202305c.bindService(intent, this.f202304b, 1) || (a0Var = this.f202303a) == null) {
            return;
        }
        a0Var.b();
    }

    public static boolean a(Context context) throws PackageManager.NameNotFoundException {
        try {
            context.getPackageManager().getPackageInfo(f202302e, 0);
            return true;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public static void a(Context context, String str) {
        Intent intent = new Intent();
        intent.setClassName(f202302e, "com.mdid.msa.service.MsaKlService");
        intent.setAction("com.bun.msa.action.start.service");
        intent.putExtra("com.bun.msa.param.pkgname", str);
        try {
            intent.putExtra("com.bun.msa.param.runinset", true);
            context.startService(intent);
        } catch (Exception unused) {
        }
    }

    public String a() {
        try {
            y yVar = this.f202306d;
            return yVar == null ? "" : yVar.d();
        } catch (Exception unused) {
            return "";
        }
    }
}
