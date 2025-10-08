package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.util.Base64;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class x extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final x f176500d = new x();

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws JSONException {
        HashMap map;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map2 = new HashMap();
        try {
            com.tencent.mm.ui.widget.dialog.f0 f0Var = new com.tencent.mm.ui.widget.dialog.f0(env.f247396a);
            com.tencent.mm.ui.widget.dialog.a aVar = f0Var.f198396b;
            JSONObject jSONObject = msg.f247559d;
            if (jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                aVar.f198315a = jSONObject.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            }
            if (jSONObject.has("titleDesc")) {
                aVar.f198317b = jSONObject.getString("titleDesc");
            }
            if (jSONObject.has("titleColor")) {
                String string = jSONObject.getString("titleColor");
                kotlin.jvm.internal.o.f(string, "getString(...)");
                aVar.O = Color.parseColor(string) | (-16777216);
            }
            if (jSONObject.has("titleMaxLine")) {
                aVar.P = jSONObject.getInt("titleMaxLine");
            }
            if (jSONObject.has("titleGravity")) {
                aVar.S = jSONObject.getInt("titleGravity");
            }
            if (jSONObject.has("msg")) {
                aVar.f198335s = jSONObject.getString("msg");
            }
            if (jSONObject.has("msgSubTitle")) {
                aVar.f198336t = jSONObject.getString("msgSubTitle");
            }
            if (jSONObject.has("msgSubDesc")) {
                aVar.f198337u = jSONObject.getString("msgSubDesc");
            }
            if (jSONObject.has("msgMaxLine")) {
                aVar.Q = jSONObject.getInt("msgMaxLine");
            }
            if (jSONObject.has("msgIconBase64")) {
                byte[] bArrDecode = Base64.decode(jSONObject.getString("msgIconBase64"), 0);
                int length = bArrDecode.length;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(length));
                arrayList.add(0);
                arrayList.add(bArrDecode);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiConfirmDialog", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiConfirmDialog", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                aVar.f198332p = bitmapDecodeByteArray;
            } else if (jSONObject.has("msgIconUrl")) {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config);
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(1);
                arrayList2.add(1);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiConfirmDialog", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiConfirmDialog", "handleMsg", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                aVar.f198332p = bitmapCreateBitmap;
            }
            if (jSONObject.has("contentDesc")) {
                aVar.f198319c = jSONObject.getString("contentDesc");
            }
            if (jSONObject.has("contentDescGravity")) {
                aVar.R = jSONObject.getInt("contentDescGravity");
            }
            if (jSONObject.has("confirmText")) {
                aVar.f198338v = jSONObject.getString("confirmText");
            }
            if (jSONObject.has("confirmTextColor")) {
                String string2 = jSONObject.getString("confirmTextColor");
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                aVar.W = Color.parseColor(string2) | (-16777216);
            }
            if (jSONObject.has("cancelText")) {
                aVar.f198339w = jSONObject.getString("cancelText");
            }
            if (jSONObject.has("cancelTextColor")) {
                String string3 = jSONObject.getString("cancelTextColor");
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                aVar.V = Color.parseColor(string3) | (-16777216);
            }
            if (jSONObject.has("cancelable")) {
                aVar.A = jSONObject.optBoolean("cancelable", false);
            }
            map = map2;
            try {
                aVar.G = new s(env, msg, map);
                aVar.H = new t(env, msg, map);
                aVar.E = new u(env, msg, map);
                aVar.F = new v(env, msg, map);
                ah0.v.V(new w(f0Var, jSONObject, "msgIconUrl"));
                return true;
            } catch (Exception e16) {
                e = e16;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiConfirmDialog", e, "doConfirmDialog", new Object[0]);
                env.f247399d.c(msg.f247558c, msg.f247564i + ":err", map);
                return false;
            }
        } catch (Exception e17) {
            e = e17;
            map = map2;
        }
    }

    @Override // gj4.q2
    public int b() {
        return q51.t1.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "confirmDialog";
    }
}
