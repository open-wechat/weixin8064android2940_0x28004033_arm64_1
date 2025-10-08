package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class j implements com.tencent.mm.model.gdpr.b {

    /* renamed from: a */
    public final /* synthetic */ String f135080a;

    /* renamed from: b */
    public final /* synthetic */ JSONObject f135081b;

    /* renamed from: c */
    public final /* synthetic */ boolean f135082c;

    /* renamed from: d */
    public final /* synthetic */ k f135083d;

    public j(k kVar, String str, JSONObject jSONObject, boolean z16) {
        this.f135083d = kVar;
        this.f135080a = str;
        this.f135081b = jSONObject;
        this.f135082c = z16;
    }

    @Override // com.tencent.mm.model.gdpr.b
    public void a(int i16) throws JSONException {
        k kVar = this.f135083d;
        if (i16 == 0) {
            kVar.y(this.f135080a, this.f135081b, this.f135082c);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiAddContact", "EU user failed", null);
            kVar.f134947f.a("addContact:fail  EU user failed");
        }
    }
}
