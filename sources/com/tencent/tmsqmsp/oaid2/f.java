package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.text.TextUtils;

/* loaded from: classes15.dex */
public class f {

    /* renamed from: a, reason: collision with root package name */
    private final Context f202193a;

    /* renamed from: b, reason: collision with root package name */
    private final b f202194b;

    /* renamed from: c, reason: collision with root package name */
    private ServiceConnection f202195c;

    /* renamed from: d, reason: collision with root package name */
    private g f202196d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f202197e = false;

    public interface b {
        void b();
    }

    public f(Context context, b bVar) {
        if (context == null) {
            throw new NullPointerException("context can not be null");
        }
        this.f202193a = context;
        this.f202194b = bVar;
        this.f202195c = new k1(this, bVar);
    }

    public String b() {
        Context context = this.f202193a;
        if (context == null) {
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        try {
            g gVar = this.f202196d;
            if (gVar != null) {
                return gVar.b(packageName);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public void c() {
        b bVar;
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("com.coolpad.deviceidsupport", "com.coolpad.deviceidsupport.DeviceIdService"));
        this.f202197e = this.f202193a.bindService(intent, this.f202195c, 1);
        if (this.f202197e || (bVar = this.f202194b) == null) {
            return;
        }
        bVar.b();
    }

    public boolean d() {
        return this.f202196d != null;
    }

    public void e() {
        if (this.f202193a == null || !this.f202197e) {
            return;
        }
        try {
            this.f202193a.unbindService(this.f202195c);
        } catch (Exception unused) {
        } finally {
            this.f202197e = false;
            this.f202196d = null;
        }
    }

    public String a() {
        Context context = this.f202193a;
        if (context == null) {
            throw new IllegalArgumentException("Context is null, must be new SxCore first");
        }
        String packageName = context.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            return null;
        }
        try {
            g gVar = this.f202196d;
            if (gVar != null) {
                return gVar.a(packageName);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
