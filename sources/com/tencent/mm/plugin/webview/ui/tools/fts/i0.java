package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class i0 implements mh4.w1 {

    /* renamed from: a */
    public final /* synthetic */ BaseSearchWebViewUI f174428a;

    public i0(BaseSearchWebViewUI baseSearchWebViewUI) {
        this.f174428a = baseSearchWebViewUI;
    }

    public void a(int i16, int i17) {
        BaseSearchWebViewUI baseSearchWebViewUI = this.f174428a;
        if (baseSearchWebViewUI.e9() != null) {
            gj4.m mVarE9 = baseSearchWebViewUI.e9();
            if (!mVarE9.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchActionSheetClick fail, not ready", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchActionSheetClick success, ready", null);
            HashMap map = new HashMap();
            map.put(oa.b.INDEX, Integer.valueOf(i16));
            map.put("actionSheetId", Integer.valueOf(i17));
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.v0(mVarE9, gj4.x2.c("onSearchActionSheetClick", map, mVarE9.f247439q, mVarE9.f247440r)));
        }
    }
}
