package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class o extends c41.d {
    private static final int CTRL_INDEX = 809;
    public static final String NAME = "insertImagePreviewer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.d
    public View L(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject, int i16) {
        p5 p5Var = (p5) tVar;
        Context f139119d = p5Var.getF139119d();
        ZoomImagePreviewer zoomImagePreviewer = new ZoomImagePreviewer(f139119d, null);
        zoomImagePreviewer.setComponent(p5Var);
        zoomImagePreviewer.setViewId(jSONObject.optInt("viewId", 0));
        return new CoverViewContainer(f139119d, zoomImagePreviewer);
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        float[] fArrF;
        ZoomImagePreviewer zoomImagePreviewer = (ZoomImagePreviewer) ((CoverViewContainer) view).d(ZoomImagePreviewer.class);
        if (zoomImagePreviewer == null) {
            m2.s("MicroMsg.JsApiInsertImagePreviewer", "onInsertView(viewId : %d) failed, targetView is null", Integer.valueOf(i16));
            return;
        }
        w71.t.a(view, jSONObject.optJSONObject("style"));
        w71.d.a(zoomImagePreviewer, jSONObject);
        try {
            if (jSONObject.has("position") && (fArrF = F(jSONObject)) != null) {
                int i17 = (int) fArrF[2];
                int i18 = (int) fArrF[3];
                zoomImagePreviewer.f75941p1 = i17;
                zoomImagePreviewer.f75942q1 = i18;
            }
            if (jSONObject.has("scale")) {
                zoomImagePreviewer.setScale((float) jSONObject.optDouble("scale"));
            }
            if (jSONObject.has("urls")) {
                ArrayList<String> arrayList = new ArrayList<>();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
                if (jSONArrayOptJSONArray != null) {
                    for (int i19 = 0; i19 < jSONArrayOptJSONArray.length(); i19++) {
                        String string = jSONArrayOptJSONArray.get(i19).toString();
                        if (!TextUtils.isEmpty(string)) {
                            arrayList.add(string);
                        }
                    }
                } else {
                    m2.e("MicroMsg.JsApiInsertImagePreviewer", "urls is empty", null);
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                zoomImagePreviewer.setData(arrayList);
            }
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiInsertImagePreviewer", e16, "", new Object[0]);
        }
    }
}
