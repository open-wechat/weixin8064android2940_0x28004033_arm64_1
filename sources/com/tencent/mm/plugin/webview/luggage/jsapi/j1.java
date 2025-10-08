package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class j1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f172321d = new j1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String strK = vn.w0.k();
        boolean zK0 = x8.K0(strK);
        gj4.g gVar = env.f247399d;
        if (zK0) {
            gVar.c(msg.f247558c, "getOpenDeviceUUID:fail, deviceId is null!", null);
            return true;
        }
        try {
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
            byte[] bytes = strK.getBytes(UTF_8);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            com.tencent.mm.protobuf.g gVarB = com.tencent.mm.protobuf.g.b(bytes);
            gVarB.f(16);
            String str = "#Tencent#Wechat#" + vc5.e.b(gVarB.g());
            WxSmCryptoUtil wxSmCryptoUtil = WxSmCryptoUtil.getInstance();
            Charset UTF_82 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_82, "UTF_8");
            byte[] bytes2 = str.getBytes(UTF_82);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            byte[] bArrSm3 = wxSmCryptoUtil.sm3(bytes2);
            HashMap map = new HashMap();
            map.put("err_msg", "getOpenDeviceUUID:ok");
            String strL = x8.l(bArrSm3);
            kotlin.jvm.internal.o.f(strL, "encodeHexString(...)");
            map.put("sm3DeviceUUID", strL);
            gVar.c(msg.f247558c, "getOpenDeviceUUID:ok", map);
            return true;
        } catch (Exception unused) {
            gVar.c(msg.f247558c, "getOpenDeviceUUID:fail, JSON error!", null);
            return true;
        }
    }

    @Override // gj4.q2
    public int b() {
        return 511;
    }

    @Override // gj4.q2
    public String c() {
        return "getOpenDeviceUUID";
    }
}
