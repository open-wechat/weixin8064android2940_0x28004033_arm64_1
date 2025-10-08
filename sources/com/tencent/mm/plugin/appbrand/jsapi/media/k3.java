package com.tencent.mm.plugin.appbrand.jsapi.media;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public class k3 implements s3.f {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f77059d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f77060e;

    /* renamed from: f */
    public final /* synthetic */ int f77061f;

    /* renamed from: g */
    public final /* synthetic */ JsApiChooseMedia$ChooseRequest f77062g;

    /* renamed from: h */
    public final /* synthetic */ x3 f77063h;

    public k3(x3 x3Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest) {
        this.f77063h = x3Var;
        this.f77059d = lVar;
        this.f77060e = jSONObject;
        this.f77061f = i16;
        this.f77062g = jsApiChooseMedia$ChooseRequest;
    }

    @Override // s3.f
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        JsApiChooseMedia$ChooseRequest jsApiChooseMedia$ChooseRequest = this.f77062g;
        JSONObject jSONObject = this.f77060e;
        int i17 = this.f77061f;
        x3 x3Var = this.f77063h;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f77059d;
        if (i16 == 145) {
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "requestExternalStoragePermission permission is grant for choose media", null);
                x3Var.C(lVar, jSONObject, i17, jsApiChooseMedia$ChooseRequest);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "requestExternalStoragePermission sys perm denied for choose media", null);
                lVar.a(i17, x3Var.o("fail:system permission denied"));
                ib1.e1.c(lVar.getAppId());
                x3Var.f77279g = false;
                return;
            }
        }
        if (i16 == 119) {
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "requestCameraPermission permission is grant for choose media", null);
                x3Var.C(lVar, jSONObject, i17, jsApiChooseMedia$ChooseRequest);
                return;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "requestCameraPermission sys perm denied for choose media", null);
                lVar.a(i17, x3Var.o("fail:system permission denied"));
                ib1.e1.c(lVar.getAppId());
                x3Var.f77279g = false;
                return;
            }
        }
        if (i16 == 120) {
            if (iArr != null && iArr.length > 0 && iArr[0] == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "requestAudioPermission permission is grant for choose media", null);
                x3Var.C(lVar, jSONObject, i17, jsApiChooseMedia$ChooseRequest);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "requestAudioPermission sys perm denied for choose media", null);
                lVar.a(i17, x3Var.o("fail:system permission denied"));
                ib1.e1.c(lVar.getAppId());
                x3Var.f77279g = false;
            }
        }
    }
}
