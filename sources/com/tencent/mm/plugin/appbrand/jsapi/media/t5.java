package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.vfs.e8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class t5 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w5 f77215a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f77216b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77217c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f77218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f77219e;

    public t5(w5 w5Var, com.tencent.mm.plugin.appbrand.y yVar, int i16, boolean z16, String str) {
        this.f77215a = w5Var;
        this.f77216b = yVar;
        this.f77217c = i16;
        this.f77218d = z16;
        this.f77219e = str;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onResult, requestCode: " + i16 + ", resultCode: " + i17, null);
        w5 w5Var = this.f77215a;
        if (w5Var.f77268g != i16) {
            return false;
        }
        if (-1 != i17) {
            com.tencent.mm.plugin.appbrand.y yVar = this.f77216b;
            int i18 = this.f77217c;
            w5Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i18, w5Var.u(str2, jSONObject));
            return true;
        }
        CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = (CaptureDataManager$CaptureVideoNormalModel) intent.getParcelableExtra("KSEGMENTMEDIAINFO");
        if (captureDataManager$CaptureVideoNormalModel == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiEditImage", "onResult, editResultModel is null", null);
            com.tencent.mm.plugin.appbrand.y yVar2 = this.f77216b;
            int i19 = this.f77217c;
            w5 w5Var2 = this.f77215a;
            w5Var2.getClass();
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            yVar2.a(i19, w5Var2.u(str2, jSONObject2));
            return true;
        }
        String str5 = captureDataManager$CaptureVideoNormalModel.f146448f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onResult, outputPath: " + str5, null);
        if (!(str5 == null || str5.length() == 0)) {
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str5);
            String str6 = z7VarA.f199965f;
            if (str6 != null) {
                String strK = e8.k(str6, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                zc1.e0 e0Var = new zc1.e0();
                com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = this.f77216b.getFileSystem();
                if (fileSystem != null) {
                    fileSystem.createTempFileFrom(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str5)), com.tencent.mm.vfs.w6.o(str5), true, e0Var);
                }
                String str7 = (String) e0Var.f443487a;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onResult, callbackTempPath: " + str7, null);
                if (str7 == null || str7.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiEditImage", "onResult, callbackTempPath is not exist", null);
                    com.tencent.mm.plugin.appbrand.y yVar3 = this.f77216b;
                    int i26 = this.f77217c;
                    w5 w5Var3 = this.f77215a;
                    w5Var3.getClass();
                    str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                    str2 = str != null ? str : "";
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("errno", 4);
                    } catch (Exception e18) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                    }
                    yVar3.a(i26, w5Var3.u(str2, jSONObject3));
                    return true;
                }
                com.tencent.mm.plugin.appbrand.y yVar4 = this.f77216b;
                int i27 = this.f77217c;
                w5 w5Var4 = this.f77215a;
                kotlin.jvm.internal.o.d(str7);
                HashMap mapH = ph5.c1.h(new oh5.l("tempFilePath", str7));
                w5Var4.getClass();
                String str9 = com.tencent.mm.sdk.platformtools.z.f182616a;
                mapH.put("errno", 0);
                yVar4.a(i27, w5Var4.t("ok", mapH));
                if (this.f77218d) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiEditImage", "onResult, delete created resolved file", null);
                    com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(this.f77219e);
                    String str10 = z7VarA2.f199965f;
                    if (str10 != null) {
                        String strK2 = e8.k(str10, false, false);
                        if (!z7VarA2.f199965f.equals(strK2)) {
                            z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                        }
                    }
                    com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                    if (z2VarO2.a()) {
                        z2VarO2.f199952a.e(z2VarO2.f199953b);
                    }
                }
                return true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiEditImage", "onResult, outputPath is not exist", null);
        com.tencent.mm.plugin.appbrand.y yVar5 = this.f77216b;
        int i28 = this.f77217c;
        w5 w5Var5 = this.f77215a;
        w5Var5.getClass();
        str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
        str2 = str != null ? str : "";
        String str11 = com.tencent.mm.sdk.platformtools.z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 4);
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        yVar5.a(i28, w5Var5.u(str2, jSONObject4));
        return true;
    }
}
