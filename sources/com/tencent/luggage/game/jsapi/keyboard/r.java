package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class r extends com.tencent.mm.plugin.appbrand.jsapi.f {
    static final int CTRL_INDEX = 1;
    static final String NAME = "showKeyboard";

    /* renamed from: g, reason: collision with root package name */
    public final e f28781g = new e();

    /* renamed from: h, reason: collision with root package name */
    public final c f28782h = new c();

    /* renamed from: i, reason: collision with root package name */
    public final d f28783i = new d();

    /* renamed from: m, reason: collision with root package name */
    public final u f28784m = new u();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        t8 t8Var = (t8) lVar;
        String strOptString = jSONObject.optString("defaultValue");
        int iOptInt = jSONObject.optInt("maxLength", 140);
        if (iOptInt <= 0) {
            iOptInt = Integer.MAX_VALUE;
        }
        int i17 = iOptInt;
        boolean zOptBoolean = jSONObject.optBoolean("multiple", false);
        boolean zOptBoolean2 = jSONObject.optBoolean("confirmHold", false);
        ge1.c cVar = (ge1.c) ge1.e.a(jSONObject.optString("confirmType"), ge1.c.class);
        String strOptString2 = jSONObject.optString("keyboardType");
        b.f28733d.getClass();
        b bVar = (b) ge1.e.a(strOptString2, b.class);
        if (bVar == null) {
            bVar = b.f28734e;
        }
        boolean zOptBoolean3 = jSONObject.optBoolean("showStoreEmoticon", false);
        boolean zOptBoolean4 = jSONObject.optBoolean("showStoreEmoticonPlus", false);
        boolean zOptBoolean5 = jSONObject.optBoolean("showEmoticonFirst", false);
        String strOptString3 = jSONObject.optString("keyboardAppearance", "default");
        m2.j("MicroMsg.WAGameJsApiShowKeyboard", "defaultValue :%s,finalMaxLength(%d),multiple(%b),confirmHold(%b),showStoreEmoticon(%b),showEmoticonFirst(%b),keyboardAppearance(%s),showStoreEmoticonPlus(%b).", strOptString, Integer.valueOf(i17), Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean5), strOptString3, Boolean.valueOf(zOptBoolean4));
        t8Var.p(new i(this, t8Var, strOptString, i17, zOptBoolean, zOptBoolean2, cVar, bVar, zOptBoolean3, zOptBoolean4, zOptBoolean5, strOptString3.equalsIgnoreCase("dark"), i16));
    }
}
