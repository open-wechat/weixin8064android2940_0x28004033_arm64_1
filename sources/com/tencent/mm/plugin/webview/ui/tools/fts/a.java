package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONException;

/* loaded from: classes13.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f174309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseSOSWebViewUI f174310e;

    public a(BaseSOSWebViewUI baseSOSWebViewUI, f0 f0Var) {
        this.f174310e = baseSOSWebViewUI;
        this.f174309d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        BaseSOSWebViewUI baseSOSWebViewUI = this.f174310e;
        if (baseSOSWebViewUI.e9() != null) {
            baseSOSWebViewUI.W9();
            f0 f0Var = this.f174309d;
            baseSOSWebViewUI.N3 = f0Var.f174386d;
            baseSOSWebViewUI.Y9();
            HashMap map = new HashMap();
            map.put("isBackButtonClick", "1");
            map.put("custom", baseSOSWebViewUI.N9());
            baseSOSWebViewUI.e9().b0(baseSOSWebViewUI.R9(), baseSOSWebViewUI.N9(), baseSOSWebViewUI.Q9(), 1, f0Var.f174387e);
            if (TextUtils.isEmpty(baseSOSWebViewUI.N9())) {
                return;
            }
            mh4.e2.i(baseSOSWebViewUI.K3, baseSOSWebViewUI.f174290r3, baseSOSWebViewUI.f174291s3, true, baseSOSWebViewUI.N9(), baseSOSWebViewUI.M3);
        }
    }
}
