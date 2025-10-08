package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public class x extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f76221d = {ht4.l0.getCreateSQLs(w.f76220t, "LaunchBusinessWxaAppInfo")};

    public x(ht4.i0 i0Var) {
        super(i0Var, w.f76220t, "LaunchBusinessWxaAppInfo", null);
    }

    public boolean G0(String str, byte[] bArr, long j16, long j17) {
        if (x8.K0(str)) {
            return false;
        }
        w wVar = new w();
        wVar.field_businessAppInfoKey = str;
        wVar.field_duration = j16;
        wVar.field_respBuff = bArr;
        wVar.field_lastUpdateTime = j17;
        return x0(str) == null ? super.insert(wVar) : super.update(wVar, "businessAppInfoKey");
    }

    public boolean e(String str) {
        if (x8.K0(str)) {
            return false;
        }
        w wVar = new w();
        wVar.field_businessAppInfoKey = str;
        return super.delete(wVar, "businessAppInfoKey");
    }

    public w x0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        w wVar = new w();
        wVar.field_businessAppInfoKey = str;
        if (super.get(wVar, "businessAppInfoKey")) {
            return wVar;
        }
        return null;
    }
}
