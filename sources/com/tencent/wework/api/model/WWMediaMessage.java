package com.tencent.wework.api.model;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import pf5.a;

/* loaded from: classes7.dex */
public abstract class WWMediaMessage extends WWBaseMessage {

    /* renamed from: c */
    public String f204153c;

    /* renamed from: d */
    public String f204154d;

    /* renamed from: e */
    public byte[] f204155e;

    public static abstract class WWMediaObject extends WWMediaMessage {
    }

    @Override // com.tencent.wework.api.model.BaseMessage
    public boolean b() {
        byte[] bArr = this.f204155e;
        if (bArr != null && bArr.length > 327680) {
            return false;
        }
        String str = this.f204153c;
        if (str != null && str.length() > 512) {
            return false;
        }
        String str2 = this.f204154d;
        return str2 == null || str2.length() <= 1024;
    }

    @Override // com.tencent.wework.api.model.BaseMessage
    public void f(Bundle bundle) {
        bundle.putString("_wwapi_basereq_transaction", String.valueOf(SystemClock.uptimeMillis()));
        bundle.putString("_wwapi_basereq_openid", null);
        bundle.putString("_wwapi_basereq_agentid", null);
        bundle.putString("_schema", null);
        try {
            bundle.putString("_wwapi_basereq_appbundle", this.f204133a.getPackageName());
            Context context = this.f204133a;
            bundle.putString("_wwapi_basereq_appname", context.getString(context.getApplicationInfo().labelRes));
        } catch (Throwable unused) {
        }
        bundle.putInt("_wwobject_sdkVer", a.f326951a.intValue());
        bundle.putString("_wwobject_sdkVername", "3.0.1.2");
        bundle.putBoolean("needUpdateSession", false);
        bundle.putString("_wwobject_title", this.f204153c);
        bundle.putString("_wwobject_description", this.f204154d);
        bundle.putByteArray("_wwobject_thumbdata", this.f204155e);
    }
}
