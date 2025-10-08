package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSBaseWebViewUI f174389e;

    public f1(FTSBaseWebViewUI fTSBaseWebViewUI, int i16) {
        this.f174389e = fTSBaseWebViewUI;
        this.f174388d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        int i16;
        if (this.f174389e.f173806x0 != null) {
            JSONObject jSONObject = new JSONObject();
            String strN9 = this.f174389e.N9();
            if (x8.K0(strN9)) {
                strN9 = this.f174389e.f174232o4.getFtsEditText().getRecommendSearchHint();
                ((rd5.t0) rd5.t0.f344539d).B(new e1(this));
                i16 = 1;
            } else {
                i16 = 0;
            }
            if (x8.K0(strN9)) {
                return;
            }
            try {
                jSONObject.put("query", strN9);
                jSONObject.put("custom", this.f174389e.L9());
                jSONObject.put("tagList", this.f174389e.M9());
                jSONObject.put("isBackButtonClick", this.f174388d);
                jSONObject.put("type", this.f174389e.f174235r4);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f174389e.f174237t4);
                jSONObject.put("isHomePage", 0);
                jSONObject.put("fromRecommendSearchQuery", i16);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSBaseWebViewUI", e16, "", new Object[0]);
            }
            this.f174389e.f173806x0.c0(jSONObject);
            if (TextUtils.isEmpty(this.f174389e.L9())) {
                return;
            }
            FTSBaseWebViewUI fTSBaseWebViewUI = this.f174389e;
            mh4.e2.i(fTSBaseWebViewUI.f174237t4, fTSBaseWebViewUI.f174290r3, fTSBaseWebViewUI.f174291s3, fTSBaseWebViewUI.N3 == 0, fTSBaseWebViewUI.L9(), this.f174389e.f174235r4);
        }
    }
}
