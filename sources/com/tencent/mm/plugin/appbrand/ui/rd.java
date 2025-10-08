package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class rd {

    /* renamed from: a */
    public static final rd f84768a = new rd();

    public final List a(LinearLayout linerLayout, String tagsInfoRaw, boolean z16) throws JSONException {
        int i16;
        kotlin.jvm.internal.o.g(linerLayout, "linerLayout");
        kotlin.jvm.internal.o.g(tagsInfoRaw, "tagsInfoRaw");
        ArrayList arrayList = new ArrayList();
        if (tagsInfoRaw.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("WAGameTagsViewMgr", "tagsInfoRaw is empty", null);
            return arrayList;
        }
        JSONArray jSONArray = new JSONArray(tagsInfoRaw);
        int length = jSONArray.length();
        for (int i17 = 0; i17 < length; i17++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i17);
            kotlin.jvm.internal.o.f(jSONObject, "getJSONObject(...)");
            int iOptInt = jSONObject.optInt("icon_type");
            arrayList.add(Integer.valueOf(iOptInt % 1000));
            if (z16) {
                iOptInt += 1000;
                i16 = 4;
            } else {
                i16 = 3;
            }
            int i18 = i16;
            int i19 = iOptInt;
            ImageView imageView = new ImageView(linerLayout.getContext());
            JSONObject jSONObject2 = h21.t2.f258374a;
            com.tencent.mm.vfs.r6 r6Var = (com.tencent.mm.vfs.r6) ((LinkedHashMap) h21.t2.f258376c).get(Integer.valueOf(i19));
            if (r6Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("WAGameTagsViewMgr", "can not match imageFileMap", null);
            } else {
                try {
                    if (r6Var.m()) {
                        String strO = r6Var.o();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(strO);
                        Object obj = new Object();
                        Collections.reverse(arrayList2);
                        ie0.a.d(obj, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/WAGameTagsViewMgr", "addGameTags", "(Landroid/widget/LinearLayout;Ljava/lang/String;Z)Ljava/util/List;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList2.get(0));
                        ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/plugin/appbrand/ui/WAGameTagsViewMgr", "addGameTags", "(Landroid/widget/LinearLayout;Ljava/lang/String;Z)Ljava/util/List;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                        imageView.setImageBitmap(bitmapDecodeFile);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("WAGameTagsViewMgr", "File does not exist: " + r6Var, null);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("WAGameTagsViewMgr", "Error loading image", e16);
                }
                imageView.getResources().getDisplayMetrics();
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                Context context = linerLayout.getContext();
                JSONObject jSONObject3 = h21.t2.f258374a;
                Map map = h21.t2.f258375b;
                JSONObject jSONObject4 = (JSONObject) ((LinkedHashMap) map).get(Integer.valueOf(i19));
                layoutParams.width = is4.a.b(context, jSONObject4 != null ? jSONObject4.optInt("icon_width") : 0);
                Context context2 = linerLayout.getContext();
                JSONObject jSONObject5 = (JSONObject) ((LinkedHashMap) map).get(Integer.valueOf(i19));
                layoutParams.height = is4.a.b(context2, jSONObject5 != null ? jSONObject5.optInt("icon_height") : 0);
                if (i17 > 0) {
                    layoutParams.setMarginStart(is4.a.b(linerLayout.getContext(), i18));
                }
                linerLayout.addView(imageView);
                imageView.setLayoutParams(layoutParams);
            }
        }
        return arrayList;
    }
}
