package com.tencent.mm.plugin.appbrand.weishi;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.i1;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class i extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 621;
    public static final String NAME = "showShareActionSheet";

    /* renamed from: g, reason: collision with root package name */
    public i1 f85715g;

    public static void C(i iVar) {
        iVar.getClass();
        try {
            i1 i1Var = iVar.f85715g;
            if (i1Var != null) {
                i1Var.t();
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.JsApiShowShareActionSheet", "hideActionSheet exception:%s", e16);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        h7 h7VarL0 = lVar instanceof c0 ? ((c0) lVar).l0() : lVar instanceof h7 ? (h7) lVar : null;
        if (h7VarL0 == null) {
            m2.e("MicroMsg.JsApiShowShareActionSheet", "fail, page view is null", null);
            lVar.a(i16, o("fail:page don't exist"));
        } else {
            m2.j("MicroMsg.JsApiShowShareActionSheet", "weishi show share action sheet", null);
            h7VarL0.T1().g1(new d(this, h7VarL0));
            lVar.a(i16, o("ok"));
        }
    }
}
