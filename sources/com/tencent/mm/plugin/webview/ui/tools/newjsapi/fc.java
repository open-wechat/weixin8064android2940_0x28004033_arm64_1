package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class fc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ WebViewUI f175978d;

    /* renamed from: e */
    public final /* synthetic */ String f175979e;

    /* renamed from: f */
    public final /* synthetic */ String f175980f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(WebViewUI webViewUI, String str, String str2) {
        super(1);
        this.f175978d = webViewUI;
        this.f175979e = str;
        this.f175980f = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String path = (String) obj;
        kotlin.jvm.internal.o.g(path, "path");
        gj4.m mVar = this.f175978d.f173806x0;
        oh5.l lVar = new oh5.l("type", "emoticon");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("md5", this.f175979e);
        jSONObject.put("emojiInfo", this.f175980f);
        jSONObject.put(ConstantsKinda.INTENT_LITEAPP_PATH, path);
        mVar.L(ph5.c1.k(lVar, new oh5.l("data", jSONObject.toString())));
        return oh5.f0.f319900a;
    }
}
