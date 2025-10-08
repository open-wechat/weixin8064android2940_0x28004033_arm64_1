package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import com.tencent.tmsqmsp.oaid2.x;

/* loaded from: classes15.dex */
public class w implements b, x.b {

    /* renamed from: a, reason: collision with root package name */
    private x f202287a;

    /* renamed from: b, reason: collision with root package name */
    private IVendorCallback f202288b;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202288b = iVendorCallback;
        this.f202287a = new x(context, this);
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        String strC;
        return (e() && (strC = this.f202287a.c()) != null) ? strC : "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        x xVar = this.f202287a;
        if (xVar != null) {
            return xVar.b();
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
        x xVar = this.f202287a;
        if (xVar != null) {
            xVar.d();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        String strA;
        return (e() && (strA = this.f202287a.a()) != null) ? strA : "";
    }

    @Override // com.tencent.tmsqmsp.oaid2.x.b
    public void a(x xVar) {
        try {
            IVendorCallback iVendorCallback = this.f202288b;
            if (iVendorCallback != null) {
                iVendorCallback.onResult(e(), d(), a());
            }
        } catch (Throwable unused) {
            IVendorCallback iVendorCallback2 = this.f202288b;
            if (iVendorCallback2 != null) {
                iVendorCallback2.onResult(false, "", "");
            }
        }
    }
}
