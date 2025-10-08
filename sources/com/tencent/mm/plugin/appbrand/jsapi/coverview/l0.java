package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class l0 extends c41.h {
    private static final int CTRL_INDEX = 810;
    public static final String NAME = "updateImagePreviewer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        float[] fArrF;
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateImagePreviewer", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        ZoomImagePreviewer zoomImagePreviewer = (ZoomImagePreviewer) ((CoverViewContainer) view).d(ZoomImagePreviewer.class);
        if (zoomImagePreviewer == null) {
            m2.s("MicroMsg.JsApiUpdateImagePreviewer", "the target view(%s) is null", Integer.valueOf(i16));
            return false;
        }
        w71.t.a(view, jSONObject.optJSONObject("style"));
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
            if (!jSONObject.has("urls")) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("urls");
            if (jSONArrayOptJSONArray != null) {
                for (int i19 = 0; i19 < jSONArrayOptJSONArray.length(); i19++) {
                    String string = jSONArrayOptJSONArray.get(i19).toString();
                    if (!TextUtils.isEmpty(string)) {
                        arrayList.add(string);
                    }
                }
            } else {
                m2.e("MicroMsg.JsApiUpdateImagePreviewer", "urls is empty", null);
            }
            if (arrayList.isEmpty()) {
                return true;
            }
            zoomImagePreviewer.f(arrayList);
            return true;
        } catch (JSONException e16) {
            m2.n("MicroMsg.JsApiUpdateImagePreviewer", e16, "", new Object[0]);
            return true;
        }
    }
}
