package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes15.dex */
public class c0 implements a0, b {

    /* renamed from: a, reason: collision with root package name */
    private z f202169a;

    /* renamed from: b, reason: collision with root package name */
    private Context f202170b;

    /* renamed from: c, reason: collision with root package name */
    private IVendorCallback f202171c;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        if (z.a(context)) {
            String strA = e.a(context);
            if (!TextUtils.isEmpty(strA)) {
                z.a(context, strA);
            }
            this.f202169a = new z(context, this);
        }
        this.f202171c = iVendorCallback;
        this.f202170b = context;
    }

    @Override // com.tencent.tmsqmsp.oaid2.a0
    public void b() {
        IVendorCallback iVendorCallback = this.f202171c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(false, "", "");
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        String strA;
        return (!e() || (strA = this.f202169a.a()) == null) ? "" : strA;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        z zVar = this.f202169a;
        if (zVar != null) {
            return zVar.c();
        }
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
        z zVar = this.f202169a;
        if (zVar != null) {
            zVar.a(e.a(this.f202170b));
        } else {
            b();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return false;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
        z zVar = this.f202169a;
        if (zVar != null) {
            zVar.d();
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        String strB;
        return (!e() || (strB = this.f202169a.b()) == null) ? "" : strB;
    }

    @Override // com.tencent.tmsqmsp.oaid2.a0
    public void a(boolean z16) {
        IVendorCallback iVendorCallback = this.f202171c;
        if (iVendorCallback != null) {
            iVendorCallback.onResult(e(), d(), a());
        }
    }
}
