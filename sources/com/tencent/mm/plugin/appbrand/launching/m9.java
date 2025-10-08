package com.tencent.mm.plugin.appbrand.launching;

import java.io.IOException;
import wq4.hy;

/* loaded from: classes4.dex */
public class m9 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f79911d = {ht4.l0.getCreateSQLs(l9.f79890p, "WxaJsApiPluginInfo")};

    public m9(ht4.i0 i0Var) {
        super(i0Var, l9.f79890p, "WxaJsApiPluginInfo", gl.lc.f250844g);
    }

    public hy G0(String str) {
        try {
            l9 l9Var = new l9();
            l9Var.field_appId = str;
            if (get(l9Var, new String[0])) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "found info with appId(%s)", str);
                hy hyVar = new hy();
                hyVar.parseFrom(l9Var.field_permissionProtoBlob);
                if (hyVar.f401144d.f181696a.length > 0) {
                    return hyVar;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "found info with appId(%s) but jsapi_control_bytes invalid", str);
            }
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LaunchWxaJsApiPluginInfoStorage", e16, "get with appId(%s)", str);
            return null;
        }
    }

    public final boolean O0(String str, byte[] bArr) {
        l9 l9Var = new l9();
        l9Var.field_appId = str;
        boolean z16 = get(l9Var, new String[0]);
        l9Var.field_permissionProtoBlob = bArr;
        return z16 ? update(l9Var, new String[0]) : insert(l9Var);
    }

    public boolean x0(String str, hy hyVar) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || hyVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "setWxaJsApiPluginInfoData,invalid input %s", str);
            return false;
        }
        try {
            if (!O0(str, hyVar.toByteArray())) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "setWxaJsApiPluginInfoData appId:%s ok", str);
            return true;
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LaunchWxaJsApiPluginInfoStorage", "setWxaJsApiPluginInfoData,invalid CheckJsApiInfo %s", str);
            return false;
        }
    }
}
