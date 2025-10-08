package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.aa6;

/* loaded from: classes9.dex */
public class d implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f165208d;

    public d(j jVar) {
        this.f165208d = jVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        j jVar = this.f165208d;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("retCode", i17);
            jSONObject.put("errMsg", str);
            if (i16 != 0 || i17 != 0) {
                m2.s("MicroMsg.TopStory.TopStoryWebData", "NetSceneTopStoryPostComment response, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            } else if (((com.tencent.mm.plugin.topstory.ui.home.a) jVar.f364784d) != null) {
                String str2 = ((aa6) ((k94.f) n1Var).f287853e.f66621b.f66604a).f394570d;
                String str3 = ((aa6) ((k94.f) n1Var).f287853e.f66621b.f66604a).f394571e;
                jSONObject.put("commentId", str2);
                jSONObject.put("requestId", str3);
            }
        } catch (JSONException unused) {
        }
        com.tencent.mm.plugin.topstory.ui.home.a aVar = (com.tencent.mm.plugin.topstory.ui.home.a) jVar.f364784d;
        if (aVar != null) {
            String string = jSONObject.toString();
            l lVar = ((com.tencent.mm.plugin.topstory.ui.home.j) aVar).f165011m;
            lVar.getClass();
            x3.h(new m0(lVar, string));
        }
    }
}
