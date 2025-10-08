package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CronetLogic.CronetTaskResult f128959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l0 f128960e;

    public k0(l0 l0Var, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f128960e = l0Var;
        this.f128959d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http response!", null);
        l0 l0Var = this.f128960e;
        de5.b bVar = l0Var.f128962a.R;
        if (bVar != null) {
            bVar.b();
        }
        CronetLogic.CronetTaskResult cronetTaskResult = this.f128959d;
        lq2.c.k("rspCfg", Integer.valueOf(cronetTaskResult.errorCode));
        lq2.c.c().f53418h = cronetTaskResult.errorCode;
        s0 s0Var = l0Var.f128962a;
        s0Var.M++;
        s0Var.N = System.currentTimeMillis();
        if (cronetTaskResult.statusCode != 200 || cronetTaskResult.errorCode != 0) {
            s0 s0Var2 = l0Var.f128962a;
            s0Var2.r(90036, is4.a.r(s0Var2.f282123o, R.string.net_fetch_failed), "cgi failed");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(cronetTaskResult.getDataString());
            int iOptInt = jSONObject.optInt("errcode");
            String strOptString = jSONObject.optString("msg");
            if (iOptInt == 0) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                String strOptString2 = jSONObjectOptJSONObject.optString("action_data");
                String strOptString3 = jSONObjectOptJSONObject.optString("color_data");
                String strOptString4 = jSONObjectOptJSONObject.optString("select_data");
                int i16 = jSONObjectOptJSONObject.getInt("bio_id");
                m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http response. errCode: %s, errMsg: %s, action_data: %s, color_data: %s, select_data: %s, bio_id: %s", Integer.valueOf(iOptInt), strOptString, strOptString2, strOptString3, strOptString4, Integer.valueOf(i16));
                s0 s0Var3 = l0Var.f128962a;
                s0Var3.I = strOptString2;
                s0Var3.f282117f = i16;
                s0Var3.p(new String(strOptString4.getBytes()), strOptString2, strOptString3);
            } else {
                m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http response. errCode: %s, errMsg: %s", Integer.valueOf(iOptInt), strOptString);
                l0Var.f128962a.r(iOptInt, strOptString, "response.ret_code != 0");
            }
        } catch (JSONException unused) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckAction use http response. parse resposne JSON error", null);
            s0 s0Var4 = l0Var.f128962a;
            s0Var4.r(90036, is4.a.r(s0Var4.f282123o, R.string.net_fetch_failed), "cgi failed");
        }
    }
}
