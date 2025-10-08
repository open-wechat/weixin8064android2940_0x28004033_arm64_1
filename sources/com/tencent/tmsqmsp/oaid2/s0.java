package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import com.tencent.tmsqmsp.oaid2.r0;

/* loaded from: classes15.dex */
public class s0 implements b, r0.b {

    /* renamed from: a, reason: collision with root package name */
    public IVendorCallback f202273a;

    /* renamed from: b, reason: collision with root package name */
    private r0 f202274b;

    @Override // com.tencent.tmsqmsp.oaid2.r0.b
    public void a(r0 r0Var) {
        IVendorCallback iVendorCallback = this.f202273a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(e(), d(), a());
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        String strA;
        return (e() && (strA = this.f202274b.a()) != null) ? strA : "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        r0 r0Var = this.f202274b;
        if (r0Var != null) {
            return r0Var.d();
        }
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
        r0 r0Var = this.f202274b;
        if (r0Var != null) {
            r0Var.e();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202273a = iVendorCallback;
        r0 r0Var = new r0(context, this);
        this.f202274b = r0Var;
        r0Var.c();
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        String strB;
        return (e() && (strB = this.f202274b.b()) != null) ? strB : "";
    }
}
