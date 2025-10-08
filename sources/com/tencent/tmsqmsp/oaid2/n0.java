package com.tencent.tmsqmsp.oaid2;

import android.content.Context;

/* loaded from: classes15.dex */
public class n0 implements b {

    /* renamed from: a, reason: collision with root package name */
    private Context f202231a = null;

    /* renamed from: b, reason: collision with root package name */
    private IVendorCallback f202232b = null;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        return "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        return "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return m0.a();
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
        new Thread(new p1(this)).start();
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202231a = context;
        this.f202232b = iVendorCallback;
        m0.b(context);
    }
}
