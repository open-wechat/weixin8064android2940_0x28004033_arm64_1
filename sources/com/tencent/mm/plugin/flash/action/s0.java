package com.tencent.mm.plugin.flash.action;

import android.app.Activity;
import android.content.Intent;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.TextView;
import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.common.StringCode;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import com.tenpay.ndk.WxSmCryptoUtil;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.l3;
import rg0.j1;
import wq4.eh;
import wq4.f63;
import wq4.j63;

/* loaded from: classes13.dex */
public class s0 extends jq2.e {
    public String E;
    public String F;
    public String H;
    public String I;

    /* renamed from: J */
    public float f128983J;
    public String K;
    public de5.b Q;
    public de5.b R;
    public rz1.v T;
    public String G = "";
    public boolean L = false;
    public int M = 0;
    public long N = 0;
    public boolean P = false;
    public String S = "";

    @Override // jq2.e, dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws JSONException {
        m2.j("MicroMsg.FaceFlashActionReflectManager", " cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s] ", str, Integer.valueOf(i16), fVar, gVar);
        int i17 = gVar == null ? -1 : gVar.field_retCode;
        lq2.c.k("rspCdn", Integer.valueOf(i17));
        lq2.c.c().f53419i = i17;
        lq2.c.c().f53421k = System.currentTimeMillis() - this.f282130v;
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "cdnCallback upload video done. now upload", null);
            qz1.c cVar = new qz1.c(this.H, this.I, this.f128983J, gVar.field_fileId, gVar.field_aesKey, this.f282116e, this.K, this.E, null, this.L, 2, this.f282117f, this.B, this.A, this.T);
            j1.d().a(2726, this);
            j1.d().g(cVar);
            lq2.c.j("reqVerify");
            lq2.c.c().f53422l = System.currentTimeMillis() - this.N;
        } else if (i16 != 0 || gVar != null) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "cdnCallback sceneResult.field_retCode != 0", null);
            lq2.c.c().f53429s = 5;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 90020);
                String strR = is4.a.r(this.f282123o, R.string.msg_net_error);
                jSONObject.put("err_feedback", this.f282122n);
                jSONObject.put("err_msg", strR);
            } catch (JSONException e16) {
                m2.e("MicroMsg.FaceFlashActionReflectManager", "cdn callback error:%s", e16.getMessage());
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("response", jSONObject.toString());
            this.f282115d.onNetworkResponseEvent(map, null);
            return 0;
        }
        return 0;
    }

    @Override // jq2.e, jq2.t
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
                m2.j("MicroMsg.FaceFlashActionReflectManager", "updateTipText tip failed : %s", str);
                return;
            }
            String strC = mq2.a.c(textView.getContext(), str);
            m2.j("MicroMsg.FaceFlashActionReflectManager", "updateTipText tip succ :%s\uff0c res:%s", strC, str);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            textView.setText(strC);
        } catch (Exception e16) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "updateTipText\uff1a%s", e16.getMessage());
        }
    }

    @Override // jq2.e, jq2.t
    public void b(TextView textView) {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "init prepareVerifyTip:%s", this.f282129u);
        textView.setText(this.f282129u);
    }

    @Override // jq2.e, jq2.t
    public void c(Intent intent, Activity activity) {
        super.c(intent, activity);
        this.f282116e = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.E = intent.getStringExtra("package");
        this.F = intent.getStringExtra("packageSign");
        this.L = intent.getBooleanExtra("needContract", false);
        this.G = intent.getStringExtra("otherVerifyTitle");
        this.C = intent.getBooleanExtra("useHttp", false);
        m2.j("MicroMsg.FaceFlashActionReflectManager", "[%s]init data, packageName:%s scene\uff1a%s,packageSign:%s needSignContract:%s otherVerifyTitle:%s useHttp:%s", s0.class.getSimpleName(), Integer.valueOf(this.f282116e), this.E, this.F, Boolean.valueOf(this.L), this.G, Boolean.valueOf(this.C));
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_paysec_spam_report, false)) {
            rz1.v vVar = new rz1.v();
            this.T = vVar;
            vVar.a();
        }
    }

    @Override // jq2.e
    public int e() {
        return 18;
    }

    @Override // jq2.e
    public int g() {
        return 3;
    }

    @Override // jq2.e
    public void j(String str) {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "initPrepareTip :%s", str);
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length > 1) {
            this.P = true;
        } else {
            this.P = false;
        }
        String str2 = strArrSplit[0];
        if (str2.equals("1")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_blink);
            return;
        }
        if (str2.equals("2")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_open_mouth);
            return;
        }
        if (str2.equals("3")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_nod_head);
        } else if (str2.equals("4")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_shake_head);
        } else if (str2.equals("5")) {
            this.f282129u = is4.a.r(this.f282123o, R.string.fl_act_silence);
        }
    }

    @Override // jq2.e, jq2.t
    public void onNetworkRequestEvent(String str, String str2, HashMap map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) throws JSONException {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "onNetworkRequestEvent  url:%s requestContent:%s requestHeaders:%s", str, str2, map);
        this.f282115d = iYtSDKKitNetResponseParser;
        if (!str.contains("wechat_face_config")) {
            if (str.contains("wechat_face_verify")) {
                try {
                    l();
                    lq2.b.e(18);
                    if (this.C) {
                        s(str2);
                    } else {
                        k(str2);
                    }
                    return;
                } catch (Exception e16) {
                    m2.e("MicroMsg.FaceFlashActionReflectManager", "action parse verify body error:%s", e16.getMessage());
                    return;
                }
            }
            return;
        }
        lq2.c.j("reqCfg");
        i();
        lq2.b.d(18);
        lq2.c.m(2);
        try {
            String string = new JSONObject(str2).getString("select_data");
            this.f282120i = string;
            m2.j("MicroMsg.FaceFlashActionReflectManager", "requestFlashConfig getConfig selectData:%s", string);
        } catch (JSONException e17) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "requestFlashConfig reflect get yt config data error : %s", e17.getMessage());
        }
        if (!this.C) {
            qz1.a aVar = new qz1.a(this.f282116e, this.E, this.F, 2, this.f282120i.getBytes());
            j1.d().a(2696, this);
            j1.d().g(aVar);
            return;
        }
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        cronetRequestParams.taskType = 1;
        cronetRequestParams.url = "https://payapp.wechatpay.cn/faceplat/getfacecheckaction";
        cronetRequestParams.method = "POST";
        HashMap map2 = new HashMap();
        map2.put("user-agent", zc1.o0.a(a3.f181960a, "", (zc1.n0) uc.f.a(zc1.n0.class)));
        map2.put("Accept-Encoding", "gzip,compress,br,deflate");
        map2.put("charset", ProtocolPackage.ServerEncoding);
        cronetRequestParams.makeRequestHeader(map2);
        HashMap map3 = new HashMap();
        map3.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f282116e));
        map3.put("package", this.E);
        map3.put(TPReportKeys.LiveExKeys.LIVE_EX_LIVE_TYPE, 2);
        try {
            map3.put("select_data", new String(this.f282120i.getBytes(), StandardCharsets.UTF_8));
        } catch (Exception unused) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http select_data JSON error!", null);
        }
        cronetRequestParams.bodyData = new JSONObject(map3).toString().getBytes();
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams, new l0(this));
        this.R = new n0(this, cronetHttpsCreateResultStartCronetHttpTask);
        if (cronetHttpsCreateResultStartCronetHttpTask == null) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http request, CronetHttpsCreateResult is null!", null);
            r(90036, is4.a.r(this.f282123o, R.string.net_fetch_failed), "cgi failed");
        } else if (cronetHttpsCreateResultStartCronetHttpTask.createRet != 0) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http request, CronetLogic startCronetHttpTask fail!", null);
            r(90036, is4.a.r(this.f282123o, R.string.net_fetch_failed), "cgi failed");
        } else {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http request, CronetLogic startCronetHttpTask success!", null);
            ((rd5.t0) rd5.t0.f344539d).j(this.R, 6000L);
        }
    }

    @Override // jq2.e, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "onSceneEnd\uff1aerrType %s\uff0cerrCode %s \uff0cerrMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!(n1Var instanceof qz1.a)) {
            if (n1Var instanceof qz1.c) {
                j1.d().s(2726, this);
                j63 j63Var = ((qz1.c) n1Var).f341184g;
                m2.j("MicroMsg.FaceFlashActionReflectManager", "scene is getFaceCheckResult\uff1aret_code: %s, ret_msg: %s serialId:%s retry:%s", Integer.valueOf(j63Var.f402115d), j63Var.f402116e, j63Var.f402119h, Integer.valueOf(j63Var.f402118g));
                String str2 = j63Var.f402119h;
                this.S = str2;
                q(i17, i16, j63Var.f402115d, j63Var.f402116e, j63Var.f402117f, str2, j63Var.f402118g);
                return;
            }
            return;
        }
        m2.j("MicroMsg.FaceFlashActionReflectManager", "scene is getFaceCheckActionerrType", null);
        j1.d().s(2696, this);
        lq2.c.k("rspCfg", Integer.valueOf(i17));
        qz1.a aVar = (qz1.a) n1Var;
        lq2.c.c().f53418h = i17;
        this.M++;
        this.N = System.currentTimeMillis();
        if (i16 != 0 || i17 != 0) {
            r(90036, is4.a.r(this.f282123o, R.string.net_fetch_failed), "cgi failed");
            return;
        }
        f63 f63Var = aVar.f341177f;
        m2.j("MicroMsg.FaceFlashActionReflectManager", "response.ret_code:%s\uff0cresponse.ret_msg\uff1a%s bio_id\uff1a%s\uff0cresponse.action_data:%s response.color_data:%s response.select_data:%s", Integer.valueOf(f63Var.f398820d), f63Var.f398821e, Long.valueOf(f63Var.f398829p), f63Var.f398823g, f63Var.f398827n, f63Var.f398828o);
        int i18 = f63Var.f398820d;
        if (i18 != 0) {
            r(i18, f63Var.f398821e, "response.ret_code != 0");
            return;
        }
        this.H = f63Var.f398822f;
        this.I = f63Var.f398823g;
        this.f128983J = f63Var.f398824h;
        this.K = f63Var.f398825i;
        this.f282117f = f63Var.f398829p;
        p(new String(f63Var.f398828o.f181696a), f63Var.f398823g, f63Var.f398827n);
    }

    public final void p(String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0);
            jSONObject.put("err_msg", "OK");
            jSONObject.put("type", 1);
            if (str != null) {
                try {
                    jSONObject.put("select_data", new JSONObject(str));
                } catch (Exception e16) {
                    m2.e("MicroMsg.FaceFlashActionReflectManager", "parse select_data fail:%s", e16.getMessage());
                }
            }
            if (!x8.K0(str2)) {
                j(str2);
                jSONObject.put("action_data", str2);
            }
            if (!x8.K0(str3)) {
                jSONObject.put("color_data", str3);
            }
        } catch (JSONException e17) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "reflect get config error:%s", e17.getMessage());
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("response", jSONObject.toString());
        this.f282115d.onNetworkResponseEvent(map, null);
        m2.j("MicroMsg.FaceFlashActionReflectManager", "[sdk-info] retMap:%s", map);
    }

    public final void q(int i16, int i17, int i18, String str, String str2, String str3, int i19) throws JSONException {
        lq2.c.k("rspVerify", Integer.valueOf(i18));
        lq2.c.c().f53420j = i18;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("countFace", this.M);
            jSONObject.put("err_code", i18);
            if (i17 == 0 && i16 == 0) {
                lq2.b.c(18);
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i18);
                jSONObject.put(StateEvent.Name.ERROR_CODE, i18);
                jSONObject.put("errormsg", str);
                jSONObject.put("err_msg", "ok");
                jSONObject.put("token", str2);
                jSONObject.put("serial_id", str3);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f282116e);
                if (i18 != 0) {
                    jSONObject.put("err_retry", i19);
                    jSONObject.put("err_tip", str);
                    jSONObject.put("err_msg", "fail");
                    jSONObject.put("otherVerifyTitle", this.G);
                }
            } else {
                lq2.b.a(18);
                lq2.c.c().f53429s = 4;
                jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i16);
                jSONObject.put(StateEvent.Name.ERROR_CODE, i16);
                jSONObject.put("errormsg", str);
                jSONObject.put("otherVerifyTitle", this.G);
                jSONObject.put("err_code", i16);
                jSONObject.put("err_retry", i19);
                jSONObject.put("err_msg", "fail");
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "NetSceneGetFaceCheckResult parse fail :%s", e16.getMessage());
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("response", jSONObject.toString());
        this.f282115d.onNetworkResponseEvent(map, null);
    }

    public final void r(int i16, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            lq2.c.c().f53429s = 3;
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i16);
            jSONObject.put("err_code", i16);
            jSONObject.put("err_msg", str);
            jSONObject.put("err_feedback", this.f282122n);
            jSONObject.put("otherVerifyTitle", this.G);
        } catch (JSONException e16) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "packageErrorResult error:%s", e16.getMessage());
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("response", jSONObject.toString());
        this.f282115d.onNetworkResponseEvent(map, null);
        m2.e("MicroMsg.FaceFlashActionReflectManager", "packageErrorResult get mBioId failed\uff1a%s", str2);
    }

    @Override // jq2.e, jq2.t
    public void release() {
        super.release();
        j1.d().s(2696, this);
        j1.d().s(2726, this);
        rz1.v vVar = this.T;
        if (vVar != null) {
            SensorManager sensorManager = vVar.f351131d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(vVar);
            }
            this.T = null;
        }
    }

    public final void s(String str) throws JSONException {
        CronetLogic.CronetRequestParams cronetRequestParams = new CronetLogic.CronetRequestParams();
        int i16 = 1;
        cronetRequestParams.taskType = 1;
        cronetRequestParams.url = "https://payapp.wechatpay.cn/faceplat/getfacecheckresult";
        cronetRequestParams.method = "POST";
        HashMap map = new HashMap();
        map.put("user-agent", zc1.o0.a(a3.f181960a, "", (zc1.n0) uc.f.a(zc1.n0.class)));
        map.put("Accept-Encoding", "gzip,compress,br,deflate");
        map.put("charset", ProtocolPackage.ServerEncoding);
        cronetRequestParams.makeRequestHeader(map);
        HashMap map2 = new HashMap();
        map2.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f282116e));
        map2.put("package", this.E);
        map2.put(TPReportKeys.LiveExKeys.LIVE_EX_LIVE_TYPE, 2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_vpn", ((l3) ((qb0.e0) bv4.n0.c(qb0.e0.class))).da());
            jSONObject.put("is_adb_enable", vn.w0.a() ? 1 : 0);
            jSONObject.put("is_development_setting_enable", vn.w0.b() ? 1 : 0);
            jSONObject.put("is_voip", ((l3) ((qb0.e0) bv4.n0.c(qb0.e0.class))).fa() ? 1 : 0);
            if (!((l3) ((qb0.e0) bv4.n0.c(qb0.e0.class))).aa()) {
                i16 = 0;
            }
            jSONObject.put("is_screenshare", i16);
            jSONObject.put("oaid", vn.w0.n());
            jSONObject.put("screenbrightness", ((l3) ((qb0.e0) bv4.n0.c(qb0.e0.class))).ga());
            jSONObject.put("deviceuuid", vn.w0.k());
            jSONObject.put("client_secinfo", rz1.b.f351066a.b());
            map2.put("sec_report", jSONObject);
            JSONObject jSONObject2 = new JSONObject(str);
            eh ehVar = new eh();
            byte[] bArrA = jq2.s.a(String.valueOf(this.f282117f), jq2.s.e(String.valueOf(this.f282117f), this.f282118g, "", "", 3, jSONObject2).toString());
            ehVar.f398196e = com.tencent.mm.protobuf.g.b(bArrA);
            ehVar.f398195d = com.tencent.mm.protobuf.g.b(jq2.s.b(String.valueOf(this.f282117f), bArrA));
            map2.put("face_data", Base64.encodeToString(WxSmCryptoUtil.getInstance().sm2Encrypt(ehVar.toByteArray(), x8.h("0479ad513f73e3d5b295e039835ffc37269b31349427b258b5d8a770845fb048f878a78b3b8e81e7bd769a6c4d677817f4b916f8152995771641168a13df496507")), 2));
        } catch (Exception unused) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http, face_data JSON error!", null);
        }
        map2.put("bio_id", Long.valueOf(this.f282117f));
        cronetRequestParams.bodyData = new JSONObject(map2).toString().getBytes();
        CronetLogic.CronetHttpsCreateResult cronetHttpsCreateResultStartCronetHttpTask = CronetLogic.startCronetHttpTask(cronetRequestParams, new p0(this));
        this.Q = new r0(this, cronetHttpsCreateResultStartCronetHttpTask);
        if (cronetHttpsCreateResultStartCronetHttpTask == null) {
            m2.e("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http request, CronetHttpsCreateResult is null!", null);
            r(90007, is4.a.r(this.f282123o, R.string.msg_inner_error), "cgi failed");
        } else if (cronetHttpsCreateResultStartCronetHttpTask.createRet != 0) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http request, CronetLogic startCronetHttpTask fail!", null);
            r(90007, is4.a.r(this.f282123o, R.string.msg_inner_error), "cgi failed");
        } else {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http request, CronetLogic startCronetHttpTask success!", null);
            ((rd5.t0) rd5.t0.f344539d).j(this.Q, 6000L);
        }
    }
}
