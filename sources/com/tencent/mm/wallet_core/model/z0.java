package com.tencent.mm.wallet_core.model;

import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.ClientCellInfoReportStruct;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import tq4.og;
import wq4.nh5;

/* loaded from: classes10.dex */
public abstract class z0 extends d1 {
    protected static final int ERR_RETCODE_JSON_RESOLVE_ERROR = -10089;
    private static final int ERR_RETCODE_NO_JSON = -10088;
    private static final String PAY_END = "1";
    private static final String TAG = "MicroMsg.NetScenePayBase";
    protected com.tencent.mm.modelbase.u0 callback;
    private String errDialogCancelText;
    private String errDialogOkText;
    protected String error_detail_url;
    private p0 jumpRemind;

    /* renamed from: rr */
    protected com.tencent.mm.modelbase.o f200683rr;
    protected int SVR_ERR_TYPE = 0;
    protected int SVR_ERR_CODE = 0;
    private String payFlag = "";
    private String payAppUrl = "";
    private String wappay_jumped_url = "";
    protected boolean isChildConsume = false;
    public int is_gen_cert = 0;
    public String crt_token = "";
    public int is_hint_cert = 0;
    public String crt_wording = "";
    public int is_ignore_cert = 0;
    public boolean hasRevServerRep = false;
    private Map<String, String> _request = new HashMap();
    private boolean hasProcessWalletError = false;

    public static void getRetModel(int i16, int i17, String str, o oVar) {
        if (i16 == 0 && i17 == 0) {
            return;
        }
        m2.s(TAG, "hy: resolve system error.", null);
        Map mapC = da.c(str, "e", null);
        if (mapC != null) {
            oVar.f200597c = (String) mapC.get(".e.Content");
            return;
        }
        if (i17 == -1 || i17 == -500) {
            m2.s(TAG, "hy: network error", null);
            oVar.f200597c = a3.f181960a.getString(R.string.krl);
        } else {
            m2.s(TAG, "hy: unknown system error", null);
            oVar.f200597c = a3.f181960a.getString(R.string.kkk);
        }
    }

    public void addRequestData(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.remove("uin");
        if (this._request == null) {
            this._request = new HashMap();
        }
        Map<String, String> map2 = this._request;
        if (map2 != null) {
            map2.remove("uin");
        }
        for (Object obj : map.keySet().toArray()) {
            String str = map.get(obj);
            if (this._request.containsKey(obj)) {
                this._request.remove(obj);
            }
            this._request.put((String) obj, str);
        }
        setRequestData(this._request);
    }

    public boolean callbackUIWhenWalletError() {
        return false;
    }

    public boolean checkRecSrvResp() {
        return this.hasRevServerRep;
    }

    public abstract void configRequest(boolean z16, boolean z17);

    @Override // com.tencent.mm.wallet_core.model.d1
    public int getCgicmdForKV() {
        return getPayCgicmd();
    }

    public com.tencent.mm.modelbase.o getCommReqResp() {
        return this.f200683rr;
    }

    public abstract String getEncryptUrl(String str);

    public String getErrDetailUrl() {
        return this.error_detail_url;
    }

    public String getErrDialogCancelBtnText() {
        return !x8.K0(this.errDialogCancelText) ? this.errDialogCancelText : a3.f181960a.getString(R.string.x1);
    }

    public String getErrDialogOkBtnText() {
        return !x8.K0(this.errDialogOkText) ? this.errDialogOkText : a3.f181960a.getString(R.string.klh);
    }

    public p0 getJumpRemind() {
        return this.jumpRemind;
    }

    public abstract int getPayCgicmd();

    public abstract e1 getRetModel(com.tencent.mm.modelbase.o oVar);

    public String getReturnUrl() {
        return this.payAppUrl;
    }

    public String getToken() {
        return null;
    }

    public String getWappayJumpUrl() {
        return this.wappay_jumped_url;
    }

    public boolean hasProcessWalletError() {
        return this.hasProcessWalletError;
    }

    public boolean isBlock() {
        return true;
    }

    public boolean isJumpRemind() {
        return this.jumpRemind != null;
    }

    public boolean isPayEnd() {
        String str = this.payFlag;
        if (str == null) {
            return false;
        }
        return "1".equals(str.trim());
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d7  */
    @Override // com.tencent.mm.wallet_core.model.d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r30, int r31, int r32, java.lang.String r33, com.tencent.mm.network.v0 r34, byte[] r35, long r36) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.wallet_core.model.z0.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[], long):void");
    }

    public abstract void onGYNetEnd(int i16, String str, JSONObject jSONObject);

    public void onGYNetEnd2(o oVar, JSONObject jSONObject) {
    }

    public void onRawGYNetEnd(o oVar, JSONObject jSONObject) {
        onGYNetEnd(oVar.f200596b, oVar.f200597c, jSONObject);
    }

    public void onRawGYNetEnd2(o oVar, JSONObject jSONObject) {
        onGYNetEnd2(oVar, jSONObject);
    }

    public String parseErrDialogCancelBtnText(JSONObject jSONObject) {
        return null;
    }

    public String parseErrDialogOkBtnText(JSONObject jSONObject) {
        return null;
    }

    public abstract void putToReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var);

    public void putToRequest(StringBuilder sb6, String str) {
        sb6.append(str);
    }

    public abstract void putToWXReqText(com.tencent.mm.modelbase.o oVar, nh5 nh5Var);

    public void reportCellInfo(int i16, int i17) {
        String strSubstring;
        String strSubstring2;
        String strSubstring3;
        String strSubstring4;
        String strSubstring5;
        try {
            if (i16 == 0) {
                m2.e(TAG, "errType is OK, reportCellInfo do nothing", null);
                return;
            }
            if (!rf4.g0.f()) {
                m2.e(TAG, "shouldReportCellInfo is false, reportCellInfo do nothing", null);
                return;
            }
            wq4.r1 r1VarB = rf4.g0.b();
            if (r1VarB == null || x8.K0(r1VarB.f408635o) || x8.K0(r1VarB.f408636p)) {
                return;
            }
            int payCgicmd = getPayCgicmd();
            String str = r1VarB.f408635o;
            String str2 = r1VarB.f408634n;
            String str3 = r1VarB.f408636p;
            if (x8.K0(str3)) {
                return;
            }
            int length = str3.length();
            if (length <= 5000) {
                if (length > 4000) {
                    strSubstring = str3.substring(0, 1000);
                    strSubstring4 = str3.substring(1000, 2000);
                    strSubstring5 = str3.substring(2000, 3000);
                    strSubstring3 = str3.substring(3000, 4000);
                    strSubstring2 = str3.substring(4000, length);
                } else if (length > 3000) {
                    strSubstring = str3.substring(0, 1000);
                    strSubstring4 = str3.substring(1000, 2000);
                    strSubstring5 = str3.substring(2000, 3000);
                    strSubstring3 = str3.substring(3000, length);
                    strSubstring2 = "";
                } else if (length > 2000) {
                    strSubstring = str3.substring(0, 1000);
                    strSubstring4 = str3.substring(1000, 2000);
                    strSubstring5 = str3.substring(2000, length);
                    strSubstring2 = "";
                    strSubstring3 = strSubstring2;
                } else if (length > 1000) {
                    strSubstring = str3.substring(0, 1000);
                    strSubstring4 = str3.substring(1000, length);
                    strSubstring2 = "";
                    strSubstring3 = strSubstring2;
                    strSubstring5 = strSubstring3;
                } else {
                    if (length > 0) {
                        strSubstring = str3.substring(0, length);
                        strSubstring2 = "";
                        strSubstring3 = strSubstring2;
                    }
                    strSubstring5 = strSubstring3;
                    strSubstring4 = strSubstring5;
                }
                m2.e(TAG, "reportCellInfo do report", null);
                ClientCellInfoReportStruct clientCellInfoReportStruct = new ClientCellInfoReportStruct();
                clientCellInfoReportStruct.f52960d = payCgicmd;
                clientCellInfoReportStruct.f52961e = i16;
                clientCellInfoReportStruct.f52962f = i17;
                clientCellInfoReportStruct.f52963g = clientCellInfoReportStruct.b("EncryptKey", str, true);
                clientCellInfoReportStruct.f52964h = clientCellInfoReportStruct.b("EncryptUserinfo", str2, true);
                clientCellInfoReportStruct.f52965i = clientCellInfoReportStruct.b("EncryptCellinfoLength", "" + length, true);
                clientCellInfoReportStruct.f52966j = clientCellInfoReportStruct.b("EncryptCellinfo_01", strSubstring, true);
                clientCellInfoReportStruct.f52967k = clientCellInfoReportStruct.b("EncryptCellinfo_02", strSubstring4, true);
                clientCellInfoReportStruct.f52968l = clientCellInfoReportStruct.b("EncryptCellinfo_03", strSubstring5, true);
                clientCellInfoReportStruct.f52969m = clientCellInfoReportStruct.b("EncryptCellinfo_04", strSubstring3, true);
                clientCellInfoReportStruct.f52970n = clientCellInfoReportStruct.b("EncryptCellinfo_05", strSubstring2, true);
                clientCellInfoReportStruct.k();
            }
            m2.e(TAG, "reportCellInfo. cell info is too long to report", null);
            strSubstring2 = "";
            strSubstring = strSubstring2;
            strSubstring3 = strSubstring;
            strSubstring5 = strSubstring3;
            strSubstring4 = strSubstring5;
            m2.e(TAG, "reportCellInfo do report", null);
            ClientCellInfoReportStruct clientCellInfoReportStruct2 = new ClientCellInfoReportStruct();
            clientCellInfoReportStruct2.f52960d = payCgicmd;
            clientCellInfoReportStruct2.f52961e = i16;
            clientCellInfoReportStruct2.f52962f = i17;
            clientCellInfoReportStruct2.f52963g = clientCellInfoReportStruct2.b("EncryptKey", str, true);
            clientCellInfoReportStruct2.f52964h = clientCellInfoReportStruct2.b("EncryptUserinfo", str2, true);
            clientCellInfoReportStruct2.f52965i = clientCellInfoReportStruct2.b("EncryptCellinfoLength", "" + length, true);
            clientCellInfoReportStruct2.f52966j = clientCellInfoReportStruct2.b("EncryptCellinfo_01", strSubstring, true);
            clientCellInfoReportStruct2.f52967k = clientCellInfoReportStruct2.b("EncryptCellinfo_02", strSubstring4, true);
            clientCellInfoReportStruct2.f52968l = clientCellInfoReportStruct2.b("EncryptCellinfo_03", strSubstring5, true);
            clientCellInfoReportStruct2.f52969m = clientCellInfoReportStruct2.b("EncryptCellinfo_04", strSubstring3, true);
            clientCellInfoReportStruct2.f52970n = clientCellInfoReportStruct2.b("EncryptCellinfo_05", strSubstring2, true);
            clientCellInfoReportStruct2.k();
        } catch (Exception e16) {
            m2.e(TAG, "reportCellInfo error. %s", e16.getMessage());
        }
    }

    public boolean resend() {
        reset();
        return false;
    }

    public void setCommReqResp(com.tencent.mm.modelbase.o oVar) {
        this.f200683rr = oVar;
    }

    public void setHasProcessWalletError(boolean z16) {
        this.hasProcessWalletError = z16;
    }

    public void setPayInfo(PayInfo payInfo, Map<String, String> map, Map<String, String> map2) {
        setPayInfo(payInfo, map, map2, false);
    }

    public void setRequestData(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.remove("uin");
        if (!mq4.x.c()) {
            map.put("jsapi_reqkey", mq4.x.f306284a);
        }
        this._request = map;
        configRequest(true, true);
        String str = map.get("req_key");
        og reqObj = getCommReqResp().getReqObj();
        com.tencent.mm.wallet_core.ui.r1.L(str);
        int i16 = 0;
        reqObj.setRouteInfo(0);
        Object[] array = map.keySet().toArray();
        Arrays.sort(array);
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = false;
        while (true) {
            if (i16 >= array.length) {
                break;
            }
            Object obj = array[i16];
            String str2 = map.get(obj);
            if (!x8.K0(str2)) {
                if (z16) {
                    sb6.append("&");
                }
                sb6.append(obj);
                sb6.append("=");
                putToRequest(sb6, str2);
                z16 = true;
            }
            i16++;
        }
        if (vs4.c.a()) {
            m2.j(TAG, "RQ: Cmd : " + getPayCgicmd() + ", req = " + sb6.toString() + " " + toString() + " " + c4.b(true), null);
        } else {
            m2.j(TAG, "RQ: Cmd : " + getPayCgicmd() + ", req = " + sb6.toString() + " " + toString(), null);
        }
        String encryptUrl = getEncryptUrl(sb6.toString());
        sb6.append(z16 ? "&" : "");
        sb6.append("WCPaySign");
        sb6.append("=");
        sb6.append(encryptUrl);
        byte[] bytes = sb6.toString().getBytes();
        nh5 nh5Var = new nh5();
        nh5Var.d(bytes);
        putToReqText(this.f200683rr, nh5Var);
        m2.j(TAG, "setRequestData getPayCgicmd: %s type: %s this: %s cgi %s ", Integer.valueOf(getPayCgicmd()), Integer.valueOf(getType()), toString(), this.f200683rr.f66622c);
    }

    public void setWXRequestData(Map<String, String> map) {
        configRequest(false, false);
        if (map != null) {
            wq4.r1 r1VarB = rf4.g0.b();
            if (r1VarB != null) {
                m2.j(TAG, "location found", null);
                map.put("province", r1VarB.f408627d);
                if (!map.containsKey("city")) {
                    map.put("city", r1VarB.f408628e);
                }
                map.put("location_timestamp", r1VarB.f408631h + "");
                map.put("encrypt_key", r1VarB.f408635o + "");
                map.put("encrypt_userinfo", r1VarB.f408634n + "");
                if (rf4.g0.f()) {
                    map.put("encrypt_cellinfo", r1VarB.f408636p + "");
                }
            }
            Object[] array = map.keySet().toArray();
            Arrays.sort(array);
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = false;
            for (Object obj : array) {
                String str = map.get(obj);
                if (!x8.K0(str)) {
                    if (z16) {
                        sb6.append("&");
                    }
                    sb6.append(obj);
                    sb6.append("=");
                    sb6.append(str);
                    z16 = true;
                }
            }
            if (vs4.c.a()) {
                getPayCgicmd();
            }
            byte[] bytes = sb6.toString().getBytes();
            nh5 nh5Var = new nh5();
            nh5Var.d(bytes);
            putToWXReqText(this.f200683rr, nh5Var);
        }
    }

    public boolean shouldResolveJsonWhenError() {
        return false;
    }

    public void setPayInfo(PayInfo payInfo, Map<String, String> map, Map<String, String> map2, boolean z16) {
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (payInfo == null) {
            m2.e(TAG, "Cmd : " + getPayCgicmd() + ", payInfo is null", null);
            map2.put("devicename", vn.w0.m());
            setWXRequestData(map2);
            return;
        }
        map.put("req_key", payInfo.f181654m);
        map.put("partner_id", payInfo.f181658q);
        map.put("pay_sign", payInfo.f181659r);
        if (payInfo.H > -1) {
            map.put("auto_deduct_flag", payInfo.H + "");
        }
        if (payInfo.f181649e > 0) {
            map.put("pay_scene", payInfo.f181649e + "");
        }
        if (payInfo.f181648d >= 0) {
            map.put("bindbankscene", payInfo.f181648d + "");
        }
        if (!x8.K0(payInfo.I)) {
            map.put("deduct_bank_type", payInfo.I);
        }
        if (!x8.K0(payInfo.f181647J)) {
            map.put("deduct_bind_serial", payInfo.f181647J);
        }
        if (z16) {
            map.put("use_touch", "0");
        } else {
            map.put("use_touch", "" + payInfo.f181665x);
        }
        map.put("fp_identify_num", "" + payInfo.D);
        if (!TextUtils.isEmpty(payInfo.A)) {
            map.put("encrypted_pay_info", URLEncoder.encode(payInfo.A));
        }
        if (!TextUtils.isEmpty(payInfo.B)) {
            map.put("encrypted_rsa_sign", URLEncoder.encode(payInfo.B));
        }
        map2.put("uuid", payInfo.f181655n);
        map2.put("appid", payInfo.f181656o);
        map2.put("appsource", payInfo.f181657p);
        map2.put("channel", payInfo.f181651g + "");
        map2.put("devicename", vn.w0.m());
        map2.put("soter_req", payInfo.G);
    }

    public static o getRetModel(int i16, int i17, String str, int i18, String str2, int i19, String str3, int i26, String str4) {
        o oVar = new o(i16, i17, str);
        if (i16 != 0 || i17 != 0) {
            getRetModel(i16, i17, str, oVar);
        } else if (i18 != 0) {
            m2.s(TAG, "hy: resolve busi error: plat ret is error", null);
            oVar.a(1000, i18, str2, 1);
        } else if (i19 != 0) {
            m2.s(TAG, "hy: resolve busi error: errType is error", null);
            oVar.a(1000, i19, str3, 2);
        } else if (i26 != 0) {
            m2.s(TAG, "hy: resolve busi error: retCode is error", null);
            if (i26 != ERR_RETCODE_JSON_RESOLVE_ERROR && i26 != ERR_RETCODE_NO_JSON) {
                oVar.a(1000, i26, str4, 2);
            } else {
                oVar.a(1000, 2, str4, 2);
            }
        } else {
            if (!x8.K0(str3)) {
                m2.j(TAG, "finModel.errMsg = biz_errMsg", null);
                oVar.f200597c = str3;
            }
            m2.j(TAG, "hy: all's OK", null);
        }
        return oVar;
    }
}
