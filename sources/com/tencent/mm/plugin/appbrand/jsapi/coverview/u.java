package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.page.ba;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import nt0.i2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class u extends c41.d {
    private static final int CTRL_INDEX = 253;
    public static final String NAME = "insertImageView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("viewId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        xd1.a eVar;
        Context f139119d = tVar.getF139119d();
        if (uc.f.a(xd1.b.class) != null) {
            com.tencent.mm.plugin.appbrand.luggage.customize.i0 i0Var = (com.tencent.mm.plugin.appbrand.luggage.customize.i0) ((xd1.b) uc.f.a(xd1.b.class));
            i0Var.getClass();
            eVar = new com.tencent.mm.plugin.appbrand.luggage.customize.h0(i0Var, f139119d);
        } else {
            eVar = null;
        }
        if (eVar == null) {
            m2.e("MicroMsg.JsApiInsertImageView", "view is null, may not support IGifCoverViewFactory.", null);
            eVar = new xd1.e(f139119d);
        }
        eVar.setScaleType(ImageView.ScaleType.FIT_XY);
        return new CoverViewContainer(f139119d, eVar.getView());
    }

    @Override // c41.d
    public void N(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) throws JSONException, IOException {
        u uVar;
        CoverViewContainer coverViewContainer;
        CoverViewContainer coverViewContainer2 = (CoverViewContainer) view;
        xd1.a aVar = (xd1.a) coverViewContainer2.d(xd1.a.class);
        if (aVar == null) {
            m2.s("MicroMsg.JsApiInsertImageView", "onInsertView(viewId : %d) failed, targetView is null", Integer.valueOf(i16));
            return;
        }
        boolean zOptBoolean = jSONObject.optBoolean("clickable");
        boolean zOptBoolean2 = jSONObject.optBoolean("gesture");
        boolean zOptBoolean3 = jSONObject.optBoolean("draggable", false);
        boolean zOptBoolean4 = jSONObject.optBoolean("transEvt");
        String strOptString = jSONObject.optString("sendTo", "appservice");
        String strE = ys4.c.e(jSONObject, "data");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
        i2 i2VarB = tVar.q(jSONObject.optBoolean("independent", false)).b(i16, true);
        i2VarB.i("data", strE);
        i2VarB.i("sendTo", strOptString);
        i2VarB.i("transEvt", Boolean.valueOf(zOptBoolean4));
        i2VarB.i("clickable", Boolean.valueOf(zOptBoolean));
        aVar.setKeyValueSet(i2VarB);
        w71.t.a(view, jSONObjectOptJSONObject);
        w71.j.a(tVar, i16, aVar, jSONObject, new f(i16, i2VarB, tVar));
        w71.d.a(aVar.getView(), jSONObject);
        boolean zQ = false;
        boolean zOptBoolean5 = jSONObject.optBoolean("independent", false);
        int iL = -1;
        if (zOptBoolean5) {
            int iOptInt = jSONObject.optInt("parentId", 0);
            if (iOptInt != 0) {
                zQ = ((ba) tVar.q(zOptBoolean5)).q(iOptInt);
                iL = ((ba) tVar.q(zOptBoolean5)).l(iOptInt);
            }
            i2VarB.k("sendTo", "appservice");
        }
        m2.j("MicroMsg.JsApiInsertImageView", "clickable:%b, gesture:%b, draggable:%b\uff0c independent:%b, isParentCanDrag:%b", Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean5), Boolean.valueOf(zQ));
        if (zOptBoolean5 && (zQ || zOptBoolean3)) {
            m2.j("MicroMsg.JsApiInsertImageView", "CoverViewContainer setOnClickListener", null);
            if (zOptBoolean) {
                coverViewContainer = coverViewContainer2;
                coverViewContainer.f75914q = i16;
                coverViewContainer.f75915r = iL;
                coverViewContainer.setIsInterceptEvent(true);
                uVar = this;
                coverViewContainer.setOnCustomerClickListener(new p(uVar, i2VarB, tVar));
            } else {
                uVar = this;
                coverViewContainer = coverViewContainer2;
            }
            coverViewContainer.setDragEventCallback(new q(uVar, i2VarB, tVar));
        } else {
            uVar = this;
            m2.j("MicroMsg.JsApiInsertImageView", "targetView setOnClickListener", null);
            aVar.getView().setOnClickListener(new r(uVar, i2VarB, tVar));
            aVar.getView().setClickable(zOptBoolean);
        }
        m2.j("MicroMsg.JsApiInsertImageView", "clickable:%b, gesture:%b, draggable:%b", Boolean.valueOf(zOptBoolean), Boolean.valueOf(zOptBoolean2), Boolean.valueOf(zOptBoolean3));
        if (zOptBoolean || !zOptBoolean2 || zOptBoolean3) {
            return;
        }
        view.setDuplicateParentStateEnabled(true);
        aVar.getView().setDuplicateParentStateEnabled(true);
        aVar.getView().setOnTouchListener(new s(uVar, i2VarB, tVar, i16));
    }
}
