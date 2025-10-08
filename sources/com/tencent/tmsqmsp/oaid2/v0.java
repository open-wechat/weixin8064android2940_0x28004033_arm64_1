package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import com.eclipsesource.mmv8.Platform;

/* loaded from: classes8.dex */
public class v0 implements b {

    /* renamed from: a, reason: collision with root package name */
    u0 f202285a;

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202285a = new u0(context);
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        return null;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return "1".equals(a("persist.sys.identifierid.supported", "0"));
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
        return this.f202285a.a(0, "");
    }

    private static String a(String str, String str2) throws ClassNotFoundException {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, Platform.UNKNOWN);
        } catch (Exception unused) {
            return "";
        }
    }
}
