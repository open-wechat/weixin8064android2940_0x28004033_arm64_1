package com.tencent.mm.plugin.appbrand.jsapi;

import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class f4 implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f76096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WeakReference f76097b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f76098c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h4 f76099d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f76100e;

    public f4(WeakReference weakReference, int i16, h4 h4Var, String str) {
        this.f76097b = weakReference;
        this.f76098c = i16;
        this.f76099d = h4Var;
        this.f76100e = str;
    }

    @Override // o0.a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean apply(List input) throws JSONException {
        boolean z16;
        h4 h4Var = this.f76099d;
        int i16 = this.f76098c;
        WeakReference weakReference = this.f76097b;
        kotlin.jvm.internal.o.g(input, "input");
        if (this.f76096a) {
            z16 = false;
        } else {
            try {
                com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) weakReference.get();
                if (yVar != null) {
                    JSONObject jSONObject = new JSONObject();
                    String str = this.f76100e;
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = input.iterator();
                    while (it.hasNext()) {
                        h21.b5 b5Var = (h21.b5) it.next();
                        JSONObject jSONObjectOptJSONObject = new JSONObject(b5Var.field_appInfo).optJSONObject("PluginInfo");
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        jSONArray.put(jSONObjectOptJSONObject.put("appId", b5Var.field_appId));
                    }
                    jSONObject.put("contactList", jSONArray);
                    jSONObject.put("callbackId", str);
                    yVar.a(i16, h4Var.s("ok", jSONObject));
                }
            } catch (JSONException unused) {
                com.tencent.mm.plugin.appbrand.y yVar2 = (com.tencent.mm.plugin.appbrand.y) weakReference.get();
                if (yVar2 != null) {
                    yVar2.a(i16, h4Var.o("fail: toJson fail"));
                }
            }
            z16 = true;
            this.f76096a = true;
        }
        return Boolean.valueOf(z16);
    }
}
