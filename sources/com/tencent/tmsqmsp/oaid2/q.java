package com.tencent.tmsqmsp.oaid2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

/* loaded from: classes15.dex */
public class q {

    /* renamed from: b, reason: collision with root package name */
    public Context f202254b;

    /* renamed from: c, reason: collision with root package name */
    public n f202255c;

    /* renamed from: d, reason: collision with root package name */
    public o f202256d;

    /* renamed from: a, reason: collision with root package name */
    public boolean f202253a = false;

    /* renamed from: e, reason: collision with root package name */
    public ServiceConnection f202257e = new r1(this);

    public q(Context context) {
        this.f202254b = context;
    }

    public void a() {
        try {
            if (!this.f202253a || this.f202257e == null || this.f202254b == null) {
                return;
            }
            t0.c("HSDID start to unbind did service");
            this.f202253a = false;
            this.f202254b.unbindService(this.f202257e);
        } catch (Exception e16) {
            t0.a("HSDID error:" + e16.getMessage());
        }
    }

    public void a(o oVar) {
        try {
            this.f202256d = oVar;
            Intent intent = new Intent("com.asus.msa.action.ACCESS_DID");
            ComponentName componentName = new ComponentName("com.asus.msa.SupplementaryDID", "com.asus.msa.SupplementaryDID.SupplementaryDIDService");
            Intent intent2 = new Intent(intent);
            intent2.setComponent(componentName);
            t0.c("HSDID start to bind did service");
            boolean zBindService = this.f202254b.bindService(intent2, this.f202257e, 1);
            this.f202253a = zBindService;
            if (zBindService) {
                return;
            }
            this.f202256d.b();
        } catch (Exception unused) {
            a(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z16) {
        if (z16) {
            try {
                this.f202256d.a(this.f202255c);
                return;
            } catch (Exception e16) {
                t0.a("HSDID notify did bind status error :" + e16.getMessage());
                return;
            }
        }
        this.f202256d.b();
    }
}
