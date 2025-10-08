package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f174348d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FTSWeAppBaseWebViewUI f174349e;

    public b4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI, int i16) {
        this.f174349e = fTSWeAppBaseWebViewUI;
        this.f174348d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        int i16;
        if (this.f174349e.f173806x0 != null) {
            JSONObject jSONObject = new JSONObject();
            String strN9 = this.f174349e.N9();
            if (x8.K0(strN9)) {
                strN9 = this.f174349e.f174277o4.getFtsEditText().getRecommendSearchHint();
                ((rd5.t0) rd5.t0.f344539d).B(new a4(this));
                i16 = 1;
            } else {
                i16 = 0;
            }
            if (x8.K0(strN9)) {
                return;
            }
            try {
                jSONObject.put("query", strN9);
                jSONObject.put("custom", this.f174349e.L9());
                jSONObject.put("tagList", this.f174349e.M9());
                jSONObject.put("isBackButtonClick", this.f174348d);
                jSONObject.put("type", this.f174349e.f174280r4);
                jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f174349e.f174282t4);
                jSONObject.put("isHomePage", 0);
                jSONObject.put("fromRecommendSearchQuery", i16);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.FTSWeAppBaseWebViewUI", e16, "", new Object[0]);
            }
            this.f174349e.f173806x0.c0(jSONObject);
            if (TextUtils.isEmpty(this.f174349e.L9())) {
                return;
            }
            FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI = this.f174349e;
            mh4.e2.i(fTSWeAppBaseWebViewUI.f174282t4, fTSWeAppBaseWebViewUI.f174290r3, fTSWeAppBaseWebViewUI.f174291s3, fTSWeAppBaseWebViewUI.N3 == 0, fTSWeAppBaseWebViewUI.L9(), this.f174349e.f174280r4);
        }
    }
}
