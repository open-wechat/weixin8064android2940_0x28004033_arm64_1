package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class w implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ t8 f76435a;

    /* renamed from: b */
    public final /* synthetic */ int f76436b;

    public w(x xVar, t8 t8Var, int i16) {
        this.f76435a = t8Var;
        this.f76436b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        JSONObject jSONObject = new JSONObject();
        int i18 = this.f76436b;
        t8 t8Var = this.f76435a;
        if (i16 == 0 && i17 == 0) {
            t8Var.a(i18, a.a("", 0, jSONObject));
        } else if (i16 == 4) {
            t8Var.a(i18, a.a(str, i17, jSONObject));
        } else {
            t8Var.a(i18, a.a(str, -1, jSONObject));
        }
    }
}
