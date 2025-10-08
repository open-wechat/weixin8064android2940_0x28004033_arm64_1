package mh4;

import android.graphics.Bitmap;
import com.tencent.mm.pluginsdk.ui.tools.q8;
import com.tencent.mm.pluginsdk.ui.tools.r8;
import com.tencent.mm.pluginsdk.ui.tools.z8;
import com.tencent.mm.sdk.platformtools.m6;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.xweb.WebView;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import xb0.f4;
import yb0.l3;

/* loaded from: classes6.dex */
public class r2 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMWebView f305282a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y2 f305283b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x2 f305284c;

    public r2(x2 x2Var, MMWebView mMWebView, y2 y2Var) {
        this.f305284c = x2Var;
        this.f305282a = mMWebView;
        this.f305283b = y2Var;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        ((f4) ((l3) bv4.n0.c(l3.class))).getClass();
        m6 m6Var = z8.f181549a;
        if (!ue.a0.d(str, "weixin://private/setresult/")) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f305284c.f305323a, "handleUrl %s ,view %s", str, webView.toString());
        this.f305282a.evaluateJavascript("javascript:WeixinJSBridge._continueSetResult()", null);
        return true;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        String strD;
        x2 x2Var = this.f305284c;
        com.tencent.mm.sdk.platformtools.m2.j(x2Var.f305323a, "onPageFinished, view %s", webView.toString());
        x2Var.getClass();
        MMWebView mMWebView = this.f305282a;
        Object[] objArr = {mMWebView.toString()};
        String str2 = x2Var.f305323a;
        com.tencent.mm.sdk.platformtools.m2.j(str2, "begin jsapi init,wv %s", objArr);
        try {
            strD = x8.d(mMWebView.getContext().getAssets().open("jsapi/wxjs.js"));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n(str2, e16, "", new Object[0]);
            strD = null;
        }
        if (strD == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str2, "loadJavaScript fail, jsContent is null", null);
            return;
        }
        mMWebView.evaluateJavascript("javascript:".concat(strD), new s2(x2Var, mMWebView));
        StringBuilder sb6 = new StringBuilder("javascript:WeixinJSBridge._handleMessageFromWeixin(");
        HashMap map = new HashMap();
        map.put("webview_type", "1");
        map.put("init_url", mMWebView.getUrl());
        map.put("init_font_size", "1");
        sb6.append(w2.b("sys:init", map, false, mMWebView.getRandomStr()));
        sb6.append(")");
        mMWebView.evaluateJavascript(sb6.toString(), new t2(x2Var, mMWebView));
        mMWebView.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + w2.b("sys:bridged", null, false, mMWebView.getRandomStr()) + ")", new u2(x2Var, mMWebView));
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
        linkedList.add("onCurrentLocationReady");
        linkedList.add("onClientNavAction");
        linkedList.add("onNavBarShadowManuallyHidden");
        linkedList.add("onChatSearchDataReady");
        linkedList.add("onSearchHistoryReady");
        linkedList.add("onSearchWAWidgetOnTapCallback");
        linkedList.add("onSearchImageListReady");
        linkedList.add("onTeachSearchDataReady");
        linkedList.add("onSearchGuideDataReady");
        linkedList.add("onSearchInputChange");
        linkedList.add("onSearchInputConfirm");
        linkedList.add("onStreamVoiceInputStatus");
        linkedList.add("onSearchSuggestionDataReady");
        linkedList.add("onMusicStatusChanged");
        linkedList.add("switchToTabSearch");
        linkedList.add("onVideoPlayerCallback");
        linkedList.add("onSelectContact");
        linkedList.add("onSearchWAWidgetAttrChanged");
        linkedList.add("onSearchWAWidgetReloadData");
        linkedList.add("onSearchWAWidgetReloadDataFinish");
        linkedList.add("onSearchWAWidgetStateChange");
        linkedList.add("onSearchWAWidgetDataPush");
        linkedList.add("onGetVertSearchEntriesData");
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
        if (!x8.L0(null)) {
            linkedList.addAll(null);
        }
        map2.put("__runOn3rd_apis", new JSONArray((Collection) linkedList));
        sb7.append(w2.b("sys:attach_runOn3rd_apis", map2, false, mMWebView.getRandomStr()));
        sb7.append(")");
        mMWebView.evaluateJavascript(sb7.toString(), new v2(x2Var, mMWebView, this.f305283b));
        com.tencent.mm.sdk.platformtools.m2.j(str2, "jsapi init done", null);
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f305284c.f305323a, "onPageStarted, view %s", webView.toString());
        ((f4) ((l3) bv4.n0.c(l3.class))).getClass();
        m6 m6Var = z8.f181549a;
        MMWebView mMWebView = this.f305282a;
        if (mMWebView == null) {
            return;
        }
        x3.h(new r8(new q8(mMWebView)));
    }
}
