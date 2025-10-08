package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ax6;

/* loaded from: classes8.dex */
public class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165213d;

    public f(j jVar) {
        this.f165213d = jVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        j jVar = this.f165213d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("retCode", i17);
            jSONObject.put("errMsg", str);
            if (i16 != 0 || i17 != 0) {
                m2.s("MicroMsg.TopStory.TopStoryWebData", "NetSceneSearchWebComm response, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                jSONObject.put("requestId", ((k94.a) n1Var).f287840g);
            } else if (((com.tencent.mm.plugin.topstory.ui.home.a) jVar.f364784d) != null) {
                jSONObject.put("commResp", ((ax6) ((k94.a) n1Var).f287838e.f66621b.f66604a).f395165d);
                jSONObject.put("requestId", ((ax6) ((k94.a) n1Var).f287838e.f66621b.f66604a).f395166e);
            }
        } catch (JSONException unused) {
        }
        com.tencent.mm.plugin.topstory.ui.home.a aVar = (com.tencent.mm.plugin.topstory.ui.home.a) jVar.f364784d;
        if (aVar != null) {
            String string = jSONObject.toString();
            l lVar = ((com.tencent.mm.plugin.topstory.ui.home.j) aVar).f165011m;
            lVar.getClass();
            x3.h(new k0(lVar, string));
        }
    }
}
