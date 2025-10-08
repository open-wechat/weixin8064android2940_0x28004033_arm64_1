package com.tencent.mm.plugin.flash.action;

import com.tencent.mars.cdn.CronetLogic;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CronetLogic.CronetTaskResult f128969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f128970e;

    public o0(p0 p0Var, CronetLogic.CronetTaskResult cronetTaskResult) {
        this.f128970e = p0Var;
        this.f128969d = cronetTaskResult;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http response", null);
        p0 p0Var = this.f128970e;
        de5.b bVar = p0Var.f128974a.Q;
        if (bVar != null) {
            bVar.b();
        }
        CronetLogic.CronetTaskResult cronetTaskResult = this.f128969d;
        String dataString = cronetTaskResult.getDataString();
        if (cronetTaskResult.statusCode != 200 || cronetTaskResult.errorCode != 0) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http response, cgi failed!", null);
            s0 s0Var = p0Var.f128974a;
            s0Var.r(90036, is4.a.r(s0Var.f282123o, R.string.rst_failed), "GetFaceCheckResult use http cgi failed");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(dataString);
            int iOptInt = jSONObject.optInt("errcode");
            String strOptString = jSONObject.optString("msg");
            JSONObject jSONObject2 = jSONObject.getJSONObject("data");
            String strOptString2 = jSONObject2.optString("auth_token");
            int iOptInt2 = jSONObject2.optInt("retry");
            String strOptString3 = jSONObject2.optString("serial_id");
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http response, errCode: %s, erMsg: %s, auth_token: %s, retry: %s, serial_id: %s", Integer.valueOf(iOptInt), strOptString, strOptString2, Integer.valueOf(iOptInt2), strOptString3);
            p0Var.f128974a.q(cronetTaskResult.errorCode, 0, iOptInt, strOptString, strOptString2, strOptString3, iOptInt2);
        } catch (JSONException unused) {
            m2.j("MicroMsg.FaceFlashActionReflectManager", "GetFaceCheckResult use http response, parse response JSON error!", null);
        }
    }
}
