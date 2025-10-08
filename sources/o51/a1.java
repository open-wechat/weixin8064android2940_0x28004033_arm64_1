package o51;

import com.tencent.mm.plugin.appbrand.jsapi.live.AppBrandLivePusherView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class a1 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a */
    public final /* synthetic */ JSONObject f316535a;

    /* renamed from: b */
    public final /* synthetic */ AppBrandLivePusherView f316536b;

    /* renamed from: c */
    public final /* synthetic */ String f316537c;

    public a1(c1 c1Var, JSONObject jSONObject, AppBrandLivePusherView appBrandLivePusherView, String str) {
        this.f316535a = jSONObject;
        this.f316536b = appBrandLivePusherView;
        this.f316537c = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) throws JSONException {
        boolean zK0 = x8.K0(str);
        f51.d dVar = f51.g.f225974m;
        AppBrandLivePusherView appBrandLivePusherView = this.f316536b;
        String str2 = this.f316537c;
        if (zK0) {
            m2.e("MicroMsg.JsApiOperateLivePusher", "operatePlayBgm, download file fail, url:%s", str2);
            HashMap map = new HashMap();
            map.put("url", str2);
            appBrandLivePusherView.d(dVar, CodecError.CONFIG_SURFACE_NULL, "download file fail", map);
            return;
        }
        String strI = w6.i(str, false);
        m2.j("MicroMsg.JsApiOperateLivePusher", "operatePlayBgm, local file path:%s, realLocalPath: %s", str, strI);
        JSONObject jSONObject = this.f316535a;
        try {
            jSONObject.put("BGMFilePath", strI);
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiOperateLivePusher", "operatePlayBgm, set param fail", e16);
        }
        if (appBrandLivePusherView.f("playBGM", jSONObject)) {
            return;
        }
        m2.e("MicroMsg.JsApiOperateLivePusher", "operatePlayBgm, play bgm fail, url:%s", str2);
        HashMap map2 = new HashMap();
        map2.put("url", str2);
        appBrandLivePusherView.d(dVar, CodecError.CONFIG_SURFACE_NULL, "download file fail", map2);
    }
}
