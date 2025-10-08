package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.c9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sendtowework.ImgData;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.v9;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class j4 extends s5 {

    /* renamed from: e */
    public f5 f172328e;

    /* renamed from: f */
    public String f172329f;

    /* renamed from: g */
    public String f172330g = "";

    public static void f(j4 j4Var, zc.b bVar) {
        j4Var.getClass();
        if (bVar.f443392b.f380908c.optLong("liteCallbackId", 0L) != 0) {
            j4Var.d(((zc.a) bVar.f443391a).getContext(), bVar.f443392b.f380908c.toString(), new q4(j4Var, bVar));
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("jsapi_name", j4.class.getName());
        bundle.putString("data", bVar.f443392b.f380908c.toString());
        lj4.g.a((MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, bundle, lj4.k.class, new r4(j4Var, bVar));
    }

    public static void g(j4 j4Var, Context context, JSONObject jSONObject, String str, q5 q5Var) throws JSONException {
        j4Var.getClass();
        if (jSONObject == null) {
            q5Var.a("params is null", null);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("Select_Conv_Type", 35);
        intent.putExtra("mutil_select_is_ret", true);
        if (j4Var.f172328e == f5.GAME_SHARE_TYPE_IMG) {
            intent.putExtra("select_is_ret", true);
            intent.putExtra("Retr_Msg_Type", 0);
            j4Var.k(jSONObject, context, new a5(j4Var, q5Var, jSONObject, intent, context, str));
            return;
        }
        intent.putExtra("scene_from", 2);
        intent.putExtra("Retr_Msg_Type", 2);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("friend");
        if (jSONObjectOptJSONObject == null) {
            q5Var.a("friend data is null", null);
            return;
        }
        j4Var.f172330g = jSONObjectOptJSONObject.optString("appid");
        String strOptString = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        String strOptString2 = jSONObjectOptJSONObject.optString("desc");
        String strOptString3 = jSONObjectOptJSONObject.optString("img_url");
        String strOptString4 = jSONObjectOptJSONObject.optString("link");
        c9.a(strOptString3);
        HashMap map = new HashMap();
        map.put("img_url", strOptString3);
        map.put("desc", strOptString2);
        map.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, strOptString);
        map.put("url", strOptString4);
        map.put("appId", j4Var.f172330g);
        map.put("srcUserName", jSONObjectOptJSONObject.optString("src_username"));
        map.put("srcDisplayname", jSONObjectOptJSONObject.optString("src_displayname"));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "shareCustomContent params:" + map, null);
        intent.putExtra("webview_params", map);
        j4Var.n(intent, context, jSONObject, map, str, q5Var);
    }

    public static boolean h(j4 j4Var, Context context, JSONObject jSONObject, q5 q5Var, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        j4Var.getClass();
        String strOptString = jSONObject.optString("videoId");
        if (x8.K0(strOptString)) {
            return false;
        }
        vt2.g1 g1VarNa = ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).Na(strOptString);
        if (g1VarNa == null) {
            q5Var.a("localVideo not exist videoId = videoId", null);
        } else {
            vt2.k1 k1Var = new vt2.k1();
            k1Var.f386086c = g1VarNa.f386071d;
            k1Var.f386084a = g1VarNa.f386069b;
            k1Var.f386085b = g1VarNa.f386070c;
            k1Var.f386088e = g1VarNa.f386075h;
            k1Var.f386089f = g1VarNa.f386076i;
            k1Var.f386087d = g1VarNa.f386077j;
            if (z16) {
                ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).sa(context, k1Var, 2, new d5(j4Var, q5Var));
            } else if (context instanceof MMFragmentActivity) {
                ((com.tencent.mm.plugin.game.p0) ((vt2.l1) bv4.n0.c(vt2.l1.class))).sa((MMFragmentActivity) context, k1Var, 1, new e5(j4Var, q5Var));
            } else {
                q5Var.a("context is not MMFragmentActivity", null);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void i(j4 j4Var, Context context, JSONObject jSONObject, String str, q5 q5Var) throws JSONException {
        j4Var.getClass();
        if (context == 0) {
            return;
        }
        if (context instanceof MMActivity) {
            MMActivity mMActivity = (MMActivity) context;
            if (mMActivity.isFinishing()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.JsApiShareCustomContent", "activity is null or finish", null);
                return;
            }
            mMActivity.mmSetOnActivityResultCallback(new l4(j4Var, q5Var, str, mMActivity));
        } else if (context instanceof i40.z) {
            ((i40.z) context).U2(new m4(j4Var, q5Var, str, context));
        }
        Intent intent = new Intent();
        if (j4Var.f172328e == f5.GAME_SHARE_TYPE_IMG) {
            j4Var.k(jSONObject, context, new n4(j4Var, q5Var, intent, context));
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("timeline");
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("link");
        String strOptString2 = jSONObjectOptJSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        if (x8.K0(strOptString)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "link is null", null);
            return;
        }
        String strOptString3 = jSONObjectOptJSONObject.optString("img_url");
        intent.putExtra("Ksnsupload_link", strOptString);
        intent.putExtra("Ksnsupload_title", strOptString2);
        intent.putExtra("Ksnsupload_imgurl", strOptString3);
        intent.putExtra("ShareUrlOriginal", strOptString);
        intent.putExtra("ShareUrlOpen", jSONObjectOptJSONObject.optString("currentUrl"));
        intent.putExtra("JsAppId", jSONObjectOptJSONObject.optString("preVerifyAppId"));
        intent.putExtra("need_result", true);
        intent.putExtra("Ksnsupload_type", 1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "doTimeline, start activity", null);
        oq4.l.o(context, "sns", ".ui.SnsUploadUI", intent, 2, false);
    }

    @Override // zc.c
    public String b() {
        return "shareCustomContent";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
        com.tencent.mm.ipcinvoker.w0.c(true, new z4(this, str, q5Var, context));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        ((rd5.t0) rd5.t0.f344539d).g(new p4(this, bVar));
    }

    public final void j(JSONArray jSONArray, tw4.g4 g4Var, Context context) throws JSONException {
        BitmapDrawable bitmapDrawable;
        if (jSONArray == null) {
            return;
        }
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i16);
                String strOptString = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                int iOptInt = jSONObject.optInt(gl.d4.COL_ID);
                byte[] bArrDecode = Base64.decode(jSONObject.optString("iconData"), 0);
                if (bArrDecode != null) {
                    int length = bArrDecode.length;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(length));
                    arrayList.add(0);
                    arrayList.add(bArrDecode);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/jsapi/JsApiShareCustomContent", "addMenuItemByJsonArray", "(Lorg/json/JSONArray;Lcom/tencent/mm/ui/base/MMMenu;Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                    ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/luggage/jsapi/JsApiShareCustomContent", "addMenuItemByJsonArray", "(Lorg/json/JSONArray;Lcom/tencent/mm/ui/base/MMMenu;Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                    bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeByteArray);
                } else {
                    bitmapDrawable = null;
                }
                if (bitmapDrawable != null) {
                    try {
                        g4Var.n(iOptInt + 1000, strOptString, bitmapDrawable, 0);
                    } catch (JSONException e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "err:" + e.getMessage(), null);
                    }
                }
            } catch (JSONException e17) {
                e = e17;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Long] */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Long] */
    public final void k(JSONObject jSONObject, Context context, q5 q5Var) throws JSONException {
        int i16;
        String str = "download image fail";
        Class<d30.z> cls = d30.z.class;
        if (jSONObject == null) {
            q5Var.a("params is null", null);
            return;
        }
        String strOptString = jSONObject.optString("imgUrl");
        String strOptString2 = jSONObject.optString("imgLocalId");
        this.f172329f = jSONObject.optString("imgPath");
        JSONObject jSONObject2 = new JSONObject();
        try {
        } catch (JSONException e16) {
            e = e16;
            i16 = 0;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareCustomContent", e, "", new Object[i16]);
            q5Var.a("JSONException", null);
        }
        try {
            if (!x8.K0(this.f172329f)) {
                jSONObject2.put("imgPath", this.f172329f);
                q5Var.a(null, jSONObject2);
                return;
            }
            if (!x8.K0(strOptString2) && x8.K0(this.f172329f)) {
                this.f172329f = m(strOptString2, null);
            }
            if (!x8.K0(this.f172329f)) {
                jSONObject2.put("imgPath", this.f172329f);
                q5Var.a(null, jSONObject2);
                return;
            }
            if (x8.K0(strOptString)) {
                q5Var.a("imgUrl is null", null);
                return;
            }
            CountDownLatch countDownLatch = new CountDownLatch(1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            d30.z zVar = (d30.z) bv4.n0.c(cls);
            o4 o4Var = new o4(this, countDownLatch, jSONObject2, q5Var);
            ((c30.i) zVar).getClass();
            com.tencent.mm.modelimage.c2.da().a(strOptString, false, o4Var);
            try {
                try {
                    countDownLatch.await(5000L, TimeUnit.MILLISECONDS);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    ((c30.i) ((d30.z) bv4.n0.c(cls))).Ba(strOptString);
                    if (jCurrentTimeMillis2 >= 5000 && x8.K0(jSONObject2.optString(this.f172329f))) {
                        q5Var.a("download image fail", null);
                    }
                    ?? ValueOf = Long.valueOf(jCurrentTimeMillis2);
                    cls = null;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "recent forward send success, loading duration is %d", new Object[]{ValueOf});
                    str = ValueOf;
                } catch (InterruptedException e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareCustomContent", e17, "", new Object[0]);
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                    ((c30.i) ((d30.z) bv4.n0.c(cls))).Ba(strOptString);
                    if (jCurrentTimeMillis3 >= 5000 && x8.K0(jSONObject2.optString(this.f172329f))) {
                        q5Var.a("download image fail", null);
                    }
                    ?? ValueOf2 = Long.valueOf(jCurrentTimeMillis3);
                    cls = null;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "recent forward send success, loading duration is %d", new Object[]{ValueOf2});
                    str = ValueOf2;
                }
            } catch (Throwable th6) {
                long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis;
                ((c30.i) ((d30.z) bv4.n0.c(cls))).Ba(strOptString);
                if (jCurrentTimeMillis4 >= 5000 && x8.K0(jSONObject2.optString(this.f172329f))) {
                    q5Var.a(str, null);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareCustomContent", "recent forward send success, loading duration is %d", Long.valueOf(jCurrentTimeMillis4));
                throw th6;
            }
        } catch (JSONException e18) {
            e = e18;
            i16 = 0;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiShareCustomContent", e, "", new Object[i16]);
            q5Var.a("JSONException", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(android.content.Context r20, org.json.JSONObject r21, java.lang.String r22, int r23, int r24, android.content.Intent r25, com.tencent.mm.plugin.webview.luggage.jsapi.q5 r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.luggage.jsapi.j4.l(android.content.Context, org.json.JSONObject, java.lang.String, int, int, android.content.Intent, com.tencent.mm.plugin.webview.luggage.jsapi.q5):void");
    }

    public final String m(String str, Bitmap bitmap) {
        if (!x8.K0(str)) {
            ((xb0.h4) ((yb0.m3) bv4.n0.c(yb0.m3.class))).getClass();
            return com.tencent.mm.plugin.webview.model.j5.d(str);
        }
        String str2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir() + "/gamecenter/tmp/share/";
        if (bitmap == null) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("MMImage_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b("shareImage".getBytes()));
        sb6.append(ResourcesUtils.JPG);
        String string = sb6.toString();
        try {
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 100, Bitmap.CompressFormat.JPEG, str2 + string, true);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "save temp file failed", null);
        }
        return str2 + string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void n(Intent intent, final Context context, final JSONObject jSONObject, HashMap map, final String str, final q5 q5Var) {
        if (context instanceof MMActivity) {
            ((MMActivity) context).mmSetOnActivityResultCallback(new b5(this, context, jSONObject, str, q5Var));
        } else if (context instanceof i40.z) {
            ((i40.z) context).U2(new c5(this, context, jSONObject, str, q5Var));
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        v9 v9Var = new v9() { // from class: com.tencent.mm.plugin.webview.luggage.jsapi.j4$$c
            @Override // com.tencent.mm.ui.qc
            public final void mmOnActivityResult(int i16, int i17, Intent intent2) throws JSONException {
                this.f172337d.l(context, jSONObject, str, i16, i17, intent2, q5Var);
            }
        };
        if (this.f172328e != f5.GAME_SHARE_TYPE_IMG) {
            oz4.a aVar = new oz4.a();
            aVar.o(ds2.v.f215831a.d(map));
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215817b = 1;
            rVar.f215818c = v9Var;
            rVar.f215819d.f215830a = 3;
            ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(context, aVar, rVar);
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("Retr_File_Name", this.f172329f);
        intent2.putExtra("Retr_Compress_Type", 1);
        intent2.putExtra("Retr_Msg_Type", 0);
        intent2.putExtra("Retr_show_success_tips", false);
        intent2.putExtra("content_type_forward_to_wework", 2);
        intent2.putExtra("Select_Data_Send_To_WeWork", new ImgData(this.f172329f));
        Object obj = map.get("tail_url");
        if (obj != null && !x8.K0(obj.toString())) {
            intent2.putExtra("sourceImgInfo", new SourceImgInfo(obj.toString(), 1));
        }
        oq4.l.v(context, ".ui.transmit.MsgRetransmitUI", intent2, 1);
    }
}
