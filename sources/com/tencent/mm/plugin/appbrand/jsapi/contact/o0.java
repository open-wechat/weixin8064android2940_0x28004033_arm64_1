package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class o0 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ p0 f75875d;

    public o0(p0 p0Var) {
        this.f75875d = p0Var;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws JSONException {
        if (i16 != 48) {
            return;
        }
        p0 p0Var = this.f75875d;
        if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
            p0Var.f75882g.C(p0Var.f75879d, p0Var.f75880e, p0Var.f75881f, true);
            return;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = p0Var.f75879d;
        int i17 = p0Var.f75881f;
        q0 q0Var = p0Var.f75882g;
        q0Var.getClass();
        String str = TextUtils.isEmpty(null) ? "fail:system permission denied" : null;
        if (str == null) {
            str = "";
        }
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("errno", 3);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        lVar.a(i17, q0Var.u(str, jSONObject));
    }
}
