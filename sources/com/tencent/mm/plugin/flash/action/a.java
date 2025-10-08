package com.tencent.mm.plugin.flash.action;

import android.app.Activity;
import android.content.Intent;
import android.hardware.SensorManager;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import com.tencent.youtu.sdkkitframework.framework.YtSDKKitFramework;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;
import wq4.f63;
import wq4.j63;

/* loaded from: classes13.dex */
public class a extends jq2.e {
    public String E;
    public String F;
    public byte[] H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f128916J;
    public float K;
    public String L;
    public final String N;
    public final String P;
    public String Q;
    public int R;
    public long S;
    public rz1.v T;
    public String G = "";
    public boolean M = false;

    public a() {
        StringBuilder sb6 = new StringBuilder();
        String str = com.tencent.mm.plugin.flash.r.f129052a;
        sb6.append(str);
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(".mp4");
        this.N = sb6.toString();
        this.P = str + SystemClock.elapsedRealtime() + "_encrypt";
        this.Q = "";
        this.R = 0;
        this.S = 0L;
    }

    @Override // jq2.e, dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        m2.j("MicroMsg.FaceFlashActionManager", "hy: sceneResult.field_retCode == 0 cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
        int i17 = gVar == null ? -1 : gVar.field_retCode;
        lq2.c.k("rspCdn", Integer.valueOf(i17));
        lq2.c.c().f53419i = i17;
        lq2.c.c().f53421k = System.currentTimeMillis() - this.f282130v;
        String str2 = this.P;
        if (gVar != null && gVar.field_retCode == 0) {
            m2.j("MicroMsg.FaceFlashActionManager", "hy: upload video done. now upload", null);
            w6.h(str2);
            lq2.c.j("reqVerify");
            qz1.c cVar = new qz1.c(this.I, this.f128916J, this.K, gVar.field_fileId, gVar.field_aesKey, this.f282116e, this.L, this.E, this.H, this.M, 1, 0L, this.B, this.A, this.T);
            j1.d().a(2726, this);
            j1.d().g(cVar);
            lq2.c.c().f53422l = System.currentTimeMillis() - this.S;
        } else {
            if (gVar != null) {
                m2.s("MicroMsg.FaceFlashActionManager", "hy: upload video cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                w6.h(str2);
                return 0;
            }
            if (i16 != 0) {
                m2.s("MicroMsg.FaceFlashActionManager", "hy: upload video start error!; cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", str, Integer.valueOf(i16), fVar, gVar);
                lq2.c.c().f53429s = 5;
            }
        }
        return 0;
    }

    @Override // jq2.e, jq2.t
    public void a(TextView textView, String str) {
        boolean z16;
        try {
            if (System.currentTimeMillis() - this.f282126r >= 1000) {
                this.f282126r = System.currentTimeMillis();
                z16 = true;
            } else {
                z16 = false;
            }
            if (z16) {
                String strC = mq2.a.c(textView.getContext(), str);
                m2.j("MicroMsg.FaceFlashActionManager", "updateTipText res:%s tip:%s", str, strC);
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                textView.setText(strC);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.FaceFlashManagerError", e16, "", new Object[0]);
        }
    }

    @Override // jq2.e, jq2.t
    public void b(TextView textView) {
        textView.setText(this.Q);
    }

    @Override // jq2.e, jq2.t
    public void c(Intent intent, Activity activity) {
        super.c(intent, activity);
        this.f282116e = intent.getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 0);
        this.E = intent.getStringExtra("package");
        this.F = intent.getStringExtra("packageSign");
        this.M = intent.getBooleanExtra("needContract", false);
        this.G = intent.getStringExtra("otherVerifyTitle");
        m2.j("MicroMsg.FaceFlashActionManager", "[%s]intent data, packageName:%s packageSign:%s needSignContract:%s otherVerifyTitle:%s", a.class.getSimpleName(), this.E, this.F, Boolean.valueOf(this.M), this.G);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zD = pp4.u.d(activity, "android.permission.ACCESS_FINE_LOCATION", false);
        if (zD) {
            if (this.f282133y == null) {
                ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
                this.f282133y = ru0.p.d();
            }
            if (this.f282134z == null) {
                this.f282134z = new jq2.d(this);
            }
            ((ru0.p) this.f282133y).j(this.f282134z, true, false, false);
            c1.e(22, 10);
        } else {
            m2.j("MicroMsg.FaceFlashManagerData", "startGetLocation checkLocation: %s and ignore", Boolean.valueOf(zD));
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_android_paysec_spam_report, false)) {
            rz1.v vVar = new rz1.v();
            this.T = vVar;
            vVar.a();
        }
    }

    @Override // jq2.e
    public int e() {
        return 16;
    }

    @Override // jq2.e, jq2.t
    public void onNetworkRequestEvent(String str, String str2, HashMap map, YtSDKKitFramework.IYtSDKKitNetResponseParser iYtSDKKitNetResponseParser) throws Throwable {
        String str3 = this.P;
        String str4 = this.N;
        m2.j("MicroMsg.FaceFlashActionManager", "onNetworkRequestEvent  url:%s requestContent:%s requestHeaders:%s", str, str2, map);
        this.f282115d = iYtSDKKitNetResponseParser;
        if (str.contains("wechat_face_config")) {
            lq2.c.j("reqCfg");
            i();
            lq2.b.d(16);
            qz1.a aVar = new qz1.a(this.f282116e, this.E, this.F);
            j1.d().a(2696, this);
            j1.d().g(aVar);
            return;
        }
        if (str.contains("wechat_face_verify")) {
            try {
                l();
                lq2.b.e(16);
                String strOptString = new JSONObject(str2).optString("action_video");
                w6.h(str4);
                w6.h(str3);
                w6.S(str4, Base64.decode(strOptString, 0));
                p(str4);
                q(this.I, str4, str3);
                w6.h(str4);
                o(str3);
            } catch (Exception e16) {
                m2.n("MicroMsg.FaceFlashManagerError", e16, "action parse verify body error!!!", new Object[0]);
            }
        }
    }

    @Override // jq2.e, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        int i18;
        m2.j("MicroMsg.FaceFlashActionManager", "onSceneEnd\uff1aerrType %s \uff0c errCode %s \uff0cerrMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!(n1Var instanceof qz1.a)) {
            if (n1Var instanceof qz1.c) {
                j1.d().s(2726, this);
                j63 j63Var = ((qz1.c) n1Var).f341184g;
                m2.j("MicroMsg.FaceFlashActionManager", "scene is getFaceCheckResult get face check result, ret_code: %s, ret_msg: %s serialId:%s retry:%s", Integer.valueOf(j63Var.f402115d), j63Var.f402116e, j63Var.f402119h, Integer.valueOf(j63Var.f402118g));
                lq2.c.k("rspVerify", Integer.valueOf(j63Var.f402115d));
                lq2.c.c().f53420j = j63Var.f402115d;
                HashMap<String, String> map = new HashMap<>();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("countFace", this.R);
                    jSONObject.put("err_code", j63Var.f402115d);
                    if (i16 == 0 && i17 == 0) {
                        lq2.b.c(16);
                        jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, j63Var.f402115d);
                        jSONObject.put(StateEvent.Name.ERROR_CODE, j63Var.f402115d);
                        jSONObject.put("errormsg", j63Var.f402116e);
                        jSONObject.put("err_msg", "ok");
                        jSONObject.put("token", j63Var.f402117f);
                        jSONObject.put("serial_id", j63Var.f402119h);
                        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f282116e);
                        if (j63Var.f402115d != 0) {
                            jSONObject.put("err_retry", j63Var.f402118g);
                            jSONObject.put("err_tip", j63Var.f402116e);
                            jSONObject.put("err_msg", "fail");
                            jSONObject.put("otherVerifyTitle", this.G);
                        }
                    } else {
                        lq2.c.c().f53429s = 4;
                        lq2.b.a(16);
                        jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i17);
                        jSONObject.put(StateEvent.Name.ERROR_CODE, i17);
                        jSONObject.put("errormsg", j63Var.f402116e);
                        jSONObject.put("otherVerifyTitle", this.G);
                        jSONObject.put("err_code", i17);
                        jSONObject.put("err_retry", j63Var.f402118g);
                        jSONObject.put("err_msg", "fail");
                    }
                } catch (JSONException unused) {
                }
                map.put("response", jSONObject.toString());
                this.f282115d.onNetworkResponseEvent(map, null);
                return;
            }
            return;
        }
        m2.j("MicroMsg.FaceFlashActionManager", "scene is getFaceCheckActionerrType", null);
        lq2.c.k("rspCfg", Integer.valueOf(i17));
        this.R++;
        j1.d().s(2696, this);
        qz1.a aVar = (qz1.a) n1Var;
        lq2.c.c().f53418h = i17;
        this.S = System.currentTimeMillis();
        if (i16 != 0 || i17 != 0) {
            lq2.c.c().f53429s = 3;
            r(i17, str, "get action data error 3");
            return;
        }
        f63 f63Var = aVar.f341177f;
        m2.j("MicroMsg.FaceFlashActionManager", "[cgi-ret]NetSceneGetFaceCheckAction, ret_code: %s, ret_msg: %s, action_data: %s, reduction_ratio: %s, take_message: %s", Integer.valueOf(f63Var.f398820d), f63Var.f398821e, f63Var.f398823g, Float.valueOf(f63Var.f398824h), f63Var.f398825i);
        int i19 = f63Var.f398820d;
        if (i19 != 0) {
            r(i19, f63Var.f398821e, "get action data error 2");
            return;
        }
        String str2 = f63Var.f398822f;
        this.I = str2;
        String str3 = f63Var.f398823g;
        this.f128916J = str3;
        float f16 = f63Var.f398824h;
        this.K = f16;
        this.L = f63Var.f398825i;
        m2.j("MicroMsg.FaceFlashActionManager", "[cgi-ret]NetSceneGetFaceCheckAction personId:%s actionData:%s reductionRatio:%s", str2, str3, Float.valueOf(f16));
        int iO = x8.O(this.f128916J, -1);
        if (iO == 1 || iO == 3) {
            m2.j("MicroMsg.FaceFlashActionManager", "user check blink eye", null);
            this.Q = is4.a.r(this.f282123o, R.string.c67);
            i18 = 1;
        } else if (iO != 5) {
            i18 = -1;
        } else {
            m2.j("MicroMsg.FaceFlashActionManager", "user check open month", null);
            this.Q = is4.a.r(this.f282123o, R.string.c68);
            i18 = 2;
        }
        if (i18 == -1) {
            r(-1, "", "get action data error 1");
            return;
        }
        String str4 = i18 + "";
        m2.j("MicroMsg.FaceFlashActionManager", "packageSuccessResult1", null);
        HashMap<String, String> map2 = new HashMap<>();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, 0);
            jSONObject2.put("errormsg", "OK");
            jSONObject2.put("type", 1);
            jSONObject2.put("action_data", str4);
            map2.put("response", jSONObject2.toString());
        } catch (JSONException unused2) {
        }
        this.f282115d.onNetworkResponseEvent(map2, null);
    }

    public final void p(String str) throws Throwable {
        String strQ = w6.q(str);
        m2.j("MicroMsg.FaceFlashActionManager", "MD5ForSignatureString\uff1a%s", strQ);
        byte[] bytes = strQ.getBytes();
        PByteArray pByteArray = new PByteArray();
        if (xc3.r.INSTANCE.A3(1, bytes, 0, bytes.length, pByteArray)) {
            this.H = pByteArray.value;
        } else {
            m2.j("MicroMsg.FaceFlashActionManager", "digitalSignature failed", null);
            this.H = bytes;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.lang.String r6, java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "AES"
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r7 = com.tencent.mm.vfs.z7.a(r7)
            r1.<init>(r7)
            com.tencent.mm.vfs.r6 r7 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r8 = com.tencent.mm.vfs.z7.a(r8)
            r7.<init>(r8)
            boolean r8 = r1.m()
            if (r8 == 0) goto Lbd
            boolean r8 = r1.x()
            if (r8 == 0) goto Lbd
            com.tencent.mm.vfs.r6 r8 = r7.r()
            boolean r8 = r8.m()
            if (r8 != 0) goto L31
            com.tencent.mm.vfs.r6 r8 = r7.r()
            r8.H()
        L31:
            r7.k()
            r8 = 0
            java.io.InputStream r1 = com.tencent.mm.vfs.w6.D(r1)     // Catch: java.lang.Throwable -> La0 java.lang.Exception -> La6
            java.io.OutputStream r7 = com.tencent.mm.vfs.w6.I(r7)     // Catch: java.lang.Throwable -> L96 java.lang.Exception -> L9b
            java.lang.String r2 = "UTF-8"
            byte[] r2 = r6.getBytes(r2)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            byte[] r2 = r3.getEncoded()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.SecretKeySpec r3 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            java.lang.String r0 = "AES/CBC/PKCS7Padding"
            javax.crypto.Cipher r0 = javax.crypto.Cipher.getInstance(r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.spec.IvParameterSpec r2 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r6 = 1
            r0.init(r6, r3, r2)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            javax.crypto.CipherInputStream r6 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r6.<init>(r1, r0)     // Catch: java.lang.Throwable -> L8c java.lang.Exception -> L91
            r8 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r8]     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
        L6d:
            int r0 = r6.read(r8)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            r2 = -1
            if (r0 == r2) goto L7c
            r2 = 0
            r7.write(r8, r2, r0)     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            r7.flush()     // Catch: java.lang.Exception -> L8a java.lang.Throwable -> Lac
            goto L6d
        L7c:
            if (r7 == 0) goto L81
            r7.close()
        L81:
            r6.close()
            if (r1 == 0) goto Lbd
            r1.close()
            goto Lbd
        L8a:
            r8 = move-exception
            goto Lab
        L8c:
            r6 = move-exception
            r4 = r8
            r8 = r6
            r6 = r4
            goto Lad
        L91:
            r6 = move-exception
            r4 = r8
            r8 = r6
            r6 = r4
            goto Lab
        L96:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            goto Lad
        L9b:
            r6 = move-exception
            r7 = r8
            r8 = r6
            r6 = r7
            goto Lab
        La0:
            r6 = move-exception
            r7 = r8
            r1 = r7
            r8 = r6
            r6 = r1
            goto Lad
        La6:
            r6 = move-exception
            r7 = r8
            r1 = r7
            r8 = r6
            r6 = r1
        Lab:
            throw r8     // Catch: java.lang.Throwable -> Lac
        Lac:
            r8 = move-exception
        Lad:
            if (r7 == 0) goto Lb2
            r7.close()
        Lb2:
            if (r6 == 0) goto Lb7
            r6.close()
        Lb7:
            if (r1 == 0) goto Lbc
            r1.close()
        Lbc:
            throw r8
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.flash.action.a.q(java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void r(int i16, String str, String str2) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_ERR_CODE, i16);
            jSONObject.put("errormsg", str);
            jSONObject.put("err_code", i16);
            jSONObject.put("err_feedback", this.f282122n);
            jSONObject.put("otherVerifyTitle", this.G);
        } catch (JSONException unused) {
        }
        map.put("response", jSONObject.toString());
        this.f282115d.onNetworkResponseEvent(map, null);
        m2.e("MicroMsg.FaceFlashManagerError", str2, null);
    }

    @Override // jq2.e, jq2.t
    public void release() {
        super.release();
        j1.d().s(2696, this);
        j1.d().s(2726, this);
        w6.h(this.N);
        w6.h(this.P);
        rz1.v vVar = this.T;
        if (vVar != null) {
            SensorManager sensorManager = vVar.f351131d;
            if (sensorManager != null) {
                sensorManager.unregisterListener(vVar);
            }
            this.T = null;
        }
    }
}
