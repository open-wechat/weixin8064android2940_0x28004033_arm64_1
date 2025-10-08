package com.tencent.mm.plugin.appbrand.jsapi.webview;

import android.view.View;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.ja;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class x extends c41.f {
    public static final int CTRL_INDEX = 299;
    public static final String NAME = "removeHTMLWebView";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("htmlId");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c41.f
    public boolean J(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject) {
        h7 page = (h7) tVar;
        ((o) view).destroy();
        kotlin.jvm.internal.o.g(page, "page");
        page.h0(new ja(page, null));
        return true;
    }
}
