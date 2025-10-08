package com.tencent.mm.minigame;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v f65088d = new v();

    public v() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strJ = qy1.d.g().j("clicfg_appbrand_wva_enable_android", null, false, true);
        m2.j("WVA.WVAABTest", "WVAABTest getConfig: " + strJ, null);
        if (strJ != null) {
            try {
                lf0.g gVar = new lf0.g(strJ);
                String strOptString = gVar.optString("appid_pattern");
                long jOptLong = gVar.optLong("wvapkg_max_total_size_mb");
                kotlin.jvm.internal.o.d(strOptString);
                return new x(strOptString, jOptLong, false);
            } catch (Exception e16) {
                m2.n("WVA.WVAABTest", e16, "parse config failed", new Object[0]);
            }
        }
        return new x("", 0L, true);
    }
}
