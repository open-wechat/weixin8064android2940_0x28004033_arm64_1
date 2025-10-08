package com.tencent.mm.plugin.appbrand.jsapi;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f76034d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f5 f76035e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f76036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f76037g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e5(com.tencent.mm.plugin.appbrand.y yVar, f5 f5Var, boolean z16, int i16) {
        super(0);
        this.f76034d = yVar;
        this.f76035e = f5Var;
        this.f76036f = z16;
        this.f76037g = i16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        com.tencent.mm.plugin.appbrand.y yVar = this.f76034d;
        com.tencent.mm.plugin.appbrand.page.p5 p5VarA = pf.a(yVar);
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = p5VarA instanceof com.tencent.mm.plugin.appbrand.page.h7 ? (com.tencent.mm.plugin.appbrand.page.h7) p5VarA : null;
        if (h7Var != null) {
            h7Var.L.setDisableContextMenuItems(this.f76036f ? Integer.MAX_VALUE : 0);
        } else if (yVar != null) {
            f5 f5Var = this.f76035e;
            f5Var.getClass();
            String str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            if (str == null) {
                str = "";
            }
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 4);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(this.f76037g, f5Var.u(str, jSONObject));
        }
        return oh5.f0.f319900a;
    }
}
