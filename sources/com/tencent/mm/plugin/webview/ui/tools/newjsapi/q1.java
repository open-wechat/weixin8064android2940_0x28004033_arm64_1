package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class q1 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f176334d = new q1();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws Throwable {
        kotlin.jvm.internal.h0 h0Var;
        long jCurrentTimeMillis;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get(gl.d4.COL_LOCALID);
        float fK = com.tencent.mm.sdk.platformtools.x8.K((String) msg.f247333a.get("compressionRatio"), 0.9f);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            env.f247399d.c(msg.f247558c, "getLocalImgData:fail_invaild_localid", null);
            return false;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("maxWidth"), 4096);
        int iO2 = com.tencent.mm.sdk.platformtools.x8.O((String) msg.f247333a.get("maxHeight"), 4096);
        try {
            h0Var = new kotlin.jvm.internal.h0();
            h0Var.f292782d = "";
            jCurrentTimeMillis = System.currentTimeMillis();
            Object obj = msg.f247333a.get("liteAppId");
            String str2 = obj instanceof String ? (String) obj : null;
            if (str2 != null) {
                Object obj2 = msg.f247333a.get("liteAppUuid");
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                String strQb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str2, ((Long) obj2).longValue(), str);
                kotlin.jvm.internal.o.f(strQb, "getFilePathByBothLocalId(...)");
                h0Var.f292782d = strQb;
            } else {
                com.tencent.mm.plugin.webview.stub.v0 v0Var = env.f247398c;
                h0Var.f292782d = String.valueOf(v0Var != null ? v0Var.e2(str, 2) : null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetLocalImgData", "getLocalImgData localId " + str + ", path=" + ((String) h0Var.f292782d) + ", maxWidth=" + iO + ", maxHeight=" + iO2, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetLocalImgData", "getLocalImgData fail %s", e16.getMessage());
        }
        if (iO > 0 && iO2 > 0) {
            if (((CharSequence) h0Var.f292782d).length() > 0) {
                kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
                Bitmap bitmapJ = com.tencent.mm.sdk.platformtools.x.J((String) h0Var.f292782d, iO, iO2);
                h0Var2.f292782d = bitmapJ;
                if (bitmapJ != null && !bitmapJ.isRecycled()) {
                    ((rd5.t0) rd5.t0.f344539d).h(new p1(h0Var, h0Var2, fK, env, msg, jCurrentTimeMillis), "GetLocalImgDataThread");
                    return true;
                }
            }
            env.f247399d.c(msg.f247558c, "getLocalImgData:fail", null);
            return false;
        }
        env.f247399d.c(msg.f247558c, "getLocalImgData:fail, invalid params", null);
        return false;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.mc.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "getLocalImgData";
    }
}
