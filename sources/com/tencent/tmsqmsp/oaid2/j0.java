package com.tencent.tmsqmsp.oaid2;

import android.content.Context;

/* loaded from: classes8.dex */
public class j0 implements b {

    /* renamed from: a, reason: collision with root package name */
    private Context f202212a;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202212a = context;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        Context context = this.f202212a;
        return k0.a(context, e.a(context));
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return k0.a(this.f202212a);
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return true;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        return k0.b(this.f202212a);
    }
}
