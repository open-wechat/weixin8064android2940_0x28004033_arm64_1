package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m0 extends c41.h {
    private static final int CTRL_INDEX = 254;
    public static final String NAME = "updateImageView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.h
    public boolean K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException, IOException {
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateImageView", "the view(%s) is not a instance of CoverViewContainer", Integer.valueOf(i16));
            return false;
        }
        xd1.a aVar = (xd1.a) ((CoverViewContainer) view).d(xd1.a.class);
        if (aVar == null) {
            m2.s("MicroMsg.JsApiUpdateImageView", "the target view(%s) is null", Integer.valueOf(i16));
            return false;
        }
        w71.t.a(view, jSONObject.optJSONObject("style"));
        w71.j.a(tVar, i16, aVar, jSONObject, new f(i16, aVar.getKeyValueSet(), tVar));
        return true;
    }
}
