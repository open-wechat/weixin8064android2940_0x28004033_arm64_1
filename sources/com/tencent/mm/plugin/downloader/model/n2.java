package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class n2 implements hx.z1 {

    /* renamed from: a */
    public final /* synthetic */ o2 f91730a;

    public n2(o2 o2Var) {
        this.f91730a = o2Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        o2 o2Var = this.f91730a;
        if (str != null) {
            o2Var.f91740h.d(t2.a(str), str);
        } else {
            o2Var.f91740h.d(0, LiteAppCenter.FRAMEWORK_TYPE_NONE);
        }
    }
}
