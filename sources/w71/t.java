package w71;

import android.view.View;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public abstract class t {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(View view, JSONObject jSONObject) throws JSONException {
        boolean z16;
        if (view == 0 || jSONObject == null) {
            return;
        }
        int iA = z.a(jSONObject.optString("bgColor"));
        int iA2 = z.a(jSONObject.optString("borderColor"));
        float fH = z.h(jSONObject, "borderWidth", 0.0f);
        float fH2 = z.h(jSONObject, "borderRadius", 0.0f);
        float[] fArr = new float[4];
        float[] fArr2 = null;
        if (jSONObject.has("borderRadius")) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("borderRadius");
                if (jSONArray != null && jSONArray.length() > 0) {
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        float f16 = (float) jSONArray.getDouble(i16);
                        if (i16 >= 4) {
                            break;
                        }
                        fArr[i16] = z.f() * f16;
                    }
                } else {
                    fArr = null;
                }
                fArr2 = fArr;
            } catch (Exception unused) {
            }
        }
        boolean z17 = true;
        if (view instanceof u) {
            u uVar = (u) view;
            uVar.setBgColor(iA);
            uVar.setBorderColor(iA2);
            uVar.setBorderRadius(fH2);
            uVar.setBorderWidth(fH);
            uVar.setBorderRadius(fArr2);
            z16 = true;
        } else {
            z16 = false;
        }
        try {
            float f17 = (float) jSONObject.getDouble("opacity");
            if (f17 >= 0.0f && f17 <= 1.0f) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(f17));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/jsapi/view/ViewStyleApplier", "apply", "(Landroid/view/View;Lorg/json/JSONObject;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/jsapi/view/ViewStyleApplier", "apply", "(Landroid/view/View;Lorg/json/JSONObject;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                z16 = true;
            }
        } catch (JSONException unused2) {
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("padding");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() == 4) {
            view.setPadding(z.i(jSONArrayOptJSONArray, 3), z.i(jSONArrayOptJSONArray, 0), z.i(jSONArrayOptJSONArray, 1), z.i(jSONArrayOptJSONArray, 2));
        }
        float fOptDouble = (float) jSONObject.optDouble(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, 0.0d);
        float fOptDouble2 = (float) jSONObject.optDouble("scaleX", 1.0d);
        float fOptDouble3 = (float) jSONObject.optDouble("scaleY", 1.0d);
        if (jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION)) {
            view.setRotation(fOptDouble);
            z16 = true;
        }
        if (jSONObject.has("scaleX")) {
            view.setScaleX(fOptDouble2);
            z16 = true;
        }
        if (jSONObject.has("scaleY")) {
            view.setScaleY(fOptDouble3);
        } else {
            z17 = z16;
        }
        if (z17) {
            view.invalidate();
        }
    }
}
