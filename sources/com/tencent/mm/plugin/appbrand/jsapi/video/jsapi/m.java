package com.tencent.mm.plugin.appbrand.jsapi.video.jsapi;

import android.view.View;
import c71.s1;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.map.geolocation.sapp.TencentLocation;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import l71.p;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class m extends c41.h {
    private static final int CTRL_INDEX = 87;
    public static final String NAME = "updateVideoPlayer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.optInt("videoPlayerId");
    }

    @Override // c41.h
    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) throws JSONException {
        s1 s1Var = new s1(i16);
        m2.j("MicroMsg.JsApiUpdateVideoPlayer", "%s onUpdateView, data: %s", s1Var, jSONObject);
        if (!(view instanceof CoverViewContainer)) {
            m2.s("MicroMsg.JsApiUpdateVideoPlayer", "%s view is not a instance of CoverViewContainer", s1Var);
            return false;
        }
        AppBrandVideoView appBrandVideoView = (AppBrandVideoView) ((CoverViewContainer) view).d(AppBrandVideoView.class);
        if (appBrandVideoView == null) {
            m2.e("MicroMsg.JsApiUpdateVideoPlayer", "%s view not AppBrandVideoView", s1Var);
            return false;
        }
        try {
            if (jSONObject.has("showDanmuBtn")) {
                appBrandVideoView.setShowDanmakuBtn(jSONObject.getBoolean("showDanmuBtn"));
            }
        } catch (JSONException e16) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showDanmuBtn", e16.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("danmuList")) {
                appBrandVideoView.setDanmakuItemList(jSONObject.getJSONArray("danmuList"));
            }
        } catch (JSONException e17) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "danmuList", e17.getLocalizedMessage());
        }
        String string = null;
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT)) {
                string = jSONObject.getString(V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT);
                appBrandVideoView.setObjectFit(string);
            }
        } catch (JSONException e18) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", V2TXJSAdapterConstants.PLAYER_KEY_OBJECTFIT, e18.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY)) {
                appBrandVideoView.setAutoPlay(jSONObject.getBoolean(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY));
            }
        } catch (JSONException e19) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY, e19.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showBasicControls")) {
                appBrandVideoView.setIsShowBasicControls(jSONObject.getBoolean("showBasicControls"));
            }
        } catch (JSONException e26) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showBasicControls", e26.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("poster")) {
                appBrandVideoView.v(jSONObject.getString("poster"), string);
            }
        } catch (JSONException e27) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "poster", e27.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(TencentLocation.EXTRA_DIRECTION)) {
                appBrandVideoView.setFullScreenDirection(jSONObject.getInt(TencentLocation.EXTRA_DIRECTION));
            }
        } catch (Exception e28) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", TencentLocation.EXTRA_DIRECTION, e28.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("muted")) {
                appBrandVideoView.setMute(jSONObject.getBoolean("muted"));
            }
        } catch (JSONException e29) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "muted", e29.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("loop")) {
                appBrandVideoView.setLoop(jSONObject.getBoolean("loop"));
            }
        } catch (JSONException e36) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "loop", e36.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("data")) {
                appBrandVideoView.setCookieData(jSONObject.getString("data"));
            }
        } catch (JSONException e37) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "data", e37.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("pageGesture")) {
                appBrandVideoView.setPageGesture(jSONObject.getBoolean("pageGesture"));
            }
        } catch (JSONException e38) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "pageGesture", e38.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("pageGestureInFullscreen")) {
                appBrandVideoView.setPageGestureInFullscreen(jSONObject.getBoolean("pageGestureInFullscreen"));
            }
        } catch (JSONException e39) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "pageGestureInFullscreen", e39.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showControlProgress")) {
                appBrandVideoView.setShowControlProgress(jSONObject.getBoolean("showControlProgress"));
            }
        } catch (JSONException e46) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showControlProgress", e46.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showProgress")) {
                appBrandVideoView.setShowProgress(jSONObject.getBoolean("showProgress"));
            }
        } catch (JSONException e47) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showProgress", e47.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showProgressInControlMode")) {
                appBrandVideoView.setShowProgressBarInControlMode(jSONObject.getBoolean("showProgressInControlMode"));
            }
        } catch (JSONException e48) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showProgressInControlMode", e48.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showFullScreenBtn")) {
                appBrandVideoView.setShowFullScreenBtn(jSONObject.getBoolean("showFullScreenBtn"));
            }
        } catch (JSONException e49) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showFullScreenBtn", e49.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showPlayBtn")) {
                appBrandVideoView.setShowPlayBtn(jSONObject.getBoolean("showPlayBtn"));
            }
        } catch (JSONException e56) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showPlayBtn", e56.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showCenterPlayBtn")) {
                appBrandVideoView.setShowCenterPlayBtn(jSONObject.getBoolean("showCenterPlayBtn"));
            }
        } catch (JSONException e57) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showCenterPlayBtn", e57.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showPoster")) {
                appBrandVideoView.setShowPoster(jSONObject.getBoolean("showPoster"));
            }
        } catch (JSONException e58) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showPoster", e58.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("enableProgressGesture")) {
                appBrandVideoView.g(jSONObject.getBoolean("enableProgressGesture"));
            }
        } catch (JSONException e59) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "enableProgressGesture", e59.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("duration")) {
                appBrandVideoView.setDuration(jSONObject.getInt("duration"));
            }
        } catch (JSONException e66) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "disableScroll", e66.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("hide") && jSONObject.getBoolean("hide")) {
                m2.j("MicroMsg.JsApiUpdateVideoPlayer", "%s onUpdateView hide stop", s1Var);
                appBrandVideoView.y();
            }
        } catch (JSONException e67) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "hide", e67.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("initialTime")) {
                appBrandVideoView.setInitialTime(jSONObject.getInt("initialTime"));
            }
        } catch (JSONException e68) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "initialTime", e68.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("needEvent")) {
                if (jSONObject.getBoolean("needEvent")) {
                    if (!(appBrandVideoView.C != null)) {
                        appBrandVideoView.setCallback(new p(appBrandVideoView, tVar));
                    }
                } else {
                    appBrandVideoView.setCallback(null);
                }
            }
        } catch (JSONException e69) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "needEvent", e69.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("showMuteBtn")) {
                appBrandVideoView.setShowMuteBtn(jSONObject.getBoolean("showMuteBtn"));
            }
        } catch (JSONException e76) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "showMuteBtn", e76.getLocalizedMessage());
        }
        try {
            if (jSONObject.has(FFmpegMetadataRetriever.METADATA_KEY_TITLE)) {
                appBrandVideoView.setTitle(jSONObject.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE));
            }
        } catch (JSONException e77) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", FFmpegMetadataRetriever.METADATA_KEY_TITLE, e77.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("playBtnPosition")) {
                appBrandVideoView.setPlayBtnPosition(jSONObject.getString("playBtnPosition"));
            }
        } catch (JSONException e78) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "playBtnPosition", e78.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("enablePlayGesture")) {
                appBrandVideoView.setEnablePlayGesture(jSONObject.getBoolean("enablePlayGesture"));
            }
        } catch (JSONException e79) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "enablePlayGesture", e79.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("autoPauseIfOpenNative")) {
                appBrandVideoView.setAutoPauseIfOpenNative(jSONObject.getBoolean("autoPauseIfOpenNative"));
            }
        } catch (JSONException e86) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "autoPauseIfOpenNative", e86.getLocalizedMessage());
        }
        try {
            if (jSONObject.has("autoPauseIfNavigate")) {
                appBrandVideoView.setAutoPauseIfNavigate(jSONObject.getBoolean("autoPauseIfNavigate"));
            }
        } catch (JSONException e87) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", "autoPauseIfNavigate", e87.getLocalizedMessage());
        }
        try {
            if (!jSONObject.has(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH)) {
                return true;
            }
            appBrandVideoView.w(jSONObject.getString(AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH), jSONObject.optBoolean("live"), jSONObject.optInt("duration"));
            return true;
        } catch (JSONException e88) {
            m2.j("MicroMsg.JsApiUpdateVideoPlayer", "onUpdateView param=%s exp=%s", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, e88.getLocalizedMessage());
            return true;
        }
    }
}
