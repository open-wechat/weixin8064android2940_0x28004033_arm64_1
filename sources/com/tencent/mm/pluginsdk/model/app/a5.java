package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

/* loaded from: classes9.dex */
public abstract class a5 {

    /* renamed from: a, reason: collision with root package name */
    public static final rj.l f178601a = new rj.l(10);

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f178602b = new HashMap();

    public static y4 a(String str, String str2, z4 z4Var) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKTokenUtils", "checkTokenResult token is null", null);
            return y4.TOKEN_EMPTY;
        }
        if (z4Var == null || !z4Var.f178951e) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKTokenUtils", "checkTokenResult tokenData null", null);
            return y4.TOKEN_DATA_NOT_MATCH;
        }
        String str3 = z4Var.f178948b;
        if (str3 == null) {
            str3 = "";
        }
        if (str3.equals(str2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenSDKTokenUtils", "checkTokenResult token check success", null);
            return y4.OK;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenSDKTokenUtils", "checkTokenResult token check fail %s/%s", str3, str2);
        return y4.PACKAGE_NAME_INVALID;
    }
}
