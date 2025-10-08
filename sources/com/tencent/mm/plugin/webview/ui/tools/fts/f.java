package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174380d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f174381e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174382f;

    public f(BaseSOSWebViewUI baseSOSWebViewUI, int i16, boolean z16) {
        this.f174382f = baseSOSWebViewUI;
        this.f174380d = i16;
        this.f174381e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174382f;
        if (baseSOSWebViewUI.e9() != null) {
            HashMap map = new HashMap();
            if (baseSOSWebViewUI.O9() != 0) {
                map.put("sugClickType", Integer.valueOf(baseSOSWebViewUI.O9()));
                map.put("sugId", baseSOSWebViewUI.P9());
            }
            map.put("fromRecommendSearchQuery", Integer.valueOf(this.f174380d));
            map.put("isFromVoice", Boolean.valueOf(baseSOSWebViewUI.P3));
            map.put("isKeyboard", Boolean.valueOf(this.f174381e));
            gj4.m mVarE9 = baseSOSWebViewUI.e9();
            String strR9 = baseSOSWebViewUI.R9();
            String strN9 = baseSOSWebViewUI.N9();
            JSONArray jSONArrayQ9 = baseSOSWebViewUI.Q9();
            mVarE9.getClass();
            HashMap map2 = new HashMap();
            map2.putAll(map);
            map2.put("query", strR9);
            map2.put("custom", strN9);
            map2.put("tagList", jSONArrayQ9);
            mVarE9.g0("onSearchInputConfirm", map2, null);
            if (TextUtils.isEmpty(baseSOSWebViewUI.N9())) {
                return;
            }
            mh4.e2.i(baseSOSWebViewUI.L3, baseSOSWebViewUI.f174290r3, baseSOSWebViewUI.f174291s3, true, baseSOSWebViewUI.N9(), baseSOSWebViewUI.N3);
        }
    }
}
