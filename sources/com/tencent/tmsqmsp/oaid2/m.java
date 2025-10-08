package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public class m implements b {

    /* renamed from: a, reason: collision with root package name */
    private Context f202222a;

    /* renamed from: b, reason: collision with root package name */
    private IVendorCallback f202223b;

    /* renamed from: c, reason: collision with root package name */
    private String f202224c = "";

    /* renamed from: d, reason: collision with root package name */
    private boolean f202225d = false;

    /* renamed from: e, reason: collision with root package name */
    private n1 f202226e = new n1();

    /* renamed from: f, reason: collision with root package name */
    private volatile boolean f202227f = false;

    /* JADX INFO: Access modifiers changed from: private */
    public void c() throws PackageManager.NameNotFoundException {
        boolean z16;
        PackageManager packageManager = this.f202222a.getPackageManager();
        boolean z17 = true;
        try {
            packageManager.getPackageInfo("com.hihonor.id", 0);
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            z16 = !packageManager.queryIntentServices(intent, 0).isEmpty();
        } catch (Exception unused) {
            z16 = false;
        }
        if (z16) {
            if (!g() && !f()) {
                z17 = false;
            }
            if (z17) {
                t0.b("honor get oaid success");
            } else {
                t0.b("honor get oaid failed");
            }
        } else {
            t0.a("honor {com.hihonor.id.HnOaIdService} not exist");
        }
        b();
    }

    private boolean f() {
        boolean z16 = false;
        try {
            n1 n1Var = this.f202226e;
            Context context = this.f202222a;
            Intent intent = new Intent();
            intent.setAction("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            this.f202227f = context.bindService(intent, n1Var, 1);
            this.f202226e.f202233d.await(2L, TimeUnit.SECONDS);
            m1 m1Var = this.f202226e.f202234e;
            if ((TextUtils.isEmpty(m1Var.f202228a) || m1Var.f202229b) ? false : true) {
                this.f202224c = this.f202226e.f202234e.f202228a;
                this.f202225d = !r2.f202229b;
                z16 = true;
            }
        } catch (Exception unused) {
            if (this.f202227f) {
            }
        } catch (Throwable th6) {
            if (this.f202227f) {
                n1 n1Var2 = this.f202226e;
                Context context2 = this.f202222a;
                n1Var2.getClass();
                try {
                    context2.unbindService(n1Var2);
                } catch (Exception e16) {
                    t0.a("honor unbind service exceprion:" + e16.toString());
                }
            }
            throw th6;
        }
        if (this.f202227f) {
            n1 n1Var3 = this.f202226e;
            Context context3 = this.f202222a;
            n1Var3.getClass();
            try {
                context3.unbindService(n1Var3);
            } catch (Exception e17) {
                t0.a("honor unbind service exceprion:" + e17.toString());
            }
        }
        return z16;
    }

    private boolean g() {
        try {
            String string = Settings.Global.getString(this.f202222a.getContentResolver(), "oaid_limit_state");
            String string2 = Settings.Global.getString(this.f202222a.getContentResolver(), "oaid");
            if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                this.f202225d = !Boolean.parseBoolean(string);
                this.f202224c = string2;
                return true;
            }
        } catch (Throwable th6) {
            t0.a("honor get cache oaid error " + th6.toString());
        }
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        return null;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return this.f202225d;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
        new Thread(new o1(this), "query-oaid").start();
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        IVendorCallback iVendorCallback = this.f202223b;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(this.f202225d, "", this.f202224c);
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202222a = context;
        this.f202223b = iVendorCallback;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        return this.f202224c;
    }
}
