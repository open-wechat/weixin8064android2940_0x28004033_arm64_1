package jq2;

import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.appbrand.jsapi.audio.j3;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetectlight.Utils.YTAGFaceReflectForWXJNIInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.HashMap;
import jz1.a0;
import jz1.b0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.eh;

/* loaded from: classes13.dex */
public class i extends e {
    public lz1.f E = new lz1.f();
    public String F = "";

    @Override // jq2.e, jq2.t
    public void b(TextView textView) {
        mq2.a.j(textView, is4.a.r(textView.getContext(), R.string.c7h));
    }

    @Override // jq2.e
    public int e() {
        return 1;
    }

    @Override // jq2.e
    public int g() {
        return 0;
    }

    @Override // jq2.e
    public int h() {
        return 0;
    }

    @Override // jq2.e
    public String m(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            eh ehVar = new eh();
            byte[] bArrD = s.d(jSONObject, String.valueOf(this.f282117f));
            ehVar.f398196e = com.tencent.mm.protobuf.g.b(bArrD);
            ehVar.f398195d = com.tencent.mm.protobuf.g.b(s.b(String.valueOf(this.f282117f), bArrD));
            String strConcat = s0.h().concat("/release_out.fd");
            s0.l(ehVar.toByteArray(), strConcat);
            m2.j("MicroMsg.FaceFlashManagerNumber", "save verify result to bioId:%s file:%s  fileSize:%s", String.valueOf(this.f282117f), strConcat, Long.valueOf(w6.l(strConcat)));
            return strConcat;
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "number get yt result data error", new Object[0]);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jq2.e, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if (!(n1Var instanceof a0) && !(n1Var instanceof b0)) {
            super.onSceneEnd(i16, i17, str, n1Var);
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerNumber", "[cgi-ret]NetSceneGetBioConfig errType:%s errCode:%s errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        this.f282131w = System.currentTimeMillis();
        lq2.c.k("rspCfg", Integer.valueOf(i17));
        lq2.c.b().f53406s = System.currentTimeMillis();
        lq2.c.b().f53394g = i17;
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        if (i16 == 0 && i17 == 0) {
            jz1.b bVar = (jz1.b) n1Var;
            this.f282117f = bVar.h();
            String strDecrypt = YTAGFaceReflectForWXJNIInterface.decrypt(this.f282117f + "", bVar.d(), bVar.d().length);
            m2.j("MicroMsg.FaceFlashManagerNumber", "mBioId:%s decryptConfig:%s", Long.valueOf(this.f282117f), strDecrypt);
            try {
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0);
                jSONObject.put("errormsg", "OK");
                jSONObject.put("type", 1);
                JSONArray jSONArrayOptJSONArray = new JSONObject(strDecrypt).optJSONArray("face_action_seq");
                if (jSONArrayOptJSONArray != null) {
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optInt("action_id", 0) == 4) {
                            String strOptString = jSONObjectOptJSONObject.optString("action_data");
                            this.F = strOptString;
                            String strReplaceAll = strOptString.replaceAll("(.)", "$1,");
                            jSONObject.put("action_data", strReplaceAll.substring(0, strReplaceAll.length() - 1));
                        }
                    }
                }
            } catch (JSONException e16) {
                m2.n("MicroMsg.FaceFlashManagerError", e16, "reflect get config error", new Object[0]);
            }
        } else {
            m2.e("MicroMsg.FaceFlashManagerError", "get mBioId failed", null);
            lq2.c.b().B = 3;
            try {
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 90036);
                jSONObject.put("errormsg", "WeChat face get config error!");
                jSONObject.put("err_feedback", this.f282122n);
                jSONObject.put("err_msg", is4.a.r(this.f282123o, R.string.net_fetch_failed));
            } catch (JSONException e17) {
                m2.n("MicroMsg.FaceFlashManagerError", e17, "reflect get config error2", new Object[0]);
            }
        }
        map.put("response", jSONObject.toString());
        m2.j("MicroMsg.FaceFlashManagerNumber", "set ytsdk number config:%s", map);
        this.f282115d.onNetworkResponseEvent(map, null);
    }

    public void p() {
        m2.j("MicroMsg.FaceFlashManagerNumber", j3.NAME, null);
        this.E.c();
        lz1.f fVar = this.E;
        fVar.getClass();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: recycling voice.", null);
        fVar.f301476a = null;
        lz1.f fVar2 = this.E;
        wk.c cVarF = oz1.s.e().f();
        synchronized (fVar2.f301482g) {
            fVar2.f301482g.remove(cVarF);
        }
    }

    @Override // jq2.e, jq2.t
    public void release() {
        m2.j("MicroMsg.FaceFlashManagerNumber", "release", null);
        super.release();
        lz1.f fVar = this.E;
        fVar.getClass();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: recycling voice.", null);
        fVar.f301476a = null;
        this.E.b();
    }

    @Override // jq2.e, jq2.t
    public void reset() {
        m2.j("MicroMsg.FaceFlashManagerNumber", "reset", null);
        super.reset();
        p();
        lz1.f fVar = this.E;
        fVar.getClass();
        m2.j("MicroMsg.FaceVoiceRecordLogic", "hy: recycling voice.", null);
        fVar.f301476a = null;
        this.E.b();
        this.E = new lz1.f();
    }
}
