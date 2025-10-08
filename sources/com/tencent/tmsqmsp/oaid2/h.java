package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import com.tencent.tmsqmsp.oaid2.f;

/* loaded from: classes15.dex */
public class h implements b, f.b {

    /* renamed from: a, reason: collision with root package name */
    private IVendorCallback f202205a;

    /* renamed from: b, reason: collision with root package name */
    private f f202206b;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202205a = iVendorCallback;
        f fVar = new f(context, this);
        this.f202206b = fVar;
        fVar.c();
    }

    @Override // com.tencent.tmsqmsp.oaid2.f.b
    public void b() {
        IVendorCallback iVendorCallback = this.f202205a;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(e(), d(), a());
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        String strA;
        return (e() && (strA = this.f202206b.a()) != null) ? strA : "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        f fVar = this.f202206b;
        if (fVar != null) {
            return fVar.d();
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
        f fVar = this.f202206b;
        if (fVar != null) {
            fVar.e();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        String strB;
        return (e() && (strB = this.f202206b.b()) != null) ? strB : "";
    }
}
