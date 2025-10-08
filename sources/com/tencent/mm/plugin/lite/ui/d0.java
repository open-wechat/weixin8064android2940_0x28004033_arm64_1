package com.tencent.mm.plugin.lite.ui;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class d0 implements c {

    /* renamed from: a */
    public final /* synthetic */ WxaHalfScreenLiteAppView f135738a;

    public d0(WxaHalfScreenLiteAppView wxaHalfScreenLiteAppView) {
        this.f135738a = wxaHalfScreenLiteAppView;
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("WxaLiteAppDragHalfScreenUI", "onWholeScreen!", null);
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void b(float f16) {
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void c(a type) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            str = "onHide";
        } else if (iOrdinal == 1) {
            str = "onFullScreen";
        } else if (iOrdinal == 2) {
            str = "onShow";
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            str = "onResume";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        ((com.tencent.mm.feature.lite.i) g0Var).xd(this.f135738a.getAppUuid(), 0L, "app.halfScreen.animationEnd", jSONObject);
    }

    @Override // com.tencent.mm.plugin.lite.ui.c
    public void d(a type) throws JSONException {
        String str;
        kotlin.jvm.internal.o.g(type, "type");
        int iOrdinal = type.ordinal();
        if (iOrdinal == 0) {
            str = "onHide";
        } else if (iOrdinal == 1) {
            str = "onFullScreen";
        } else if (iOrdinal == 2) {
            str = "onShow";
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            str = "onResume";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("action", str);
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        ((com.tencent.mm.feature.lite.i) g0Var).xd(this.f135738a.getAppUuid(), 0L, "app.halfScreen.animationStart", jSONObject);
    }
}
