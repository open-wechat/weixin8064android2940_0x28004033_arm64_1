package com.tencent.mm.plugin.appbrand.config;

import h21.w;
import java.util.LinkedList;
import oh5.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class b implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandGlobalSystemConfig f73096d;

    public b(AppBrandGlobalSystemConfig appBrandGlobalSystemConfig) {
        this.f73096d = appBrandGlobalSystemConfig;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        try {
            LinkedList linkedList = new LinkedList();
            je.e.b(jSONObject.getJSONArray("list"), new w(this, linkedList));
            this.f73096d.M.f72846h.put(jSONObject.getLong("UsedTime"), linkedList);
        } catch (JSONException unused) {
        }
        return f0.f319900a;
    }
}
