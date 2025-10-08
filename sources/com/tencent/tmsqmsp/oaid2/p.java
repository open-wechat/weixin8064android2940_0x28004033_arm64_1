package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.os.IBinder;

/* loaded from: classes15.dex */
public class p implements b, o {

    /* renamed from: a, reason: collision with root package name */
    private IVendorCallback f202240a;

    /* renamed from: d, reason: collision with root package name */
    private q f202243d;

    /* renamed from: b, reason: collision with root package name */
    private String f202241b = "";

    /* renamed from: c, reason: collision with root package name */
    private String f202242c = "";

    /* renamed from: e, reason: collision with root package name */
    private boolean f202244e = false;

    /* renamed from: f, reason: collision with root package name */
    private boolean f202245f = false;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202240a = iVendorCallback;
        q qVar = new q(context);
        this.f202243d = qVar;
        qVar.a(this);
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // com.tencent.tmsqmsp.oaid2.o
    public void b() {
        IVendorCallback iVendorCallback = this.f202240a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, null, null);
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        return this.f202242c;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return this.f202245f;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
        this.f202243d.a(this);
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
        q qVar;
        if (!this.f202244e || (qVar = this.f202243d) == null) {
            return;
        }
        qVar.a();
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        return this.f202241b;
    }

    @Override // com.tencent.tmsqmsp.oaid2.o
    public void a(n nVar) {
        try {
            String strC = nVar.c();
            this.f202241b = strC;
            if (strC == null) {
                this.f202241b = "";
            }
        } catch (Exception unused) {
        }
        try {
            String strI = nVar.i();
            this.f202242c = strI;
            if (strI == null) {
                this.f202242c = "";
            }
        } catch (Exception unused2) {
        }
        try {
            this.f202245f = nVar.b();
        } catch (Exception unused3) {
        }
        this.f202244e = true;
        IVendorCallback iVendorCallback = this.f202240a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(this.f202245f, this.f202242c, this.f202241b);
        }
    }
}
