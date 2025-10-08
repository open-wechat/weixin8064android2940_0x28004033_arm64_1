package u61;

import com.tencent.mm.plugin.appbrand.app.m7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p31.q0;
import p31.t0;

/* loaded from: classes6.dex */
public class h extends k {
    public static final int CTRL_INDEX = 705;
    public static final String NAME = "openVideoEditor";

    /* JADX WARN: Removed duplicated region for block: B:78:0x0123 A[Catch: JSONException -> 0x01b6, TryCatch #1 {JSONException -> 0x01b6, blocks: (B:53:0x001b, B:54:0x003d, B:56:0x0060, B:57:0x0080, B:59:0x0088, B:61:0x00ac, B:63:0x00b3, B:76:0x00d5, B:78:0x0123, B:80:0x0147, B:81:0x0168, B:74:0x00ca, B:66:0x00bd), top: B:88:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void H(u61.h r25, com.tencent.mm.plugin.appbrand.service.c0 r26, int r27, int r28, java.lang.String r29, org.json.JSONObject r30, org.json.JSONObject r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u61.h.H(u61.h, com.tencent.mm.plugin.appbrand.service.c0, int, int, java.lang.String, org.json.JSONObject, org.json.JSONObject):void");
    }

    @Override // u61.k
    public void F(c0 c0Var, JSONObject jSONObject, int i16) throws JSONException {
        m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: %s %s", NAME, jSONObject.toString());
        if (c0Var.p0() == null) {
            c0Var.a(i16, o("fail:internal error invalid android context"));
            return;
        }
        m7.a();
        int iOptInt = jSONObject.optInt("editType");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdkParmas");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("editorParmas");
        if (iOptInt == 1) {
            if (jSONObjectOptJSONObject == null) {
                c0Var.a(i16, o(String.format("fail: sdkParmas get failed", new Object[0])));
                return;
            } else {
                I(c0Var, jSONObjectOptJSONObject, new a(this, c0Var, i16));
                return;
            }
        }
        if (iOptInt == 2) {
            if (jSONObjectOptJSONObject2 == null) {
                c0Var.a(i16, o(String.format("fail: editorParmas get failed", new Object[0])));
                return;
            } else {
                J(c0Var, jSONObjectOptJSONObject2, new b(this, c0Var, i16));
                return;
            }
        }
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject2 == null) {
            c0Var.a(i16, o(String.format("fail: sdkParmas or editorParmas get failed", new Object[0])));
        } else {
            I(c0Var, jSONObjectOptJSONObject, new d(this, c0Var, i16, jSONObjectOptJSONObject2));
        }
    }

    public final void I(c0 c0Var, JSONObject jSONObject, t0 t0Var) throws JSONException {
        try {
            m2.j("MicroMsg.GameRecord.JsApiOpenVideoEditor", "hy: editForMediaSdk %s %s", NAME, jSONObject.toString());
            JSONObject jSONObject2 = new JSONObject();
            String strOptString = jSONObject.optString("videoSrc", "");
            if (x8.K0(strOptString)) {
                t0Var.a(2, -3, "sdkParmas videoSrc not set", new JSONObject());
                return;
            }
            jSONObject2.put("videoPath", c0Var.I0().Z().getAbsoluteFile(strOptString, false).o());
            String strOptString2 = jSONObject.optString("bgmSrc", "");
            if (!x8.K0(strOptString2)) {
                jSONObject2.put("audioPath", c0Var.I0().Z().getAbsoluteFile(strOptString2, false).o());
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("timeRange");
            if (jSONArrayOptJSONArray != null) {
                jSONObject2.put("videoSlices", jSONArrayOptJSONArray);
            }
            jSONObject2.put("audioVolume", jSONObject.optDouble("volume", 1.0d));
            jSONObject2.put("atempo", jSONObject.optDouble("atempo", 1.0d));
            jSONObject2.put("mix", jSONObject.optBoolean("audioMix"));
            j jVarC = C(c0Var, new Date().getTime() + ".mp4", true);
            if (jVarC != null) {
                String str = jVarC.f370238a;
                if (!x8.K0(str) && !x8.K0(jVarC.f370239b)) {
                    jSONObject2.put(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, str);
                    q0 q0VarE = E(c0Var);
                    q0VarE.f324046a.postToWorker(new p31.h(q0VarE, jSONObject2, new e(this, jVarC, t0Var)));
                    return;
                }
            }
            t0Var.a(1, -1, "create file failed", new JSONObject());
        } catch (JSONException e16) {
            t0Var.a(2, -1, String.format("editForMediaSdk error: " + e16.getMessage(), new Object[0]), new JSONObject());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0127 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void J(com.tencent.mm.plugin.appbrand.service.c0 r19, org.json.JSONObject r20, p31.t0 r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 399
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u61.h.J(com.tencent.mm.plugin.appbrand.service.c0, org.json.JSONObject, p31.t0):void");
    }
}
