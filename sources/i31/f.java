package i31;

import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.jsapi.share.o0;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p31.n0;
import p31.q0;

/* loaded from: classes6.dex */
public class f extends d {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        c0 c0Var = (c0) lVar;
        m2.j("MicroMsg.WAGameJsApiScreenRecorderEdit", "hy: request clip and share", null);
        String strOptString = jSONObject.optString("videoSrc");
        String strOptString2 = jSONObject.optString("bgmSrc");
        String strOptString3 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("timeRange");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("shareOptions");
        double dOptDouble = jSONObject.optDouble("volume", 1.0d);
        if (x8.K0(strOptString)) {
            str = "not provide video file src!";
        } else {
            if (x8.K0(strOptString2)) {
                m2.s("MicroMsg.WAGameJsApiScreenRecorderEdit", "hy: not provide bgm, but it's ok", null);
            }
            if (c0Var.getRuntime() == null) {
                str = "get runtime failed!";
            } else if (c0Var.getRuntime().Z() == null) {
                str = "get file system failed!";
            } else {
                i1 i1VarAccess = c0Var.getRuntime().Z().access(strOptString);
                i1 i1Var = i1.OK;
                str = i1VarAccess != i1Var ? "not found video file!" : (x8.K0(strOptString2) || c0Var.getRuntime().Z().access(strOptString2) == i1Var) ? "ok" : "not found audio file!";
            }
        }
        if (!"ok".equalsIgnoreCase(str)) {
            F(c0Var, i16, 2, o0.CTRL_INDEX, str);
            return;
        }
        c cVarC = C(c0Var, "cut_game_screenrecord.mp4", true);
        if (cVarC != null) {
            String str2 = cVarC.f266540a;
            if (!x8.K0(str2)) {
                try {
                    Object objO = c0Var.I0().Z().getAbsoluteFile(strOptString, false).o();
                    String strO = x8.K0(strOptString2) ? null : c0Var.I0().Z().getAbsoluteFile(strOptString2, false).o();
                    jSONObject.put("videoPath", objO);
                    jSONObject.put("videoSlices", jSONArrayOptJSONArray);
                    if (!x8.K0(strO)) {
                        jSONObject.put("audioPath", strO);
                        jSONObject.put("audioVolume", dOptDouble);
                        jSONObject.put("audioTransBitrate", 64000);
                        jSONObject.put("audioTransSamplerate", 44100);
                        jSONObject.put("audioTransChannel", 2);
                    }
                    jSONObject.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str2);
                    q0 q0VarB = q0.b(c0Var.getAppId(), c0Var);
                    q0VarB.f324046a.postToWorker(new p31.h(q0VarB, jSONObject, new e(this, c0Var, i16, cVarC, strOptString3, jSONArrayOptJSONArray2, jSONObject)));
                    return;
                } catch (JSONException e16) {
                    F(c0Var, i16, 1, -1, e16.getMessage());
                    return;
                } catch (Exception e17) {
                    F(c0Var, i16, 1, -1, e17.getMessage());
                    return;
                }
            }
        }
        m2.e("MicroMsg.WAGameJsApiScreenRecorderEdit", "hy: WAGameJsApiScreenRecorderOperate, alloc file failed", null);
        F(c0Var, i16, 2, -1, "internal create file failed!");
    }

    public void F(t8 t8Var, int i16, int i17, int i18, String str) {
        m2.s("MicroMsg.WAGameJsApiScreenRecorderEdit", "hy: fail errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        HashMap map = new HashMap(1);
        map.put("errCode", Integer.valueOf(i18));
        t8Var.a(i16, r(String.format("fail: errType: %d, errCode: %d, %s", Integer.valueOf(i17), Integer.valueOf(i18), str), map));
    }

    public void G(c0 c0Var, int i16, c cVar, String str, JSONArray jSONArray, n0 n0Var, JSONObject jSONObject) {
        String str2 = cVar.f266541b;
        if (x8.K0(str2)) {
            F(c0Var, i16, 1, 802, "clipped file lost");
            return;
        }
        HashMap map = new HashMap(2);
        map.put("errCode", 0);
        map.put("videoPath", str2);
        c0Var.a(i16, r("ok", map));
    }
}
