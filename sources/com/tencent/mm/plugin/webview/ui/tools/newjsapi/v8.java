package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class v8 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v8 f176455d = new v8();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        gj4.j jVar;
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        String str2;
        String str3 = "";
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = msg.f247333a.get("businessType");
            try {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
                str = (String) obj;
            } catch (Throwable th6) {
                vi.j.d("Matrix.Safe", th6, "", new Object[0]);
                str = null;
            }
            String str4 = str == null ? "" : str;
            Object obj2 = msg.f247333a.get("finderJumpId");
            try {
                kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                numValueOf = Integer.valueOf(((Integer) obj2).intValue());
            } catch (Throwable th7) {
                vi.j.d("Matrix.Safe", th7, "", new Object[0]);
                numValueOf = null;
            }
            int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            Object obj3 = msg.f247333a.get("commentScene");
            try {
                try {
                    kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                    numValueOf2 = Integer.valueOf(((Integer) obj3).intValue());
                } catch (Exception unused) {
                    jVar = env;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPostFinderDanmuku", String.valueOf(msg.f247333a), null);
                    jVar.f247399d.c(msg.f247558c, msg.f247564i + ":fail", null);
                    return false;
                }
            } catch (Throwable th8) {
                vi.j.d("Matrix.Safe", th8, "", new Object[0]);
                numValueOf2 = null;
            }
            int iIntValue2 = numValueOf2 != null ? numValueOf2.intValue() : 0;
            Object obj4 = msg.f247333a.get("actionType");
            try {
                kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                numValueOf3 = Integer.valueOf(((Integer) obj4).intValue());
            } catch (Throwable th9) {
                vi.j.d("Matrix.Safe", th9, "", new Object[0]);
                numValueOf3 = null;
            }
            int iIntValue3 = numValueOf3 != null ? numValueOf3.intValue() : 0;
            Object obj5 = msg.f247333a.get("content");
            try {
                kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.String");
                str2 = (String) obj5;
            } catch (Throwable th10) {
                vi.j.d("Matrix.Safe", th10, "", new Object[0]);
                str2 = null;
            }
            if (str2 != null) {
                str3 = str2;
            }
            jSONObject.put("businessType", str4);
            jSONObject.put("finderJumpId", iIntValue);
            jSONObject.put("commentScene", iIntValue2);
            jSONObject.put("actionType", iIntValue3);
            jSONObject.put("content", str3);
            jSONObject.put("eventType", 101);
            String str5 = com.tencent.mm.sdk.platformtools.z9.f182649a;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            com.tencent.mm.ipcinvoker.extension.l.a(str5, new JsApiPostFinderDanmuku$PostDanmakuData(string), t8.class, new u8(env, msg));
            return true;
        } catch (Exception unused2) {
            jVar = env;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiPostFinderDanmuku", String.valueOf(msg.f247333a), null);
            jVar.f247399d.c(msg.f247558c, msg.f247564i + ":fail", null);
            return false;
        }
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.storage.m.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "callFinderBulletCommentHandler";
    }
}
