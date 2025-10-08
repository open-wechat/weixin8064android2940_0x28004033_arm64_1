package jq2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.FaceFlashLogOpenStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.facedetect.model.s0;
import com.tencent.mm.plugin.facedetectlight.Utils.YTAGFaceReflectForWXJNIInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tencent.youtu.sdkkitframework.net.YtSDKKitNetHelper;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import jz1.a0;
import jz1.b0;
import jz1.v;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import rg0.j1;
import wq4.eh;
import wq4.v13;
import xv.z;

/* loaded from: classes13.dex */
public class e implements t, u0, dm.j {
    public float A;
    public float B;
    public boolean C;
    public int D;

    /* renamed from: d */
    public YtSDKKitFramework.IYtSDKKitNetResponseParser f282115d;

    /* renamed from: e */
    public int f282116e;

    /* renamed from: f */
    public long f282117f;

    /* renamed from: g */
    public String f282118g;

    /* renamed from: h */
    public String f282119h;

    /* renamed from: i */
    public String f282120i;

    /* renamed from: m */
    public boolean f282121m;

    /* renamed from: n */
    public String f282122n;

    /* renamed from: o */
    public Activity f282123o;

    /* renamed from: s */
    public nq2.a f282127s;

    /* renamed from: y */
    public ru0.e f282133y;

    /* renamed from: z */
    public ru0.c f282134z;

    /* renamed from: p */
    public int f282124p = -1;

    /* renamed from: q */
    public boolean f282125q = true;

    /* renamed from: r */
    public long f282126r = -1;

    /* renamed from: t */
    public final boolean f282128t = j1.b().n();

    /* renamed from: u */
    public String f282129u = "";

    /* renamed from: v */
    public long f282130v = 0;

    /* renamed from: w */
    public long f282131w = 0;

    /* renamed from: x */
    public String f282132x = "";

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws JSONException {
        int i17 = gVar == null ? -1 : gVar.field_retCode;
        lq2.c.k("rspCdn", Integer.valueOf(i17));
        lq2.c.b().f53395h = i17;
        lq2.c.b().f53397j = System.currentTimeMillis() - this.f282130v;
        if (i16 == -21005) {
            m2.j("MicroMsg.FaceFlashManagerData", "hy: ERR_CNDCOM_MEDIA_IS_UPLOADING cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
            return 0;
        }
        if (gVar == null || gVar.field_retCode != 0 || !this.f282132x.equals(str)) {
            if (i16 != 0 || (gVar != null && gVar.field_retCode != 0)) {
                m2.s("MicroMsg.FaceFlashManagerData", "hy: cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                lq2.c.b().B = 5;
                HashMap<String, String> map = new HashMap<>();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 90020);
                    String strR = is4.a.r(this.f282123o, R.string.msg_net_error);
                    jSONObject.put("err_feedback", this.f282122n);
                    jSONObject.put("err_msg", strR);
                } catch (JSONException unused) {
                }
                map.put("response", jSONObject.toString());
                this.f282115d.onNetworkResponseEvent(map, null);
            }
            return 0;
        }
        m2.j("MicroMsg.FaceFlashManagerData", "hy: sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
        String str2 = gVar.field_fileId;
        Bundle bundle = new Bundle();
        bundle.putString("key_pic_cdn_id", str2);
        bundle.putString("key_cdn_aes_key", gVar.field_aesKey);
        lq2.c.j("reqVerify");
        lq2.c.m(9);
        lq2.c.b().f53409v = System.currentTimeMillis();
        this.f282127s.a(this.f282116e, this.f282117f, str2, gVar.field_aesKey, this.f282118g, this.f282119h, h(), 0.0f, this.f282121m ? 1 : 0, this.f282125q, this.D, this);
        return 0;
    }

    @Override // jq2.t
    public void a(TextView textView, String str) {
        try {
            boolean z16 = true;
            if (!str.equals(StringCode.FL_ACT_BLINK) && !str.equals(StringCode.FL_ACT_OPEN_MOUTH) && !str.equals(StringCode.FL_ACT_SHAKE_HEAD) && !str.equals(StringCode.FL_ACT_NOD_HEAD)) {
                if (System.currentTimeMillis() - this.f282126r >= 1000) {
                    this.f282126r = System.currentTimeMillis();
                } else {
                    z16 = false;
                }
            }
            if (!z16) {
                m2.j("MicroMsg.FaceFlashManagerData", "onFrameworkEvent tips: unable to change text: %s", str);
                return;
            }
            String strC = mq2.a.c(textView.getContext(), str);
            m2.j("MicroMsg.FaceFlashManagerData", "updateTipText res:%s tip:%s", str, strC);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            mq2.a.j(textView, strC);
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "", new Object[0]);
        }
    }

    @Override // jq2.t
    public void b(TextView textView) {
    }

    @Override // jq2.t
    public void c(Intent intent, Activity activity) {
        nq2.a gVar;
        this.f282123o = activity;
        this.f282116e = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.f282118g = intent.getStringExtra("appId");
        this.f282119h = intent.getStringExtra("request_verify_pre_info");
        this.D = intent.getIntExtra("identify_type", 0);
        this.f282121m = intent.getBooleanExtra("needVideo", false);
        this.f282122n = intent.getStringExtra("feedbackUrl");
        this.f282125q = !intent.getBooleanExtra("face_flash_no_use_id_card", false);
        this.f282124p = Settings.System.getInt(activity.getContentResolver(), "screen_brightness", 100);
        switch (this.f282116e) {
            case 0:
                gVar = new nq2.g();
                break;
            case 1:
                gVar = new nq2.f();
                break;
            case 2:
            case 5:
                gVar = new nq2.h();
                break;
            case 3:
                gVar = new nq2.i();
                break;
            case 4:
                gVar = new nq2.c();
                break;
            case 6:
                gVar = new nq2.e();
                break;
            default:
                gVar = new nq2.b();
                break;
        }
        this.f282127s = gVar;
        String stringExtra = intent.getStringExtra("k_ticket");
        if (!x8.K0(stringExtra)) {
            m2.j("MicroMsg.FaceFlashManagerData", "has prepared ticket. force set", null);
            v.f284879f = stringExtra;
        }
        boolean z16 = this.f282128t;
        if (z16) {
            j1.d().a(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION, this);
        } else {
            j1.d().a(733, this);
        }
        j1.d().a(this.f282127s.getType(), this);
        FaceFlashLogOpenStruct faceFlashLogOpenStructB = lq2.c.b();
        faceFlashLogOpenStructB.f53413z = faceFlashLogOpenStructB.b("AppId", this.f282118g, true);
        m2.j("MicroMsg.FaceFlashManagerData", "[%s]intent data, scene:%s ,mAppId:%s verifyInfo:%s currentLight %s enterBrightness: %s isLogin:%s", getClass().getSimpleName(), Integer.valueOf(this.f282116e), this.f282118g, this.f282119h, Float.valueOf(0.0f), Integer.valueOf(this.f282124p), Boolean.valueOf(z16));
    }

    public final void d() {
        if (TextUtils.isEmpty(this.f282132x)) {
            return;
        }
        m2.j("MicroMsg.FaceFlashManagerData", "cancelSendTask media id:%s", this.f282132x);
        ((wv.l) ((z) n0.c(z.class))).ma(this.f282132x);
        this.f282132x = "";
    }

    public int e() {
        return 8;
    }

    public JSONObject f(String str, int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("err_type", 1);
            jSONObject.put("err_code", i16);
            jSONObject.put("err_feedback", this.f282122n);
            jSONObject.put("key_app_id", this.f282118g);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("err_msg", str);
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    public int g() {
        return 3;
    }

    public int h() {
        return 4;
    }

    public void i() {
        m2.j("MicroMsg.FaceFlashManagerData", "improveBrightness", null);
        if (this.f282123o == null) {
            return;
        }
        ((t0) t0.f344539d).B(new b(this));
    }

    public void j(String str) {
        m2.j("MicroMsg.FaceFlashManagerData", "initPrepareTip :%s", str);
        if (str.equals("1")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_blink);
            return;
        }
        if (str.equals("2")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_open_mouth);
            return;
        }
        if (str.equals("3")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_nod_head);
        } else if (str.equals("4")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_shake_head);
        } else if (str.equals("5")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_silence);
        }
    }

    public void k(String str) throws JSONException {
        lq2.c.b().f53398k = System.currentTimeMillis() - this.f282131w;
        lq2.c.c().f53422l = System.currentTimeMillis() - this.f282131w;
        String strM = m(str);
        if (TextUtils.isEmpty(strM) || !w6.k(strM)) {
            n(90034, is4.a.r(this.f282123o, R.string.c77));
        } else {
            o(strM);
        }
    }

    public void l() {
        m2.j("MicroMsg.FaceFlashManagerData", "restoreBrightness %d", Integer.valueOf(this.f282124p));
        if (this.f282124p > 0) {
            ((t0) t0.f344539d).B(new c(this));
        }
    }

    public String m(String str) {
        String strValueOf = String.valueOf(this.f282117f);
        String str2 = this.f282118g;
        int iG = g();
        try {
            JSONObject jSONObject = new JSONObject(str);
            eh ehVar = new eh();
            byte[] bArrA = s.a(strValueOf, s.e(strValueOf, str2, "", "", iG, jSONObject).toString());
            ehVar.f398196e = com.tencent.mm.protobuf.g.b(bArrA);
            ehVar.f398195d = com.tencent.mm.protobuf.g.b(s.b(strValueOf, bArrA));
            String strConcat = s0.h().concat("/release_out.fd");
            s0.l(ehVar.toByteArray(), strConcat);
            m2.j("MicroMsg.FaceFlashDataUtil", "save verify result to bioId:%s file:%s  fileSize:%s  fileMd5:%s", strValueOf, strConcat, Long.valueOf(w6.l(strConcat)), w6.p(strConcat));
            return strConcat;
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "reflect get yt result data error", new Object[0]);
            return "";
        }
    }

    public final void n(int i16, String str) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("err_type", 4);
            jSONObject.put("err_code", i16);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i16);
            jSONObject.put(StateEvent.Name.ERROR_CODE, i16);
            jSONObject.put("err_msg", str);
            jSONObject.put("err_feedback", this.f282122n);
        } catch (JSONException unused) {
        }
        map.put("response", jSONObject.toString());
        this.f282115d.onNetworkResponseEvent(map, null);
    }

    public void o(String str) throws JSONException {
        dm.l lVar = new dm.l();
        lVar.f214949f = this;
        String strF = s0.f(str);
        lVar.field_mediaId = strF;
        lVar.field_fullpath = str;
        lVar.field_thumbpath = "";
        lVar.field_fileType = 5;
        lVar.field_talker = "";
        lVar.field_priority = 2;
        lVar.field_needStorage = false;
        lVar.field_isStreamMedia = false;
        lVar.field_appType = 1;
        lVar.field_bzScene = 0;
        lVar.field_largesvideo = 0;
        lVar.f214951h = 5;
        this.f282132x = strF;
        lq2.c.j("reqCdn");
        this.f282130v = System.currentTimeMillis();
        lq2.c.m(8);
        if (((wv.l) ((z) n0.c(z.class))).fa(lVar)) {
            return;
        }
        m2.e("MicroMsg.FaceFlashManagerData", "hy: cdntra addSendTask failed. clientid:%s", lVar.field_mediaId);
        lq2.c.b().B = 5;
        lq2.c.c().f53429s = 5;
        lq2.c.j("cdnFailTask");
        n(90019, "face file add to cdn failed");
    }

    @Override // jq2.t
    public void onNetworkRequestEvent(String str, String str2, HashMap map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) throws JSONException {
        m2.j("MicroMsg.FaceFlashManagerData", "onNetworkRequestEvent  url:%s requestContent:%s requestHeaders:%s", str, str2, map);
        this.f282115d = iYtSDKKitNetResponseParser;
        if (!str.contains("wechat_face_config")) {
            if (!str.contains("wechat_face_verify")) {
                YtSDKKitNetHelper.getInstance().sendNetworkRequest(str, str2, map, new a(this, iYtSDKKitNetResponseParser));
                return;
            }
            lq2.c.b().f53408u = System.currentTimeMillis();
            l();
            k(str2);
            lq2.b.e(e());
            return;
        }
        lq2.c.b().f53405r = System.currentTimeMillis();
        lq2.c.j("reqCfg");
        i();
        m2.j("MicroMsg.FaceFlashManagerData", "requestConfig", null);
        lq2.c.m(2);
        try {
            String string = new JSONObject(str2).getString("select_data");
            this.f282120i = string;
            m2.j("MicroMsg.FaceFlashManagerData", "getConfig selectData:%s", string);
        } catch (JSONException e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "reflect get yt config data error", new Object[0]);
        }
        v13 v13Var = new v13();
        v13Var.f412153d = this.D;
        if (this.f282128t) {
            j1.d().g(new a0(this.f282116e, e(), this.f282118g, this.f282119h, this.f282120i.getBytes(), v13Var));
        } else {
            j1.d().g(new b0(this.f282116e, e(), this.f282118g, this.f282119h, this.f282120i.getBytes(), v13Var));
        }
        lq2.b.d(e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        if ((n1Var instanceof a0) || (n1Var instanceof b0)) {
            m2.j("MicroMsg.FaceFlashManagerData", "[cgi-ret]NetSceneGetBioConfig errType:%s errCode:%s errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            lq2.c.b().f53406s = System.currentTimeMillis();
            lq2.c.k("rspCfg", Integer.valueOf(i17));
            lq2.c.b().f53394g = i17;
            this.f282131w = System.currentTimeMillis();
            if (i16 != 0 || i17 != 0) {
                HashMap<String, String> map = new HashMap<>();
                JSONObject jSONObject = new JSONObject();
                try {
                    lq2.c.b().B = 3;
                    jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 90036);
                    jSONObject.put("err_feedback", this.f282122n);
                    jSONObject.put("err_msg", is4.a.r(this.f282123o, R.string.net_fetch_failed));
                } catch (JSONException unused) {
                }
                map.put("response", jSONObject.toString());
                this.f282115d.onNetworkResponseEvent(map, null);
                m2.e("MicroMsg.FaceFlashManagerError", "get mBioId failed", null);
                return;
            }
            jz1.b bVar = (jz1.b) n1Var;
            this.f282117f = bVar.h();
            String strDecrypt = YTAGFaceReflectForWXJNIInterface.decrypt(this.f282117f + "", bVar.d(), bVar.d().length);
            HashMap<String, String> map2 = new HashMap<>();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0);
                jSONObject2.put("err_msg", "OK");
                jSONObject2.put("type", 1);
                jSONObject2.put("smallface_ratio_threshold", bVar.c());
                JSONObject jSONObject3 = new JSONObject();
                m2.j("MicroMsg.FaceFlashManagerData", "update smallface_ratio_threshold:%f", Float.valueOf(bVar.c()));
                jSONObject3.put("smallface_ratio_threshold", bVar.c());
                YtSDKKitFramework.getInstance().updateSDKSetting(jSONObject3);
                if (bVar.r() != null) {
                    try {
                        jSONObject2.put("select_data", new JSONObject(new String(bVar.r())));
                    } catch (Exception e16) {
                        m2.n("MicroMsg.FaceFlashManagerData", e16, "parse selectJson error", new Object[0]);
                    }
                }
                JSONArray jSONArrayOptJSONArray = new JSONObject(strDecrypt).optJSONArray("face_action_seq");
                if (jSONArrayOptJSONArray != null) {
                    for (int i18 = 0; i18 < jSONArrayOptJSONArray.length(); i18++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i18);
                        if (jSONObjectOptJSONObject != null) {
                            if (jSONObjectOptJSONObject.optInt("action_id", 0) == 6) {
                                jSONObject2.put("data", jSONObjectOptJSONObject.optString("action_data"));
                                jSONObject2.put("color_data", jSONObjectOptJSONObject.optString("action_data"));
                            }
                            if (jSONObjectOptJSONObject.optInt("action_id", 0) == 7) {
                                String strOptString = jSONObjectOptJSONObject.optString("action_data", "0");
                                j(strOptString);
                                jSONObject2.put("action_data", strOptString);
                            }
                        }
                    }
                }
            } catch (JSONException e17) {
                m2.n("MicroMsg.FaceFlashManagerError", e17, "reflect get config error", new Object[0]);
            }
            map2.put("response", jSONObject2.toString());
            this.f282115d.onNetworkResponseEvent(map2, null);
            m2.j("MicroMsg.FaceFlashManagerData", "[sdk-info] mBioId:%s decryptConfig:%s retMap:%s", Long.valueOf(this.f282117f), strDecrypt, map2);
            return;
        }
        try {
            if (n1Var instanceof nq2.d) {
                lq2.c.b().f53410w = System.currentTimeMillis();
                lq2.c.k("rspVerify", Integer.valueOf(i17));
                lq2.c.b().f53396i = i17;
                if (i16 == 0 && i17 == 0) {
                    Bundle bundle = ((nq2.d) n1Var).f313335d;
                    JSONObject jSONObject4 = new JSONObject();
                    for (String str2 : bundle.keySet()) {
                        try {
                            jSONObject4.put(str2, bundle.get(str2));
                        } catch (JSONException unused2) {
                        }
                    }
                    try {
                        jSONObject4.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                        jSONObject4.put(StateEvent.Name.ERROR_CODE, i17);
                        jSONObject4.put("err_msg", str);
                    } catch (JSONException unused3) {
                    }
                    m2.j("MicroMsg.FaceFlashManagerData", "[cgi-ret]retContent:%s", jSONObject4);
                    HashMap<String, String> map3 = new HashMap<>();
                    map3.put("response", jSONObject4.toString());
                    this.f282115d.onNetworkResponseEvent(map3, null);
                    return;
                }
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                jSONObject5.put(StateEvent.Name.ERROR_CODE, i17);
                jSONObject5.put("err_type", 3);
                jSONObject5.put("err_code", i17);
                jSONObject5.put("err_retry", true);
                jSONObject5.put("err_msg", is4.a.r(this.f282123o, R.string.jio));
            } else {
                if (n1Var instanceof jz1.q) {
                    m2.j("MicroMsg.FaceFlashManagerData", "[cgi-ret]NetSceneFacePicThirdVerifyFace errType:%s errCode:%s errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                    lq2.c.k("rspVerify", Integer.valueOf(i17));
                    lq2.c.b().f53396i = i17;
                    lq2.c.b().f53410w = System.currentTimeMillis();
                    JSONObject jSONObject6 = new JSONObject();
                    try {
                        jSONObject6.put("err_type", i16);
                        jSONObject6.put("err_code", i17);
                        jSONObject6.put("err_tip", ((jz1.q) n1Var).f284869g);
                        jSONObject6.put("verify_result", ((jz1.q) n1Var).f284868f);
                        jSONObject6.put("err_retry", ((jz1.c) n1Var).f());
                        if (i16 == 0 && i17 == 0) {
                            jSONObject6.put("err_msg", str);
                            jSONObject6.put("key_app_id", this.f282118g);
                            jSONObject6.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                            jSONObject6.put(StateEvent.Name.ERROR_CODE, i17);
                            jSONObject6.put("err_msg", str);
                            if (this.D == 1) {
                                jSONObject6.put("selfHandle", true);
                            }
                            lq2.b.c(e());
                        } else {
                            lq2.c.b().B = 4;
                            jSONObject6.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                            jSONObject6.put(StateEvent.Name.ERROR_CODE, i17);
                            jSONObject6.put("err_msg", is4.a.r(this.f282123o, R.string.g6w));
                            jSONObject6.put("err_feedback", this.f282122n);
                            jSONObject6.put("err_msg", str);
                            lq2.b.a(e());
                        }
                    } catch (JSONException unused4) {
                    }
                    m2.j("MicroMsg.FaceFlashManagerData", "[cgi-ret]retContent:%s", jSONObject6);
                    HashMap<String, String> map4 = new HashMap<>();
                    map4.put("response", jSONObject6.toString());
                    this.f282115d.onNetworkResponseEvent(map4, null);
                    return;
                }
                if (!(n1Var instanceof jz1.c)) {
                    return;
                }
                lq2.c.b().f53410w = System.currentTimeMillis();
                lq2.c.k("rspVerify", Integer.valueOf(i17));
                lq2.c.b().f53396i = i17;
                JSONObject jSONObject7 = new JSONObject();
                new Bundle().putString(this.f282127s.b(), ((jz1.c) n1Var).p());
                jSONObject7.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                jSONObject7.put(StateEvent.Name.ERROR_CODE, i17);
                jSONObject7.put("err_type", 2);
                jSONObject7.put("err_code", i17);
                jSONObject7.put("err_msg", str);
                jSONObject7.put("err_retry", ((jz1.c) n1Var).f());
                m2.j("MicroMsg.FaceFlashManagerData", "[cgi-ret]retContent:%s", jSONObject7);
                HashMap<String, String> map5 = new HashMap<>();
                map5.put("response", jSONObject7.toString());
                this.f282115d.onNetworkResponseEvent(map5, null);
            }
        } catch (JSONException unused5) {
        }
    }

    @Override // jq2.t
    public void release() {
        d();
        l();
        j1.d().s(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION, this);
        j1.d().s(this.f282127s.getType(), this);
        j1.d().s(733, this);
        ru0.e eVar = this.f282133y;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f282134z);
        }
    }

    @Override // jq2.t
    public void reset() {
        FaceFlashLogOpenStruct faceFlashLogOpenStructB = lq2.c.b();
        faceFlashLogOpenStructB.f53413z = faceFlashLogOpenStructB.b("AppId", this.f282118g, true);
        d();
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
