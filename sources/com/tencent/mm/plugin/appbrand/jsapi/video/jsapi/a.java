package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import c71.s1;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.media.n;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoWrapper;
import com.tencent.mm.plugin.appbrand.jsapi.video.progressbar.AppBrandVideoViewControlBar;
import com.tencent.mm.plugin.appbrand.jsapi.w;
import com.tencent.mm.plugin.appbrand.jsapi.x;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import l71.p;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class a extends c41.d {
    public static final int CTRL_INDEX = 6;
    public static final String NAME = "insertVideoPlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("videoPlayerId");
    }

    @Override // c41.d
    public View K(t tVar, JSONObject jSONObject) {
        Context context = tVar.getContext();
        AppBrandVideoViewControlBar appBrandVideoViewControlBar = new AppBrandVideoViewControlBar(context);
        AppBrandVideoWrapper appBrandVideoWrapper = new AppBrandVideoWrapper(context, null);
        appBrandVideoWrapper.setVideoFooterView(appBrandVideoViewControlBar);
        String strOptString = jSONObject.optString("playerHint");
        int i16 = 0;
        if (!TextUtils.isEmpty(strOptString)) {
            String[] strArrSplit = strOptString.split(",");
            int length = strArrSplit.length;
            int i17 = 0;
            while (i16 < length) {
                String str = strArrSplit[i16];
                if ("supportSoftDecode".equals(str.trim())) {
                    i17 |= 1;
                } else if ("mp4Only".equals(str.trim())) {
                    i17 |= 2;
                }
                i16++;
            }
            i16 = i17;
        }
        m2.j("MicroMsg.JsApiInsertVideoPlayer", "convertPlayerHint, playerHintStr: %s, playerHint: %d", strOptString, Integer.valueOf(i16));
        appBrandVideoWrapper.setPlayerHint(i16);
        AppBrandVideoView appBrandVideoView = new AppBrandVideoView(context, appBrandVideoWrapper);
        appBrandVideoView.k(appBrandVideoViewControlBar);
        return new CoverViewContainer(context, appBrandVideoView);
    }

    @Override // c41.d
    public void N(final t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        int color;
        s1 s1Var = new s1(i16);
        m2.j("MicroMsg.JsApiInsertVideoPlayer", "%s onInsertView, data: %s", s1Var, jSONObject);
        final AppBrandVideoView appBrandVideoView = (AppBrandVideoView) ((CoverViewContainer) view).d(AppBrandVideoView.class);
        if (appBrandVideoView == null) {
            m2.e("MicroMsg.JsApiInsertVideoPlayer", "%s onInsertView appBrandVideoView null", s1Var);
            return;
        }
        appBrandVideoView.setVideoContext(s1Var);
        boolean zOptBoolean = jSONObject.optBoolean("independent", false);
        final s1 s1Var2 = new s1(i16);
        final c cVar = new c(this);
        final x xVar = new x() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a$$a
            @Override // com.tencent.mm.plugin.appbrand.jsapi.x
            public final void b() {
                appBrandVideoView.r();
            }
        };
        final v vVar = new v() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a$$b
            @Override // com.tencent.mm.plugin.appbrand.jsapi.v
            public final void c() {
                w0 w0VarD = x0.d(tVar.getAppId());
                m2.j("MicroMsg.JsApiInsertVideoPlayer", "%s VideoPlayer enter background, pause type:%s", s1Var2, w0VarD.name());
                AppBrandVideoView appBrandVideoView2 = appBrandVideoView;
                appBrandVideoView2.o("onUIPause, type:%s", w0VarD);
                u1 u1VarI1 = n.f77090e.i1(appBrandVideoView2.f78621p0, appBrandVideoView2.f78638x0);
                appBrandVideoView2.o("onUIPause, autoPauseStrategy: %s", u1VarI1);
                if (u1VarI1.a(appBrandVideoView2.f78641z, w0VarD)) {
                    appBrandVideoView2.f78612f.e();
                } else {
                    appBrandVideoView2.o("onUIPause, should skip ui pause", new Object[0]);
                    appBrandVideoView2.f78640y0 = true;
                }
            }
        };
        final w wVar = new w() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a$$c
            @Override // com.tencent.mm.plugin.appbrand.jsapi.w
            public final void onDestroy() {
                AppBrandVideoView appBrandVideoView2 = appBrandVideoView;
                appBrandVideoView2.o("onUIDestroy", new Object[0]);
                appBrandVideoView2.f();
                cVar.run();
            }
        };
        if (zOptBoolean) {
            final String appId = tVar.getAppId();
            final e eVar = new e(this, vVar, xVar, wVar);
            cVar.f78696d = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a$$d
                @Override // java.lang.Runnable
                public final void run() {
                    x0.e(appId, eVar);
                }
            };
            x0.a(appId, eVar);
        } else {
            cVar.f78696d = new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.a$$e
                @Override // java.lang.Runnable
                public final void run() {
                    t tVar2 = tVar;
                    tVar2.l(xVar);
                    tVar2.r(vVar);
                    tVar2.n(wVar);
                }
            };
            tVar.A(xVar);
            tVar.x(vVar);
            tVar.f(wVar);
        }
        appBrandVideoView.setFullScreenDelegate(new d(this, tVar, zOptBoolean, i16, new b(this, appBrandVideoView)));
        appBrandVideoView.setContentDescription(view.getContext().getString(R.string.f45997ir));
        appBrandVideoView.setMute(jSONObject.optBoolean("muted", false));
        boolean zOptBoolean2 = jSONObject.optBoolean("needEvent", false);
        boolean zOptBoolean3 = jSONObject.optBoolean(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY, false);
        m2.j("MicroMsg.JsApiInsertVideoPlayer", "%s onInsertView autoPlay=%b needEvent=%b", s1Var, Boolean.valueOf(zOptBoolean3), Boolean.valueOf(zOptBoolean2));
        boolean zOptBoolean4 = jSONObject.optBoolean("showDanmuBtn", false);
        boolean zOptBoolean5 = jSONObject.optBoolean("enableDanmu", false);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("danmuList");
        String strOptString = jSONObject.optString(V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT);
        String strOptString2 = jSONObject.optString("poster");
        boolean zOptBoolean6 = jSONObject.optBoolean("showBasicControls", true);
        String strOptString3 = jSONObject.optString("data");
        int iOptInt = jSONObject.optInt(TencentLocation.EXTRA_DIRECTION, -1);
        boolean zOptBoolean7 = jSONObject.optBoolean("loop", false);
        boolean zOptBoolean8 = jSONObject.optBoolean("pageGesture", false);
        boolean zOptBoolean9 = jSONObject.optBoolean("pageGestureInFullscreen", true);
        double dOptDouble = jSONObject.optDouble("initialTime", 0.0d);
        boolean zOptBoolean10 = jSONObject.optBoolean("showProgress", true);
        boolean zOptBoolean11 = jSONObject.optBoolean("showProgressInControlMode", true);
        boolean zOptBoolean12 = jSONObject.optBoolean("showFullScreenBtn", true);
        boolean zOptBoolean13 = jSONObject.optBoolean("showPlayBtn", true);
        boolean zOptBoolean14 = jSONObject.optBoolean("showCenterPlayBtn", true);
        boolean zOptBoolean15 = jSONObject.optBoolean("showPoster", false);
        boolean zOptBoolean16 = jSONObject.optBoolean("enableProgressGesture", true);
        String strOptString4 = jSONObject.optString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "default");
        boolean zOptBoolean17 = jSONObject.optBoolean("showMuteBtn", false);
        String strOptString5 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE, "");
        boolean zOptBoolean18 = jSONObject.optBoolean("showControlProgress", true);
        String strOptString6 = jSONObject.optString("playBtnPosition", "bottom");
        boolean zOptBoolean19 = jSONObject.optBoolean("enablePlayGesture", false);
        boolean zOptBoolean20 = jSONObject.optBoolean("autoPauseIfNavigate", true);
        boolean zOptBoolean21 = jSONObject.optBoolean("autoPauseIfOpenNative", true);
        long jOptLong = jSONObject.optLong("bufferDuration", 10L) * 1000;
        if (jOptLong <= 0) {
            jOptLong = 10000;
        }
        String strOptString7 = jSONObject.optString("backgroundColor");
        appBrandVideoView.setComponent(tVar);
        appBrandVideoView.setCookieData(strOptString3);
        appBrandVideoView.setIsShowBasicControls(zOptBoolean6);
        appBrandVideoView.v(strOptString2, strOptString);
        appBrandVideoView.setFullScreenDirection(iOptInt);
        appBrandVideoView.setObjectFit(strOptString);
        appBrandVideoView.setLoop(zOptBoolean7);
        appBrandVideoView.setPageGesture(zOptBoolean8);
        appBrandVideoView.setPageGestureInFullscreen(zOptBoolean9);
        try {
            appBrandVideoView.setVideoPlayerId(jSONObject.getInt("videoPlayerId"));
        } catch (JSONException e16) {
            m2.e("MicroMsg.JsApiInsertVideoPlayer", "inflateView setVideoPlayerId exp=%s", e16);
        }
        appBrandVideoView.setAutoPlay(zOptBoolean3);
        appBrandVideoView.setShowDanmakuBtn(zOptBoolean4);
        appBrandVideoView.setDanmakuEnable(zOptBoolean5);
        appBrandVideoView.setDanmakuItemList(jSONArrayOptJSONArray);
        appBrandVideoView.setInitialTime(dOptDouble);
        appBrandVideoView.setShowControlProgress(zOptBoolean18);
        appBrandVideoView.setShowProgress(zOptBoolean10);
        appBrandVideoView.setShowProgressBarInControlMode(zOptBoolean11);
        appBrandVideoView.setShowFullScreenBtn(zOptBoolean12);
        appBrandVideoView.setShowPlayBtn(zOptBoolean13);
        appBrandVideoView.setShowCenterPlayBtn(zOptBoolean14);
        appBrandVideoView.setShowPoster(zOptBoolean15);
        appBrandVideoView.g(zOptBoolean16);
        if (strOptString4.equalsIgnoreCase("default")) {
            appBrandVideoView.setVideoSource(0);
        } else {
            appBrandVideoView.setVideoSource(1);
        }
        appBrandVideoView.setShowMuteBtn(zOptBoolean17);
        appBrandVideoView.setTitle(strOptString5);
        appBrandVideoView.setPlayBtnPosition(strOptString6);
        appBrandVideoView.setEnablePlayGesture(zOptBoolean19);
        appBrandVideoView.setAutoPauseIfNavigate(zOptBoolean20);
        appBrandVideoView.setAutoPauseIfOpenNative(zOptBoolean21);
        appBrandVideoView.setMinBufferDuration(jOptLong);
        if (!TextUtils.isEmpty(strOptString7)) {
            if (ConstantsKinda.INTENT_LITEAPP_TRANSPARENT.equals(strOptString7)) {
                color = 0;
            } else {
                try {
                    color = Color.parseColor(strOptString7);
                } catch (IllegalArgumentException unused) {
                    color = -16777216;
                }
            }
            appBrandVideoView.setBackgroundColor(color);
        }
        if (zOptBoolean2) {
            appBrandVideoView.setCallback(new p(appBrandVideoView, tVar));
        }
        int iOptInt2 = jSONObject.optInt("duration", -1);
        String strOptString8 = jSONObject.optString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH);
        boolean zOptBoolean22 = jSONObject.optBoolean("live", false);
        m2.j("MicroMsg.JsApiInsertVideoPlayer", "%s onInsertView filePath=%s live=%b", s1Var, strOptString8, Boolean.valueOf(zOptBoolean22));
        appBrandVideoView.w(strOptString8, zOptBoolean22, iOptInt2);
    }
}
