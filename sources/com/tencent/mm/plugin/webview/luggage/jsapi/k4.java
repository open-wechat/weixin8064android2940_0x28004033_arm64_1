package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes6.dex */
public class k4 implements f4.a {

    /* renamed from: a */
    public final /* synthetic */ p4 f172349a;

    public k4(p4 p4Var) {
        this.f172349a = p4Var;
    }

    @Override // f4.a
    public void accept(Object obj) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        p4 p4Var = this.f172349a;
        if (!zBooleanValue) {
            p4Var.f172403d.c("share fail:system permission denied", null);
            return;
        }
        String strOptString = p4Var.f172403d.f443392b.f380908c.optString("base64DataImg");
        boolean zK0 = x8.K0(strOptString);
        zc.b bVar = p4Var.f172403d;
        j4 j4Var = p4Var.f172404e;
        if (!zK0) {
            byte[] bArrDecode = Base64.decode(strOptString, 2);
            int length = bArrDecode.length;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(length));
            arrayList.add(0);
            arrayList.add(bArrDecode);
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/webview/luggage/jsapi/JsApiShareCustomContent$1$1", "accept", "(Ljava/lang/Boolean;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
            ie0.a.e(obj2, bitmapDecodeByteArray, "com/tencent/mm/plugin/webview/luggage/jsapi/JsApiShareCustomContent$1$1", "accept", "(Ljava/lang/Boolean;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
            bVar.f443392b.f380908c.remove("base64DataImg");
            j4Var.f172329f = j4Var.m("", bitmapDecodeByteArray);
            try {
                bVar.f443392b.f380908c.put("imgPath", j4Var.f172329f);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareCustomContent", "err:" + e16.getMessage(), null);
            }
        }
        j4.f(j4Var, bVar);
    }
}
