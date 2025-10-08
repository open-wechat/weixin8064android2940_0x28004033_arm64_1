package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import pb0.d3;

/* loaded from: classes.dex */
public final class j0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1216;
    public static final String NAME = "quickSendRedPacket";

    /* renamed from: g, reason: collision with root package name */
    public final int f77744g = je.a.a(this);

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws ClassNotFoundException {
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = (com.tencent.mm.plugin.appbrand.service.c0) lVar;
        com.tencent.mm.sdk.platformtools.m2.j("JsApiQuickSendRedPacket", "invode jsapi quick send red packet", null);
        if (c0Var == null) {
            return;
        }
        if (c0Var.I0() == null) {
            c0Var.a(i16, o("fail:internal error"));
            return;
        }
        if (jSONObject == null) {
            c0Var.a(i16, o("fail:invalid data"));
            return;
        }
        if (c0Var.getF139119d() instanceof MMFragmentActivity) {
            com.tencent.mm.sdk.platformtools.m2.j("JsApiQuickSendRedPacket", "env.context is MMFragmentActivity", null);
            Context f139119d = c0Var.getF139119d();
            kotlin.jvm.internal.o.e(f139119d, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
            MMFragmentActivity mMFragmentActivity = (MMFragmentActivity) f139119d;
            String strOptString = jSONObject.optString("sessionId");
            String strOptString2 = jSONObject.optString("materialId");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27809, 1, strOptString2, strOptString2, "", strOptString, Long.valueOf(System.currentTimeMillis()), 12);
            d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
            String string = c0Var.getF139119d().getString(R.string.gk7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Intent intentMa = ((c90.r0) e1Var).ma(mMFragmentActivity, string);
            intentMa.putExtra("KQuickSendRedPacketSessionId", strOptString);
            intentMa.putExtra("KQuickSendRedPacketMaterialId", strOptString2);
            intentMa.putExtra("KQuickSendRedPacketFromMakeSkinMiniProgram", true);
            intentMa.putExtra("key_from", 5);
            ((d3) ((qb0.c0) bv4.n0.c(qb0.c0.class))).getClass();
            if (((qm4.f) bv4.n0.c(qm4.f.class)) != null) {
                d05.j0.a(intentMa, h13.e.class);
                d05.j0.a(intentMa, h13.b.class);
            }
            ue.h.a(c0Var.getF139119d()).f(new i0(this, new WeakReference(c0Var), c0Var, i16));
            mMFragmentActivity.startActivityForResult(intentMa, this.f77744g);
        }
    }
}
