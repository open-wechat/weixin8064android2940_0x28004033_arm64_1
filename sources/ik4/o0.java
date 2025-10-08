package ik4;

import android.graphics.Bitmap;
import com.tencent.mm.pluginsdk.ui.tools.q8;
import com.tencent.mm.pluginsdk.ui.tools.r8;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.WebView;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public final class o0 extends ti4.r {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f270655b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t0 f270656c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f270657d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(g0 g0Var, t0 t0Var, r0 r0Var) {
        super(0);
        this.f270655b = g0Var;
        this.f270656c = t0Var;
        this.f270657d = r0Var;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView view, String str) {
        kotlin.jvm.internal.o.g(view, "view");
        m6 m6Var = z8.f181549a;
        if (!ue.a0.d(str, "weixin://private/setresult/")) {
            return false;
        }
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "handleUrl %s ,view %s", str, view.toString());
        this.f270657d.evaluateJavascript("javascript:WeixinJSBridge._continueSetResult()", n0.f270651a);
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        String strD;
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "onPageFinished " + str, null);
        g0 g0Var = this.f270655b;
        if (g0Var.f270631b == 2) {
            g0Var.f270636g.set(true);
            return;
        }
        t0 t0Var = this.f270656c;
        t0Var.getClass();
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "loadJavaScript", null);
        try {
            strD = x8.d(a3.f181960a.getAssets().open("jsapi/wxjs.js"));
        } catch (Exception e16) {
            m2.n("MicroMsg.WebSearch.WebSearchPreloadLogic", e16, "", new Object[0]);
            strD = null;
        }
        j0 j0Var = new j0(t0Var);
        r0 r0Var = this.f270657d;
        r0Var.evaluateJavascript("javascript:" + strD, j0Var);
        StringBuilder sb6 = new StringBuilder("javascript:WeixinJSBridge._handleMessageFromWeixin(");
        h0 h0Var = i0.f270639a;
        HashMap map = new HashMap();
        map.put("webview_type", "1");
        map.put("init_url", t0Var.f270680a);
        map.put("init_font_size", "1");
        sb6.append(h0Var.a("sys:init", map));
        sb6.append(')');
        r0Var.evaluateJavascript(sb6.toString(), new k0(t0Var));
        r0Var.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + h0Var.a("sys:bridged", null) + ')', new l0(t0Var));
        StringBuilder sb7 = new StringBuilder("javascript:WeixinJSBridge._handleMessageFromWeixin(");
        HashMap map2 = new HashMap();
        LinkedList linkedList = new LinkedList();
        linkedList.add("menu:share:timeline");
        linkedList.add("menu:share:appmessage");
        linkedList.add("menu:share:weiboApp");
        linkedList.add("menu:share:QZone");
        linkedList.add("menu:share:qq");
        linkedList.add("onVoiceRecordEnd");
        linkedList.add("onVoicePlayBegin");
        linkedList.add("onVoicePlayEnd");
        linkedList.add("onLocalImageUploadProgress");
        linkedList.add("onImageDownloadProgress");
        linkedList.add("onVoiceUploadProgress");
        linkedList.add("onVoiceDownloadProgress");
        linkedList.add("onVideoUploadProgress");
        linkedList.add("onMediaFileUploadProgress");
        linkedList.add("menu:setfont");
        linkedList.add("menu:share:weibo");
        linkedList.add("menu:share:email");
        linkedList.add("wxdownload:state_change");
        linkedList.add("wxdownload:progress_change");
        linkedList.add("hdOnDeviceStateChanged");
        linkedList.add("activity:state_change");
        linkedList.add("onWXDeviceBluetoothStateChange");
        linkedList.add("onWXDeviceLanStateChange");
        linkedList.add("onWXDeviceBindStateChange");
        linkedList.add("onReceiveDataFromWXDevice");
        linkedList.add("onScanWXDeviceResult");
        linkedList.add("onWXDeviceStateChange");
        linkedList.add("onNfcTouch");
        linkedList.add("onBeaconMonitoring");
        linkedList.add("onBeaconsInRange");
        linkedList.add("menu:custom");
        linkedList.add("onSearchWAWidgetOpenApp");
        linkedList.add("onSearchDataReady");
        linkedList.add("onClientNavAction");
        linkedList.add("onNavBarShadowManuallyHidden");
        linkedList.add("onGetVertSearchEntriesData");
        linkedList.add("onChatSearchDataReady");
        linkedList.add("onSearchHistoryReady");
        linkedList.add("onSearchWAWidgetOnTapCallback");
        linkedList.add("onSearchImageListReady");
        linkedList.add("onTeachSearchDataReady");
        linkedList.add("onSearchGuideDataReady");
        linkedList.add("onSearchInputChange");
        linkedList.add("onSearchInputConfirm");
        linkedList.add("onSearchSuggestionDataReady");
        linkedList.add("onMusicStatusChanged");
        linkedList.add("onStreamVoiceInputStatus");
        linkedList.add("switchToTabSearch");
        linkedList.add("onVideoPlayerCallback");
        linkedList.add("onDeviceMotionFired");
        linkedList.add("onCurrentLocationReady");
        linkedList.add("onSelectContact");
        linkedList.add("onSearchWAWidgetAttrChanged");
        linkedList.add("onSearchWAWidgetReloadData");
        linkedList.add("onSearchWAWidgetReloadDataFinish");
        linkedList.add("onSearchWAWidgetStateChange");
        linkedList.add("onSearchWAWidgetDataPush");
        linkedList.add("emoticonIsChosen");
        linkedList.add("onSimilarEmoticonReady");
        linkedList.add("onSearchWebQueryReady");
        linkedList.add("onPullDownRefresh");
        linkedList.add("onPageStateChange");
        linkedList.add("onGetKeyboardHeight");
        linkedList.add(d51.d.NAME);
        linkedList.add("onAddShortcutStatus");
        linkedList.add("onFocusSearchInput");
        linkedList.add("onGetA8KeyUrl");
        linkedList.add("deleteAccountSuccess");
        linkedList.add("onGetMsgProofItems");
        linkedList.add("WNJSHandlerInsert");
        linkedList.add("WNJSHandlerMultiInsert");
        linkedList.add("WNJSHandlerExportData");
        linkedList.add("WNJSHandlerHeaderAndFooterChange");
        linkedList.add("WNJSHandlerEditableChange");
        linkedList.add("WNJSHandlerEditingChange");
        linkedList.add("WNJSHandlerSaveSelectionRange");
        linkedList.add("WNJSHandlerLoadSelectionRange");
        linkedList.add("onCustomGameMenuClicked");
        linkedList.add("onNewlifeFeedStatusChanged");
        linkedList.add("onTingAudioStateChanged");
        linkedList.add("onFinderViewEvent");
        linkedList.add("onShareResult");
        linkedList.add("onShareButtonClick");
        linkedList.addAll(ph5.c0.i("onBrightnessChange", "onExitFullscreen", "onEnterFullscreen", "onFinderFeedInfoUpdated", "onEnterFinderFullscreen", "onExitFinderFullscreen", "onOrientationsChange", "onPlayerProcessStateChanged", "onVideoDownStreamChange", "onVideoEnded", "onVideoError", "onVideoLoadedMetaData", "onVideoPause", "onVideoPlay", "onVideoPreLoadedMetaData", "onVideoBufferUpdate", "onVideoSeekEnd", "onVideoSizeChange", "onVideoTimeUpdate", "onVideoWaiting", "onVolumeChange"));
        linkedList.add("showLoading");
        linkedList.add("getSearchEmotionDataCallBack");
        linkedList.add("onNavigationBarRightButtonClick");
        linkedList.add("onSearchActionSheetClick");
        linkedList.add("onGetMatchContactList");
        linkedList.add("onUiInit");
        linkedList.add("onUserToggleFullScreen");
        linkedList.add("onHalfScreenHeightWillChange");
        linkedList.add("onHalfScreenHeightIsChanging");
        linkedList.add("onHalfScreenHeightDidChange");
        linkedList.add("onCircleToSearchEvent");
        linkedList.add("onNetWorkChange");
        linkedList.add("onBackgroundAudioStateChange");
        map2.put("__runOn3rd_apis", new JSONArray((Collection) linkedList));
        sb7.append(h0Var.a("sys:attach_runOn3rd_apis", map2));
        sb7.append(')');
        r0Var.evaluateJavascript(sb7.toString(), new m0(t0Var));
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView view, String str, Bitmap bitmap) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.WebSearch.WebSearchPreloadLogic", "onPageStarted " + str, null);
        m6 m6Var = z8.f181549a;
        r0 r0Var = this.f270657d;
        if (r0Var == null) {
            return;
        }
        x3.h(new r8(new q8(r0Var)));
    }
}
