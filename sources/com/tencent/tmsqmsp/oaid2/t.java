package com.tencent.tmsqmsp.oaid2;

import android.content.Context;

/* loaded from: classes8.dex */
public class t implements b {

    /* renamed from: a, reason: collision with root package name */
    private Context f202276a;

    /* renamed from: b, reason: collision with root package name */
    private IVendorCallback f202277b;

    /* renamed from: c, reason: collision with root package name */
    private String f202278c = null;

    /* renamed from: d, reason: collision with root package name */
    private boolean f202279d = false;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        return "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
        new Thread(new u1(this)).start();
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
        this.f202276a = context;
        this.f202277b = iVendorCallback;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        return this.f202278c;
    }
}
