package com.tencent.mm.plugin.appbrand.jsapi.pay;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ n f77758a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f77759b;

    /* renamed from: c */
    public final /* synthetic */ long f77760c;

    /* renamed from: d */
    public final /* synthetic */ String f77761d;

    /* renamed from: e */
    public final /* synthetic */ int f77762e;

    public m(n nVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, long j16, String str, int i16) {
        this.f77758a = nVar;
        this.f77759b = c0Var;
        this.f77760c = j16;
        this.f77761d = str;
        this.f77762e = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String stringExtra;
        String str;
        String str2;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        String stringExtra5;
        String stringExtra6;
        String stringExtra7;
        int intExtra;
        Object obj;
        f51.d dVar;
        JSONObject jSONObjectPut;
        JSONObject jSONObjectPut2;
        af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] requestCode: " + i16, new Object[0]);
        if (this.f77758a.f77766g != i16) {
            return false;
        }
        af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] match requestCode", new Object[0]);
        stringExtra = "cancel";
        str = "";
        if (i17 != -1) {
            af0.c.a("MicroMsg.JsApiCollectWepalm", "[ActivityResult] callback failed", new Object[0]);
            com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f77759b;
            int i18 = this.f77762e;
            n nVar = this.f77758a;
            nVar.getClass();
            stringExtra = TextUtils.isEmpty(null) ? "cancel" : null;
            str = stringExtra != null ? stringExtra : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 1);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, nVar.u(str, jSONObject));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31121, this.f77761d, -999999, "callback failed", "palm_js_return_ret");
            return true;
        }
        if (intent != null) {
            intExtra = intent.getIntExtra("palm_error_code", 88888);
            stringExtra = intent.getStringExtra("palm_error_msg");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String stringExtra8 = intent.getStringExtra("palm_stats_file_path");
            if (stringExtra8 == null) {
                stringExtra8 = "";
            }
            stringExtra4 = intent.getStringExtra("palm_register_image_path");
            if (stringExtra4 == null) {
                stringExtra4 = "";
            }
            stringExtra5 = intent.getStringExtra("palm_register_image_md5");
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            stringExtra6 = intent.getStringExtra("palm_live_image_path");
            if (stringExtra6 == null) {
                stringExtra6 = "";
            }
            stringExtra7 = intent.getStringExtra("palm_live_image_md5");
            if (stringExtra7 == null) {
                stringExtra7 = "";
            }
            stringExtra3 = intent.getStringExtra("palm_video_path");
            if (stringExtra3 == null) {
                stringExtra3 = "";
            }
            stringExtra2 = intent.getStringExtra("palm_video_md5");
            if (stringExtra2 == null) {
                stringExtra2 = "";
            }
            String stringExtra9 = intent.getStringExtra("phone_type");
            str2 = stringExtra9 != null ? stringExtra9 : "";
            str = stringExtra8;
        } else {
            str2 = "";
            stringExtra2 = str2;
            stringExtra3 = stringExtra2;
            stringExtra4 = stringExtra3;
            stringExtra5 = stringExtra4;
            stringExtra6 = stringExtra5;
            stringExtra7 = stringExtra6;
            intExtra = 1;
        }
        com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = this.f77759b.getFileSystem();
        zc1.e0 e0Var = new zc1.e0();
        if (!(str.length() > 0) || fileSystem == null) {
            obj = "palm_js_return_ret";
        } else {
            obj = "palm_js_return_ret";
            fileSystem.createTempFileFrom(new r6(z7.a(str)), w6.o(str), true, e0Var);
        }
        zc1.e0 e0Var2 = new zc1.e0();
        if ((stringExtra4.length() > 0) && fileSystem != null) {
            fileSystem.createTempFileFrom(new r6(z7.a(stringExtra4)), w6.o(stringExtra4), true, e0Var2);
        }
        zc1.e0 e0Var3 = new zc1.e0();
        if ((stringExtra6.length() > 0) && fileSystem != null) {
            fileSystem.createTempFileFrom(new r6(z7.a(stringExtra6)), w6.o(stringExtra6), true, e0Var3);
        }
        zc1.e0 e0Var4 = new zc1.e0();
        if ((stringExtra3.length() > 0) && fileSystem != null) {
            fileSystem.createTempFileFrom(new r6(z7.a(stringExtra3)), w6.o(stringExtra3), true, e0Var4);
        }
        JSONObject jSONObjectPut3 = new JSONObject().put("md5", stringExtra5);
        JSONObject jSONObjectPut4 = jSONObjectPut3 != null ? jSONObjectPut3.put("image", e0Var2.f443487a) : null;
        JSONObject jSONObjectPut5 = new JSONObject().put("md5", stringExtra7);
        JSONObject jSONObjectPut6 = jSONObjectPut5 != null ? jSONObjectPut5.put("image", e0Var3.f443487a) : null;
        JSONObject jSONObjectPut7 = new JSONObject().put("md5", stringExtra2);
        JSONObject jSONObjectPut8 = jSONObjectPut7 != null ? jSONObjectPut7.put("video", e0Var4.f443487a) : null;
        JSONObject jSONObjectPut9 = new JSONObject().put("imgInfo", jSONObjectPut4);
        JSONObject jSONObjectPut10 = (jSONObjectPut9 == null || (jSONObjectPut = jSONObjectPut9.put("liveImgInfo", jSONObjectPut6)) == null || (jSONObjectPut2 = jSONObjectPut.put("liveVideoInfo", jSONObjectPut8)) == null) ? null : jSONObjectPut2.put("statsInfo", e0Var.f443487a);
        if (jSONObjectPut10 == null) {
            jSONObjectPut10 = new JSONObject();
        }
        boolean z16 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f77760c;
        af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] callback success, errorCode:" + intExtra + ", errormsg:" + stringExtra + ", collectTimeCost:" + jCurrentTimeMillis + ", resultPalmInfo:" + jSONObjectPut10 + ", phoneType:" + str2, new Object[0]);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(31121, this.f77761d, Integer.valueOf(intExtra), stringExtra, obj, Long.valueOf(jCurrentTimeMillis));
        if (intExtra == 0) {
            af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] callback success, result: ok", new Object[0]);
            dVar = f51.f.f225946a;
        } else if (intExtra != 1) {
            af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] callback success, result: failed", new Object[0]);
            dVar = new f51.d(intExtra, "fail: ".concat(stringExtra));
        } else {
            af0.c.b("MicroMsg.JsApiCollectWepalm", "[ActivityResult] callback success, result: cancel", new Object[0]);
            dVar = f51.f.f225947b;
        }
        HashMap map = new HashMap();
        map.put("palmInfo", jSONObjectPut10);
        map.put("dataVersion", "VERSION_2");
        map.put("phoneType", str2);
        this.f77759b.a(this.f77762e, this.f77758a.p(null, dVar, map));
        return true;
    }
}
