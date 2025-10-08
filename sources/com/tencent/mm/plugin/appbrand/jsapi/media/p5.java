package com.tencent.mm.plugin.appbrand.jsapi.media;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.vfs.e8;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class p5 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f77146a;

    public p5(q5 q5Var) {
        this.f77146a = q5Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCropImage", "onResult, requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 != this.f77146a.f77162f.f77197f.f77206g) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "onActivityResult: not the requestCode", null);
            return false;
        }
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "onActivityResult: data null", null);
            r5 r5Var = this.f77146a.f77162f;
            t8 t8Var = r5Var.f77193b;
            int i18 = r5Var.f77194c;
            s5 s5Var = r5Var.f77197f;
            s5Var.getClass();
            str2 = TextUtils.isEmpty(null) ? "cancel" : null;
            str = str2 != null ? str2 : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i18, s5Var.u(str, jSONObject));
            return false;
        }
        String stringExtra = intent.getStringExtra("CropImage_OutputPath");
        if (stringExtra == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "onActivityResult: crop path null", null);
            r5 r5Var2 = this.f77146a.f77162f;
            t8 t8Var2 = r5Var2.f77193b;
            int i19 = r5Var2.f77194c;
            s5 s5Var2 = r5Var2.f77197f;
            s5Var2.getClass();
            str2 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str = str2 != null ? str2 : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var2.a(i19, s5Var2.u(str, jSONObject2));
            return false;
        }
        if (i17 == -1) {
            zc1.e0 e0Var = new zc1.e0();
            if (this.f77146a.f77162f.f77193b.getFileSystem() != null) {
                this.f77146a.f77162f.f77193b.getFileSystem().createTempFileFrom(new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(stringExtra)), com.tencent.mm.vfs.w6.o(stringExtra), true, e0Var);
            }
            String str5 = (String) e0Var.f443487a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCropImage", "path:%s, callbackTempPath:%s", stringExtra, str5);
            HashMap map = new HashMap();
            map.put("tempFilePath", str5);
            r5 r5Var3 = this.f77146a.f77162f;
            t8 t8Var3 = r5Var3.f77193b;
            int i26 = r5Var3.f77194c;
            s5 s5Var3 = r5Var3.f77197f;
            s5Var3.getClass();
            String str6 = com.tencent.mm.sdk.platformtools.z.f182616a;
            map.put("errno", 0);
            t8Var3.a(i26, s5Var3.t("ok", map));
        } else {
            com.tencent.mm.vfs.w6.h(stringExtra);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiCropImage", "onActivityResult: resultCode error", null);
            r5 r5Var4 = this.f77146a.f77162f;
            t8 t8Var4 = r5Var4.f77193b;
            int i27 = r5Var4.f77194c;
            s5 s5Var4 = r5Var4.f77197f;
            s5Var4.getClass();
            String str7 = TextUtils.isEmpty(null) ? "cancel" : null;
            str = str7 != null ? str7 : "";
            String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 1);
            } catch (Exception e18) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            t8Var4.a(i27, s5Var4.u(str, jSONObject3));
        }
        if (this.f77146a.f77160d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCropImage", "onResult, delete created resolved file", null);
            com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(this.f77146a.f77161e);
            String str9 = z7VarA.f199965f;
            if (str9 != null) {
                String strK = e8.k(str9, false, false);
                if (!z7VarA.f199965f.equals(strK)) {
                    z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.e(z2VarO.f199953b);
            }
        }
        return true;
    }
}
