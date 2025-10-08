package ej4;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class i implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f221817d;

    public i(j jVar) {
        this.f221817d = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        int currPosMs;
        j jVar = this.f221817d;
        try {
            currPosMs = jVar.f221818a.getCurrPosMs();
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiVideoCallback", "OnVideoTimeUpdate e=%s", e16);
        }
        if (Math.abs(currPosMs - jVar.f221820c) < 250) {
            return true;
        }
        jVar.f221820c = currPosMs;
        JSONObject jSONObjectH = jVar.h();
        jSONObjectH.put("currentTime", jVar.f221818a.getCurrPosSec());
        jVar.j(jVar.g(4, jSONObjectH));
        return true;
    }
}
