package com.tencent.mm.plugin.webview.model;

import android.content.Intent;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONStringer;

/* loaded from: classes6.dex */
public abstract class j5 {

    /* renamed from: a */
    public static final HashMap f172926a;

    /* renamed from: b */
    public static final HashMap f172927b;

    static {
        HashMap map = new HashMap();
        f172926a = map;
        HashMap map2 = new HashMap();
        f172927b = map2;
        map.put("image/jpeg", Arrays.asList(ResourcesUtils.JPG, ".jpeg"));
        map.put("image/jpg", Arrays.asList(ResourcesUtils.JPG, ".jpeg"));
        map.put("image/png", Collections.singletonList(".png"));
        map.put("image/webp", Collections.singletonList(".webp"));
        map.put("image/bmp", Collections.singletonList(".bmp"));
        map.put("image/gif", Collections.singletonList(".gif"));
        map.put("image/tiff", Arrays.asList(".tiff", ".tif"));
        map.put("image/svg+xml", Arrays.asList(".svg", ".svgz"));
        map2.put(MimeTypes.VIDEO_MP4, Collections.singletonList(".mp4"));
        map2.put("video/x-m4v", Collections.singletonList(".m4v"));
        map2.put(MimeTypes.VIDEO_MPEG, Arrays.asList(".mpg", ".mpeg", ".mpe"));
        map2.put("video/quicktime", Arrays.asList(".qt", ".mov"));
        map2.put("video/x-msvideo", Collections.singletonList(".avi"));
        map2.put("video/x-ms-wmv", Collections.singletonList(".wmv"));
        map2.put(MimeTypes.VIDEO_WEBM, Collections.singletonList(".webm"));
        map2.put("video/ogg", Collections.singletonList(".ogv"));
        map2.put(MimeTypes.VIDEO_H263, Collections.singletonList(".3gp"));
        map2.put("video/3gpp2", Collections.singletonList(".3g2"));
    }

    public static String a(ArrayList arrayList) throws JSONException {
        if (x8.L0(arrayList)) {
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
                if (webViewJSSDKFileItemB instanceof WebViewJSSDKImageItem) {
                    jSONStringer.object();
                    jSONStringer.key(gl.d4.COL_LOCALID);
                    jSONStringer.value(str);
                    jSONStringer.key("height");
                    jSONStringer.value(webViewJSSDKFileItemB.f172713q + "");
                    jSONStringer.key("width");
                    jSONStringer.value(webViewJSSDKFileItemB.f172712p + "");
                    jSONStringer.key("isGif");
                    jSONStringer.value(((WebViewJSSDKImageItem) webViewJSSDKFileItemB).f172719w + "");
                    jSONStringer.endObject();
                }
            }
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewJSSDKUtil", e16, "", new Object[0]);
            return "";
        }
    }

    public static Intent b(String str) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("output", com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, new r6(c(str))));
        return intent;
    }

    public static String c(String str) {
        if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_webview_jsapi_choose_image_forbid_new_tmp_path, 0) == 1)) {
            r7 r7Var = q7.f199827a;
            String str2 = vj0.b.i0("WebViewImageCache").o() + "/" + str + ResourcesUtils.JPG;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKUtil", "getTmpFilePath: %s == %s", str, str2);
            return str2;
        }
        r6 r6Var = new r6(vj0.b.L());
        if (!r6Var.H()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKUtil", "mkdirs failed.File is exist = " + r6Var.m(), null);
        }
        if (!r6Var.m()) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "camera storage path do not exist.(%s)", vj0.b.L());
        }
        String str3 = r6Var.o() + "/" + str + ResourcesUtils.JPG;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKUtil", "get file path from capture file name : %s == %s", str, str3);
        return str3;
    }

    public static String d(String str) {
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
        if (webViewJSSDKFileItemB != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKUtil", "get orignal filepath from local id :%s", webViewJSSDKFileItemB.f172706g);
            return webViewJSSDKFileItemB.f172706g;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "getOrigFilePathByLocalId, local map not contains the local id : %s", str);
        return null;
    }

    public static String e(String str) {
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
        if (webViewJSSDKFileItemB != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewJSSDKUtil", "get local thumb filepath from local id :%s", webViewJSSDKFileItemB.f172705f);
            return webViewJSSDKFileItemB.f172705f;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "fromLocalIdToFilePath, local map not contains the local id : %s", str);
        return null;
    }

    public static boolean f(String[] strArr, HashMap map, String str) {
        if (strArr == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (!x8.K0(str2)) {
                String strTrim = str2.trim();
                if (strTrim.equalsIgnoreCase(str)) {
                    return true;
                }
                for (String str3 : map.keySet()) {
                    if (strTrim.equalsIgnoreCase(str3)) {
                        return true;
                    }
                    List list = (List) map.get(str3);
                    if (list != null && list.contains(strTrim)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String g(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "data is null", null);
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            jSONArray.put((String) arrayList.get(i16));
        }
        return jSONArray.toString();
    }

    public static String h(ArrayList arrayList) throws JSONException {
        if (arrayList == null || arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "data is null", null);
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                jSONStringer.object();
                String str = (String) arrayList.get(i16);
                jSONStringer.key(gl.d4.COL_LOCALID);
                jSONStringer.value(str);
                jSONStringer.endObject();
            }
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewJSSDKUtil", e16, "", new Object[0]);
            return "";
        }
    }

    public static String i(String str, String str2, int i16, int i17, int i18, int i19) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewJSSDKUtil", "parseVideoItemToJson localId is null", null);
            return "";
        }
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.array();
            jSONStringer.object();
            jSONStringer.key(gl.d4.COL_LOCALID);
            jSONStringer.value(str);
            jSONStringer.key("thumbLocalId");
            jSONStringer.value(str2);
            jSONStringer.key("duration");
            jSONStringer.value(i16 + "");
            jSONStringer.key("height");
            jSONStringer.value(i17 + "");
            jSONStringer.key("width");
            jSONStringer.value(i18 + "");
            jSONStringer.key("size");
            jSONStringer.value(i19 + "");
            jSONStringer.endObject();
            jSONStringer.endArray();
            return jSONStringer.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebviewJSSDKUtil", e16, "", new Object[0]);
            return "";
        }
    }
}
