package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.i2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class e0 extends c41.d {
    private static final int CTRL_INDEX = 253;
    public static final String NAME = "insertTextView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        Context f139119d = tVar.getF139119d();
        return new CoverViewContainer(f139119d, new com.tencent.mm.plugin.appbrand.widget.s(f139119d));
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        boolean zQ;
        int iL;
        e0 e0Var;
        com.tencent.mm.plugin.appbrand.widget.s sVar;
        CoverViewContainer coverViewContainer;
        int iOptInt;
        CoverViewContainer coverViewContainer2 = (CoverViewContainer) view;
        com.tencent.mm.plugin.appbrand.widget.s sVar2 = (com.tencent.mm.plugin.appbrand.widget.s) coverViewContainer2.d(com.tencent.mm.plugin.appbrand.widget.s.class);
        if (sVar2 == null) {
            m2.s("MicroMsg.JsApiInsertTextView", "onInsertView(viewId : %d) failed, targetView is null", Integer.valueOf(i16));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("clickable");
        boolean zOptBoolean2 = jSONObject.optBoolean("transEvt");
        boolean zOptBoolean3 = jSONObject.optBoolean("gesture");
        boolean zOptBoolean4 = jSONObject.optBoolean("draggable", false);
        String strOptString = jSONObject.optString("sendTo", "appservice");
        String strE = ys4.c.e(jSONObject, "data");
        w71.j.b(sVar2, jSONObject.optJSONObject("label"));
        w71.d.a(sVar2, jSONObject);
        w71.t.a(view, jSONObject.optJSONObject("style"));
        i2 i2VarB = tVar.q(jSONObject.optBoolean("independent", false)).b(i16, true);
        i2VarB.i("data", strE);
        i2VarB.i("sendTo", strOptString);
        i2VarB.i("transEvt", Boolean.valueOf(zOptBoolean2));
        i2VarB.i("clickable", Boolean.valueOf(zOptBoolean));
        boolean zOptBoolean5 = jSONObject.optBoolean("independent", false);
        if (!zOptBoolean5 || (iOptInt = jSONObject.optInt("parentId", 0)) == 0) {
            zQ = false;
            iL = -1;
        } else {
            zQ = ((ba) tVar.q(zOptBoolean5)).q(iOptInt);
            iL = ((ba) tVar.q(zOptBoolean5)).l(iOptInt);
        }
        m2.j("MicroMsg.JsApiInsertTextView", "clickable:%b, gesture:%b, draggable:%b\uff0c independent:%b, isParentCanDrag:%b", Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean4), Boolean.valueOf(zOptBoolean5), Boolean.valueOf(zQ));
        if (zOptBoolean5 && (zQ || zOptBoolean4)) {
            m2.j("MicroMsg.JsApiInsertTextView", "CoverViewContainer setOnClickListener", null);
            if (zOptBoolean) {
                coverViewContainer = coverViewContainer2;
                coverViewContainer.f75914q = i16;
                coverViewContainer.f75915r = iL;
                coverViewContainer.setIsInterceptEvent(true);
                e0Var = this;
                coverViewContainer.setOnCustomerClickListener(new y(e0Var, i2VarB, tVar));
            } else {
                e0Var = this;
                coverViewContainer = coverViewContainer2;
            }
            coverViewContainer.setDragEventCallback(new z(e0Var, i2VarB, tVar));
            sVar = sVar2;
        } else {
            e0Var = this;
            m2.j("MicroMsg.JsApiInsertTextView", "targetView setOnClickListener", null);
            sVar = sVar2;
            sVar.setOnClickListener(new a0(e0Var, i2VarB, tVar));
            sVar.setClickable(zOptBoolean);
        }
        if (zOptBoolean || !zOptBoolean3 || zOptBoolean4) {
            return;
        }
        view.setDuplicateParentStateEnabled(true);
        sVar.setDuplicateParentStateEnabled(true);
        sVar.setOnTouchListener(new b0(e0Var, i2VarB, tVar, i16));
    }
}
