package com.tencent.mm.plugin.appbrand.jsapi.finder;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.protocal.protobuf.FinderUserPageResponse;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class f implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ t8 f76418a;

    /* renamed from: b */
    public final /* synthetic */ int f76419b;

    public f(g gVar, t8 t8Var, int i16) {
        this.f76418a = t8Var;
        this.f76419b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        int i18 = this.f76419b;
        t8 t8Var = this.f76418a;
        if (i16 != 0 || i17 != 0) {
            JSONObject jSONObject = new JSONObject();
            if (i16 == 4) {
                t8Var.a(i18, a.a(str, i17, jSONObject));
                return;
            } else {
                t8Var.a(i18, a.a(str, -1, jSONObject));
                return;
            }
        }
        FinderUserPageResponse finderUserPageResponse = (FinderUserPageResponse) oVar.f66621b.f66604a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2 = ah0.b0.b(finderUserPageResponse);
            t8Var.a(i18, a.a("", 0, jSONObject2));
        } catch (Exception e16) {
            m2.n("MicroMsg.Finder.JsApiFetchFinderProfileFeed", e16, "JsApiFetchFinderProfileFeed", new Object[0]);
            t8Var.a(i18, a.a(e16.getMessage(), -1, jSONObject2));
        }
    }
}
