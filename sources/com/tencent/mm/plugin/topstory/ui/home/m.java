package com.tencent.mm.plugin.topstory.ui.home;

import androidx.appcompat.app.AppCompatActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f165056d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f165057e;

    public m(j jVar, String str) {
        this.f165057e = jVar;
        this.f165056d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        j jVar = this.f165057e;
        String str = this.f165056d;
        jVar.Q = j.a(jVar, str);
        AppCompatActivity context = jVar.f165004d.getContext();
        jVar.getClass();
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", "enterFinderUI() called with: context = [" + context + "], json = [" + str + "]", null);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject(str).getJSONObject("open_finder_feed_ext_info");
            jSONObject2.put("requestCode", 16);
            String strOptString = jSONObject2.optString("sessionId");
            String str2 = jVar.f165006f.f414130e;
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("sessionId", strOptString);
            jSONObject3.put("topStorySessionId", str2);
            jSONObject2.put("sessionId", jSONObject3);
            jSONObject.put("extInfo", jSONObject2);
            if (((f5) bv4.n0.c(f5.class)) != null) {
                b32.a1.f11528a.B(context, jSONObject.toString(), null, null);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStory.TopStoryHomeUIComponentImpl", e16, "enterFinderUI error", new Object[0]);
        }
    }
}
