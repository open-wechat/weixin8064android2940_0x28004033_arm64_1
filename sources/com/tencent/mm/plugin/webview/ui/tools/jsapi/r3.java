package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class r3 implements ec0.f {

    /* renamed from: a */
    public final /* synthetic */ s3 f175245a;

    public r3(s3 s3Var) {
        this.f175245a = s3Var;
    }

    @Override // ec0.f
    public void a(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("wepkg_info", jSONObject);
        s3 s3Var = this.f175245a;
        s3Var.f175276e.j5(s3Var.f175275d, "getLocalWePkgInfo:ok", map);
    }
}
