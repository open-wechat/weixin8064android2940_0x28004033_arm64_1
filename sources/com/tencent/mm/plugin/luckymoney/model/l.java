package com.tencent.mm.plugin.luckymoney.model;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.json.JSONObject;
import wq4.em3;
import wq4.fm3;
import wq4.ia5;

/* loaded from: classes10.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final m a() {
        m mVar = new m();
        mVar.f136782b = "";
        mVar.f136784d = "";
        em3 em3Var = new em3();
        em3Var.f398298f = "";
        em3Var.f398296d = "";
        em3Var.f398299g = m.f136780e.b(false);
        mVar.f136781a = em3Var;
        return mVar;
    }

    public final fm3 b(boolean z16) {
        fm3 fm3Var = new fm3();
        fm3Var.f399167d = "";
        fm3Var.f399168e = "";
        fm3Var.f399169f = "";
        fm3Var.f399170g = "";
        fm3Var.f399171h = "";
        fm3Var.f399172i = "";
        fm3Var.f399173m = "";
        fm3Var.f399174n = "";
        fm3Var.f399175o = "";
        fm3Var.f399176p = "";
        fm3Var.f399177q = "";
        fm3Var.f399178r = "";
        fm3Var.f399179s = "";
        fm3Var.f399180t = "";
        fm3Var.f399181u = 0;
        fm3Var.f399182v = "";
        fm3Var.f399183w = "";
        fm3Var.f399184x = "";
        fm3Var.f399185y = "";
        fm3Var.f399186z = "";
        fm3Var.A = "";
        fm3Var.B = "";
        fm3Var.C = "";
        fm3Var.D = 0;
        fm3Var.E = "";
        fm3Var.F = "";
        fm3Var.G = "";
        fm3Var.H = "";
        fm3Var.I = "";
        fm3Var.f399166J = "";
        fm3Var.L = z16;
        return fm3Var;
    }

    public final g0 c() {
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_STRING_SYNC, "");
        String str = objM instanceof String ? (String) objM : null;
        String str2 = str != null ? str : "";
        if (x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnvelopSourceMac", "[getProtoDataCache] dataStr is null", null);
            return null;
        }
        g0 g0Var = new g0();
        try {
            Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
            kotlin.jvm.internal.o.f(ISO_8859_1, "ISO_8859_1");
            byte[] bytes = str2.getBytes(ISO_8859_1);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            g0Var.parseFrom(bytes);
            l0 l0Var = g0Var.f136651d;
            if (l0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnvelopSourceMac", "[getProtoDataCache] success\uff0c is default source? %s , id\uff1a%s , expired_time\uff1a%s", Boolean.valueOf(x8.K0(l0Var.f136760f)), l0Var.f136760f, Integer.valueOf(l0Var.f136770s));
                return g0Var;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnvelopSourceMac", "[getProtoDataCache] fail: %s", e16.getLocalizedMessage());
        }
        return null;
    }

    public final boolean d() {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_lucky_money_prepare_use_new_logic_close, false)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnvelopSourceMac", "[useNewLogic] needCloseNewLogic", null);
            return false;
        }
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_USE_NEW_LOGIC_BOOLEAN_SYNC, Boolean.FALSE);
        Boolean bool = objM instanceof Boolean ? (Boolean) objM : null;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnvelopSourceMac", "[useNewLogic] %s", Boolean.valueOf(zBooleanValue));
        return zBooleanValue;
    }

    public final m e(JSONObject jSONObject) {
        if (jSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnvelopSourceMac", "json is null", null);
            return null;
        }
        m mVar = new m();
        String strOptString = jSONObject.optString("showSourceMac");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        mVar.f136782b = strOptString;
        String strOptString2 = jSONObject.optString("illegal_msg");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        mVar.f136784d = strOptString2;
        mVar.f136783c = jSONObject.optBoolean("is_illegal");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("showSource");
        if (jSONObjectOptJSONObject != null) {
            mVar.f136781a = t4.b(jSONObjectOptJSONObject);
        }
        String strOptString3 = jSONObject.optString("cover_info_buffer_for_place_order");
        if (!x8.K0(strOptString3)) {
            em3 em3Var = mVar.f136781a;
            ia5 ia5Var = new ia5();
            try {
                ia5Var.parseFrom(Base64.decode(strOptString3.getBytes(), 0));
            } catch (IOException unused) {
            }
            fm3 fm3Var = em3Var.f398299g;
            if (fm3Var != null) {
                fm3Var.f399181u = ia5Var.f401430d;
                fm3Var.f399182v = ia5Var.f401431e;
                fm3Var.f399186z = ia5Var.f401432f;
            }
            mVar.f136781a = em3Var;
        }
        return mVar;
    }

    public final void f(g0 g0Var) {
        if (g0Var == null) {
            return;
        }
        try {
            byte[] byteArray = g0Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            Charset ISO_8859_1 = StandardCharsets.ISO_8859_1;
            kotlin.jvm.internal.o.f(ISO_8859_1, "ISO_8859_1");
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOP_PREPARE_INFO_STRING_SYNC, new String(byteArray, ISO_8859_1));
            l0 l0Var = g0Var.f136651d;
            if (l0Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EnvelopSourceMac", "[setProtoDataCache] success\uff0c is default source? %s, id\uff1a%s , expired_time\uff1a%s", Boolean.valueOf(x8.K0(l0Var.f136760f)), l0Var.f136760f, Integer.valueOf(l0Var.f136770s));
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EnvelopSourceMac", "[setProtoDataCache] failed :%s", e16.getMessage());
        }
    }
}
