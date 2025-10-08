package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class s2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final s2 f141328d = new s2();

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4VarH = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        String string = r4VarH.getString("mmkv_multitalk_status", "");
        if (kotlin.jvm.internal.o.b(string, "")) {
            return;
        }
        r4 r4VarH2 = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH2, "getMMKV(...)");
        r4VarH2.remove("mmkv_multitalk_status");
        r4 r4VarH3 = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH3, "getMMKV(...)");
        r4VarH3.remove("mmkv_multitalk_status_notAllowRecovery");
        r4 r4VarH4 = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH4, "getMMKV(...)");
        r4VarH4.remove("mmkv_multitalk_member_list");
        JSONObject jSONObject = new JSONObject(string);
        String strOptString = jSONObject.optString("wxGroupId");
        r4 r4VarH5 = r4.H(t2.f141333b);
        kotlin.jvm.internal.o.f(r4VarH5, "getMMKV(...)");
        r4VarH5.putString("mmkv_last_crash_roomId", jSONObject.optString("roomId"));
        boolean z16 = jSONObject.optInt("mmkv_multitalk_member_list") == 1;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_multitalk_show_exit_reason_tips, true)) {
            i8 i8Var = new i8();
            i8Var.setType(64);
            i8Var.h1(System.currentTimeMillis());
            i8Var.C1(6);
            i8Var.g1(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(z16 ? R.string.lrn : R.string.lro));
            ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
            if (nt0.s1.x(strOptString, false)) {
                i8Var.G1(strOptString);
                i8Var.g1(i8Var.j());
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var);
            }
        }
    }
}
