package c71;

import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class n implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19958d;

    public n(AppBrandVideoView appBrandVideoView) {
        this.f19958d = appBrandVideoView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws JSONException {
        int i16;
        AppBrandVideoView appBrandVideoView = this.f19958d;
        int cacheTimeSec = appBrandVideoView.getCacheTimeSec();
        int duration = appBrandVideoView.getDuration();
        if (duration != 0 && (i16 = (int) ((cacheTimeSec * 100.0f) / duration)) != appBrandVideoView.f78628s1) {
            appBrandVideoView.f78628s1 = i16;
            l71.p pVar = appBrandVideoView.C;
            if (pVar != null) {
                pVar.getClass();
                try {
                    m2.j("MicroMsg.Video.JsApiVideoCallback", "onVideoCacheUpdate, percent:%d, duration:%s", Integer.valueOf(i16), Integer.valueOf(duration));
                    JSONObject jSONObjectB = pVar.b();
                    jSONObjectB.put("buffered", i16);
                    jSONObjectB.put("duration", duration);
                    pVar.a(new l71.k(null), jSONObjectB);
                } catch (JSONException e16) {
                    m2.e("MicroMsg.Video.JsApiVideoCallback", "onVideoCacheUpdate e=%s", e16);
                }
            }
        }
        return true;
    }
}
