package com.tencent.mm.xwebutil;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public abstract class k0 {

    /* renamed from: a, reason: collision with root package name */
    public static String f201471a = "";

    /* renamed from: b, reason: collision with root package name */
    public static int f201472b;

    public static void a() {
        try {
            m2.j("XWeb.MM.XWebDebugProxyUtil", "current process name: " + com.tencent.mm.app.z.f51272c, null);
            r4 r4VarI = r4.I("weixin_h5_debug_info", 2, null);
            if (r4VarI != null) {
                f201471a = r4VarI.getString("weixin_h5_debug_host", "");
                int i16 = r4VarI.getInt("weixin_h5_debug_port", 0);
                f201472b = i16;
                m2.j("XWeb.MM.XWebDebugProxyUtil", "get mmkvName:%s, customIp:%s, customPort:%d", "weixin_h5_debug_info", f201471a, Integer.valueOf(i16));
            } else {
                m2.e("XWeb.MM.XWebDebugProxyUtil", "mmkv is null,mmkvName:%s", "weixin_h5_debug_info");
            }
        } catch (Exception e16) {
            m2.n("XWeb.MM.XWebDebugProxyUtil", e16, "get mmkv fail Exception", new Object[0]);
        }
    }
}
