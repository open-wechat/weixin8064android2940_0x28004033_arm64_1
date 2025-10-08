package com.tencent.mm.plugin.appbrand.jsapi.scanner;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.scanner.i1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.r6;
import com.tencent.qbar.WxQBarResult;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import gl.d4;
import java.io.InputStream;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import v80.j2;
import w80.l2;

/* loaded from: classes6.dex */
public final class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1480;
    public static final String NAME = "detectImageCode";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) throws JSONException {
        int[] iArr;
        Bitmap bitmapDecodeStream;
        String str;
        InputStream inputStreamQ;
        c0 service = (c0) lVar;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.d(jSONObject);
        String strOptString = jSONObject.optString("imageUrl");
        kotlin.jvm.internal.o.d(strOptString);
        if (strOptString.length() == 0) {
            str = TextUtils.isEmpty("fail:check imageUrl, empty") ? "fail:jsapi invalid request data" : "fail:check imageUrl, empty";
            String str2 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            service.a(i16, u(str, jSONObject2));
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("scanType");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            iArr = new int[]{2, 1, 3};
        } else {
            iArr = new int[jSONArrayOptJSONArray.length()];
            int length = jSONArrayOptJSONArray.length();
            for (int i17 = 0; i17 < length; i17++) {
                String strOptString2 = jSONArrayOptJSONArray.optString(i17);
                if (strOptString2 != null) {
                    switch (strOptString2.hashCode()) {
                        case -993060056:
                            if (strOptString2.equals("pdf417")) {
                                iArr[i17] = 4;
                                break;
                            } else {
                                break;
                            }
                        case -952485970:
                            if (strOptString2.equals("qrCode")) {
                                iArr[i17] = 2;
                                break;
                            } else {
                                break;
                            }
                        case -775169938:
                            if (strOptString2.equals("wxCode")) {
                                iArr[i17] = 3;
                                break;
                            } else {
                                break;
                            }
                        case -334537568:
                            if (strOptString2.equals("barCode")) {
                                iArr[i17] = 1;
                                break;
                            } else {
                                break;
                            }
                        case 2003869675:
                            if (strOptString2.equals("datamatrix")) {
                                iArr[i17] = 5;
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        k6 k6VarI0 = service.I0();
        kotlin.jvm.internal.o.f(k6VarI0, "getRuntime(...)");
        r6 absoluteFile = k6VarI0.Z().getAbsoluteFile(strOptString, false);
        if (absoluteFile != null) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            String strO = absoluteFile.o();
            ArrayList arrayList = new ArrayList();
            arrayList.add(options);
            arrayList.add(strO);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode", "decodeImage", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            bitmapDecodeStream = BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
            ie0.a.e(obj, bitmapDecodeStream, "com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode", "decodeImage", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        } else {
            bitmapDecodeStream = null;
        }
        if (bitmapDecodeStream == null && (inputStreamQ = u9.q(k6VarI0, strOptString)) != null) {
            try {
                inputStreamQ.mark(0);
                BitmapFactory.Options options2 = new BitmapFactory.Options();
                Rect rect = new Rect();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(options2);
                arrayList2.add(rect);
                arrayList2.add(inputStreamQ);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode", "decodeImage", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList2.get(0), (Rect) arrayList2.get(1), (BitmapFactory.Options) arrayList2.get(2));
                ie0.a.e(obj2, bitmapDecodeStream, "com/tencent/mm/plugin/appbrand/jsapi/scanner/JsApiDetectImageCode", "decodeImage", "(Lcom/tencent/mm/plugin/appbrand/AppBrandRuntime;Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            } finally {
                x8.v1(inputStreamQ);
            }
        }
        if (bitmapDecodeStream == null) {
            str = TextUtils.isEmpty("fail:decodeImage fail, check imageUrl") ? "fail:jsapi invalid request data" : "fail:decodeImage fail, check imageUrl";
            String str3 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 101);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            service.a(i16, u(str, jSONObject3));
            return;
        }
        ((j2) ((l2) n0.c(l2.class))).getClass();
        List listA = ic5.a.a(bitmapDecodeStream, iArr, true);
        if (listA == null || listA.isEmpty()) {
            HashMap map = new HashMap();
            map.put("results", new ArrayList(0));
            String str4 = z.f182616a;
            map.put("errno", 0);
            service.a(i16, t("ok", map));
            return;
        }
        m2.j("MicroMsg.JsApiDetectImageCode", "qBarResultList.size=qBarResultList.size=" + listA.size(), null);
        String str5 = service.I0().a0().f28810x;
        ArrayList arrayList3 = new ArrayList(listA.size());
        ArrayList arrayList4 = new ArrayList(listA.size());
        int size = listA.size();
        int i18 = 0;
        while (i18 < size) {
            gc5.z zVar = (gc5.z) listA.get(i18);
            int iA = i1.a(zVar.f237464e);
            List list = listA;
            if (iA == 19 || iA == 22) {
                arrayList4.add(zVar);
            } else {
                kotlin.jvm.internal.o.d(str5);
                arrayList3.add(C(str5, iA, zVar, null));
            }
            i18++;
            listA = list;
        }
        if (arrayList4.isEmpty()) {
            m2.j("MicroMsg.JsApiDetectImageCode", "needA8KeyList is empty", null);
            HashMap map2 = new HashMap();
            map2.put("results", arrayList3);
            String str6 = z.f182616a;
            map2.put("errno", 0);
            service.a(i16, t("ok", map2));
            return;
        }
        if (!w4.s(service.getF139119d())) {
            m2.j("MicroMsg.JsApiDetectImageCode", "offline mode", null);
            HashMap map3 = new HashMap();
            map3.put("results", arrayList3);
            String str7 = z.f182616a;
            map3.put("errno", 0);
            service.a(i16, t("ok", map3));
            return;
        }
        m2.j("MicroMsg.JsApiDetectImageCode", "online mode, needA8KeyList size=" + arrayList4.size(), null);
        h hVar = new h(arrayList3, arrayList4, service, i16, this, str5);
        ArrayList arrayList5 = new ArrayList(d0.q(arrayList4, 10));
        Iterator it = arrayList4.iterator();
        while (it.hasNext()) {
            gc5.z zVar2 = (gc5.z) it.next();
            String data = zVar2.f237465f;
            kotlin.jvm.internal.o.f(data, "data");
            arrayList5.add(new JsApiDetectImageCode$CheckWXAppInfoData(data, i1.a(zVar2.f237464e), zVar2 instanceof WxQBarResult ? ((WxQBarResult) zVar2).f201866m : 0));
        }
        df0.a.b(new JsApiDetectImageCode$CheckWXAppInfoDataList(arrayList5), new e(), new c(arrayList4, hVar));
    }

    public final Map C(String str, int i16, gc5.z zVar, JsApiDetectImageCode$A8KeyRespData jsApiDetectImageCode$A8KeyRespData) {
        HashMap map = new HashMap();
        map.put("charSet", ProtocolPackage.ServerEncoding);
        byte[] rawData = zVar.f237466g;
        kotlin.jvm.internal.o.f(rawData, "rawData");
        map.put("rawData", rawData);
        map.put("codeVersion", Integer.valueOf(zVar instanceof WxQBarResult ? ((WxQBarResult) zVar).f201866m : 0));
        if (i16 == 19 || i16 == 22) {
            String str2 = i16 == 22 ? "" : zVar.f237465f;
            kotlin.jvm.internal.o.d(str2);
            map.put("result", str2);
            map.put("scanType", i16 == 22 ? "WX_CODE" : "QR_CODE");
        } else {
            String data = zVar.f237465f;
            kotlin.jvm.internal.o.f(data, "data");
            map.put("result", data);
            String str3 = zVar.f237464e;
            boolean z16 = x8.f182599a;
            if (str3 == null) {
                str3 = "";
            }
            map.put("scanType", str3);
        }
        if (jsApiDetectImageCode$A8KeyRespData != null && jsApiDetectImageCode$A8KeyRespData.f78027d == 26) {
            StringBuilder sb6 = new StringBuilder("fillWXAppInfoIPC result=");
            sb6.append(zVar.f237465f);
            sb6.append(", respStr=");
            String str4 = jsApiDetectImageCode$A8KeyRespData.f78028e;
            sb6.append(str4);
            m2.j("MicroMsg.JsApiDetectImageCode", sb6.toString(), null);
            Uri uri = Uri.parse(str4);
            if (kotlin.jvm.internal.o.b(str, uri.getQueryParameter(d4.COL_USERNAME))) {
                String queryParameter = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
                boolean z17 = x8.f182599a;
                String strDecode = URLDecoder.decode(queryParameter != null ? queryParameter : "");
                kotlin.jvm.internal.o.f(strDecode, "decode(...)");
                map.put(ConstantsKinda.INTENT_LITEAPP_PATH, strDecode);
            }
        }
        return map;
    }
}
