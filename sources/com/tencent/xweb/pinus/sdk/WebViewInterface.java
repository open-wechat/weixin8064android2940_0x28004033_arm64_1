package com.tencent.xweb.pinus.sdk;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.Message;
import android.print.PrintDocumentAdapter;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeProvider;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import java.util.Map;

/* loaded from: classes6.dex */
public interface WebViewInterface {
    int addDocumentStartJavaScript(String str, String[] strArr);

    void addJavascriptInterface(Object obj, String str);

    boolean canGoBack();

    boolean canGoBackOrForward(int i16);

    boolean canGoForward();

    void captureLongScreenshot(Rect rect, ValueCallback<Object> valueCallback);

    void clearCache(boolean z16);

    void clearFormData();

    void clearHistory();

    void clearHistory(int i16, int i17);

    void clearMatches();

    void clearSslPreferences();

    void clearView();

    WebBackForwardList copyBackForwardList();

    PrintDocumentAdapter createPrintDocumentAdapter(String str);

    void destroy();

    boolean dispatchKeyEvent(KeyEvent keyEvent);

    void documentHasImages(Message message);

    void evaluateJavascript(String str, ValueCallback<String> valueCallback);

    void findAllAsync(String str);

    void findNext(boolean z16);

    void flingScroll(int i16, int i17);

    AccessibilityNodeProvider getAccessibilityNodeProvider();

    SslCertificate getCertificate();

    int getContentHeight();

    ViewGroup getContentView();

    Bitmap getFavicon();

    Object getHitTestResultInner();

    boolean getImageBitmapToFile(String str, String str2, String str3, Object obj);

    void getImageFromDiskCache(String str, ValueCallback<Object> valueCallback);

    String getOriginalUrl();

    int getProgress();

    float getScale();

    Object getSettingsInner();

    boolean getSnapshotFromBrowser(ValueCallback<Bitmap> valueCallback);

    String getTitle();

    void getTranslateSampleString(int i16);

    String getUrl();

    Object getXWebVirtualTextureContentView();

    void goBack();

    void goBackOrForward(int i16);

    void goForward();

    void invokeZoomPicker();

    boolean isPrivateBrowsingEnabled();

    void loadData(String str, String str2, String str3);

    void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5);

    void loadUrl(String str);

    void loadUrl(String str, Map<String, String> map);

    boolean onCheckIsTextEditor();

    void onExtendInputKeyboardHeightChanged(boolean z16, int i16, boolean z17);

    void onExtendTextAreaKeyboardHeightChanged(boolean z16, int i16, boolean z17);

    void onHide();

    void onPause();

    void onResume();

    void onShow();

    boolean onTouchEvent(MotionEvent motionEvent);

    boolean pageDown(boolean z16);

    boolean pageUp(boolean z16);

    void pauseTimers();

    void postUrl(String str, byte[] bArr);

    void reload();

    void removeDocumentStartJavaScript(int i16);

    void removeJavascriptInterface(String str);

    void replaceTranslatedString(Map<String, String> map);

    void requestFocusNodeHref(Message message);

    void requestImageRef(Message message);

    WebBackForwardList restoreState(Bundle bundle);

    void resumeTimers();

    boolean savePage(String str, String str2, int i16);

    WebBackForwardList saveState(Bundle bundle);

    void saveWebArchive(String str);

    void saveWebArchive(String str, boolean z16, ValueCallback<String> valueCallback);

    void setAudioMuted(boolean z16);

    void setBackgroundColor(int i16);

    void setBottomHeight(int i16);

    void setDownloadListener(DownloadListener downloadListener);

    void setExtendInputClient(Object obj);

    void setExtendPluginClient(Object obj);

    void setExtendTextAreaClient(Object obj);

    void setFindListener(WebView.FindListener findListener);

    void setHorizontalScrollBarEnable(boolean z16);

    void setInitialScale(int i16);

    void setInputOutOfKeyboardEnable(boolean z16);

    void setNetworkAvailable(boolean z16);

    void setOnTouchListener(View.OnTouchListener onTouchListener);

    void setPluginTextureScale(String str, int i16, float f16, float f17);

    void setProxyWebViewClientExtension(Object obj);

    void setTranslateMode(boolean z16);

    void setVerticalScrollBarEnable(boolean z16);

    void setWebChromeClient(Object obj);

    void setWebContentsDebuggingEnabled(boolean z16);

    void setWebContentsSize(int i16, int i17);

    void setWebViewClient(Object obj);

    void setWithoutViewMode(boolean z16);

    void smoothScroll(int i16, int i17, long j16);

    void stopLoading();

    void takePluginScreenshot(String str, int i16);

    int view_computeHorizontalScrollOffset();

    int view_computeHorizontalScrollRange();

    int view_computeVerticalScrollExtent();

    int view_computeVerticalScrollOffset();

    int view_computeVerticalScrollRange();

    void view_scrollBy(int i16, int i17);

    void view_scrollTo(int i16, int i17);

    void zoomBy(float f16);

    boolean zoomIn();

    boolean zoomOut();
}
