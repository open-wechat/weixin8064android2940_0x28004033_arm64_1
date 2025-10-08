package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class a1 extends com.tencent.mm.plugin.webview.luggage.jsapi.r5 {
    public static int f(double d16) {
        return (int) (d16 * Resources.getSystem().getDisplayMetrics().density);
    }

    @Override // zc.c
    public String b() {
        return "getWebViewSnapShot";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        if (jSONObject == null) {
            bVar.c("invalid_params", null);
            return;
        }
        double dOptDouble = jSONObject.optDouble("compressionRatio", 0.9d);
        double dOptDouble2 = jSONObject.optDouble("x", 0.0d);
        double dOptDouble3 = jSONObject.optDouble("y", 0.0d);
        double dOptDouble4 = jSONObject.optDouble("width", 0.0d);
        double dOptDouble5 = jSONObject.optDouble("height", 0.0d);
        double dOptDouble6 = jSONObject.optDouble("snapshotWidth", 0.0d);
        boolean zOptBoolean = jSONObject.optBoolean("noLocalId", false);
        JSONObject jSONObject2 = new JSONObject();
        com.tencent.mm.plugin.game.luggage.page.x0 x0Var = (com.tencent.mm.plugin.game.luggage.page.x0) bVar.f443391a;
        int iF = f(dOptDouble2);
        int iF2 = f(dOptDouble3);
        int iF3 = f(dOptDouble4);
        int iF4 = f(dOptDouble5);
        int iF5 = f(dOptDouble6);
        Bitmap bitmapG = x0Var.f443451i.f443429i.g();
        if (iF < 0 || iF >= bitmapG.getWidth()) {
            iF = 0;
        }
        if (iF2 < 0 || iF2 >= bitmapG.getWidth()) {
            iF2 = 0;
        }
        if (iF3 <= 0 || iF3 >= bitmapG.getWidth() - iF) {
            iF3 = bitmapG.getWidth() - iF;
        }
        if (iF4 <= 0 || iF4 >= bitmapG.getHeight() - iF2) {
            iF4 = bitmapG.getHeight() - iF2;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iF4));
        arrayList.add(Integer.valueOf(iF3));
        arrayList.add(Integer.valueOf(iF2));
        arrayList.add(Integer.valueOf(iF));
        arrayList.add(bitmapG);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/luggage/container/LuggageWebPage", "takeScreenShot", "(IIIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/luggage/container/LuggageWebPage", "takeScreenShot", "(IIIII)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        if (iF5 == 0) {
            iF5 = iF3;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, iF5, (iF5 / iF3) * iF4, false);
        StringBuilder sb6 = new StringBuilder("MMImage_");
        char[] cArr = com.tencent.mm.sdk.platformtools.z2.f182641a;
        sb6.append(com.tencent.mm.sdk.platformtools.z2.b("screenshot".getBytes()));
        sb6.append(ResourcesUtils.JPG);
        String string = sb6.toString();
        ((rd5.t0) rd5.t0.f344539d).g(new y0(this, bitmapCreateScaledBitmap, Math.min(Math.max((int) (dOptDouble * 100.0d), 10), 99), zOptBoolean, string, jSONObject2, bVar));
    }
}
