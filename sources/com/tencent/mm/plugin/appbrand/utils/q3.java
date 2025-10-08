package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.vfs.w6;

/* loaded from: classes6.dex */
public final class q3 {

    /* renamed from: a, reason: collision with root package name */
    public static final q3 f85279a;

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f85280b;

    static {
        q3 q3Var = new q3();
        f85279a = q3Var;
        f85280b = oh5.h.a(p3.f85275d);
        jc1.l.f279092d = new n3();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i16 = jc1.l.f279089a;
        int iA = q3Var.a();
        jc1.l.f279089a = iA;
        if (iA != -1) {
            jc1.l.f279090b = true;
        }
        String strC = com.tencent.luggage.sdk.jsapi.component.service.g2.f28937a.c(com.tencent.luggage.sdk.jsapi.component.service.y1.f29065a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageTraceBooter", "udr path:" + strC, null);
        if (w6.k(strC)) {
            fb.h.f227659a = new o3(strC);
            int i17 = jc1.l.f279089a;
            if (i17 == 1) {
                if (com.tencent.mm.sdk.platformtools.a3.q()) {
                    jc1.l.f279089a = -1;
                } else {
                    jc1.l.f279089a = 1;
                    jc1.l.f279090b = true;
                }
                jc1.l.d("", false);
            } else if (i17 == 3) {
                jc1.l.d("", false);
            }
        } else {
            jc1.l.f279089a = -1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageTraceBooter", "init enableSystrace:false profileMode:" + q3Var.a() + " mode:" + jc1.l.f279089a, null);
    }

    public final int a() {
        return ((com.tencent.mm.sdk.platformtools.r4) ((oh5.n) f85280b).getValue()).getInt("MicroMsg.LuggageTraceBooter", -1);
    }
}
