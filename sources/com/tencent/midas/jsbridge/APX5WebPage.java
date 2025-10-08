package com.tencent.midas.jsbridge;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.midas.api.APMidasResponse;
import com.tencent.midas.api.request.APMidasBaseRequest;
import com.tencent.midas.comm.APLog;
import com.tencent.midas.comm.APProgressDialog;
import com.tencent.midas.control.APMidasPayHelper;
import com.tencent.midas.data.APPluginDataInterface;
import com.tencent.midas.data.APPluginReportManager;
import com.tencent.smtt.export.external.interfaces.JsPromptResult;
import com.tencent.smtt.export.external.interfaces.JsResult;
import com.tencent.smtt.sdk.WebView;
import java.io.UnsupportedEncodingException;
import kb.a;
import kb.b;
import org.json.JSONException;

/* loaded from: classes15.dex */
public class APX5WebPage implements IAPWebPage {
    private static final int HEADER_BACK = 1;
    private static final int HEADER_CLOSE = 2;
    private static final int HEADER_REFRESH = 4;
    private static final String TAG = "APX5WebPage";
    private Activity activity;
    protected ProgressDialog waitDialog;
    protected APX5WebView webView = null;
    private IAPX5WebViewCallback webviewCallback = new IAPX5WebViewCallback() { // from class: com.tencent.midas.jsbridge.APX5WebPage.1
        @Override // com.tencent.midas.jsbridge.IAPX5WebViewCallback
        public boolean WebChromeClientJsAlert(WebView webView, String str, String str2, JsResult jsResult) throws JSONException, UnsupportedEncodingException {
            APLog.d(APX5WebPage.TAG, "WebChromeClientJsAlert message=" + str2);
            APWebProtocol.AnalyzeWebEntry(APX5WebPage.this.activity, APX5WebPage.this.webView.getWebView(), APX5WebPage.this, str2);
            return true;
        }

        @Override // com.tencent.midas.jsbridge.IAPX5WebViewCallback
        public boolean WebChromeClientJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            return true;
        }

        @Override // com.tencent.midas.jsbridge.IAPX5WebViewCallback
        public void WebViewClientPageFinished(WebView webView, String str) {
            ProgressDialog progressDialog;
            try {
                if (APX5WebPage.this.activity.isFinishing() || (progressDialog = APX5WebPage.this.waitDialog) == null || !progressDialog.isShowing()) {
                    return;
                }
                APX5WebPage.this.waitDialog.dismiss();
            } catch (Throwable unused) {
            }
        }

        @Override // com.tencent.midas.jsbridge.IAPX5WebViewCallback
        public void WebViewClientPageStarted(WebView webView, String str, Bitmap bitmap) {
            ProgressDialog progressDialog;
            try {
                if (APX5WebPage.this.activity.isFinishing() || (progressDialog = APX5WebPage.this.waitDialog) == null) {
                    return;
                }
                progressDialog.show();
            } catch (Throwable unused) {
            }
        }

        @Override // com.tencent.midas.jsbridge.IAPX5WebViewCallback
        public void WebViewClientReceivedError(WebView webView, int i16, String str, String str2) {
            ProgressDialog progressDialog;
            if (APX5WebPage.this.activity.isFinishing() || (progressDialog = APX5WebPage.this.waitDialog) == null || !progressDialog.isShowing()) {
                return;
            }
            APX5WebPage.this.waitDialog.dismiss();
        }
    };

    public APProgressDialog createDialog() {
        APProgressDialog aPProgressDialog = new APProgressDialog(this.activity);
        aPProgressDialog.setMessage("\u8bf7\u7a0d\u5019...");
        return aPProgressDialog;
    }

    @Override // com.tencent.midas.jsbridge.IAPWebPage
    public void initHead(final Activity activity, String str, String str2) {
        int iIntValue;
        try {
            APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_HEAD_INIT, "", "headControl=" + str + "&headTitle=" + str2);
            try {
                iIntValue = Integer.valueOf(str).intValue();
            } catch (Exception unused) {
                iIntValue = 0;
            }
            if (!TextUtils.isEmpty(str2)) {
                str2 = b.e(str2, 1);
            }
            LinearLayout linearLayout = (LinearLayout) activity.findViewById(a.c(activity, "midas_header_layout"));
            if (iIntValue <= 0 && TextUtils.isEmpty(str2)) {
                linearLayout.setVisibility(8);
                return;
            }
            linearLayout.setVisibility(0);
            TextView textView = (TextView) activity.findViewById(a.c(activity, "midas_header_title"));
            if (TextUtils.isEmpty(str2)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(str2);
            }
            ImageButton imageButton = (ImageButton) activity.findViewById(a.c(activity, "midas_header_back"));
            if ((iIntValue & 1) == 1) {
                imageButton.setVisibility(0);
                imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.midas.jsbridge.APX5WebPage.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        APLog.d(APX5WebPage.TAG, "backBtn() clicked");
                        APX5WebView aPX5WebView = APX5WebPage.this.webView;
                        boolean z16 = (aPX5WebView == null || aPX5WebView.getWebView() == null) ? false : true;
                        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_X5_BACK, "", "webviewNotNull=" + z16);
                        if (z16 && APX5WebPage.this.webView.getWebView().canGoBack()) {
                            APX5WebPage.this.webView.getWebView().goBack();
                        }
                    }
                });
            } else {
                imageButton.setVisibility(8);
            }
            ImageButton imageButton2 = (ImageButton) activity.findViewById(a.c(activity, "midas_header_close"));
            if ((iIntValue & 2) == 2) {
                imageButton2.setVisibility(0);
                imageButton2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.midas.jsbridge.APX5WebPage.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        APLog.d(APX5WebPage.TAG, "closeBtn() clicked");
                        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_X5_CLOSE, "", "");
                        APMidasResponse aPMidasResponse = new APMidasResponse();
                        aPMidasResponse.resultCode = 100;
                        aPMidasResponse.resultMsg = "\u5173\u95ed";
                        APMidasPayHelper.midasCallBack(aPMidasResponse);
                        activity.finish();
                    }
                });
            } else {
                imageButton2.setVisibility(8);
            }
            ImageButton imageButton3 = (ImageButton) activity.findViewById(a.c(activity, "midas_header_refresh"));
            if ((iIntValue & 4) != 4) {
                imageButton3.setVisibility(8);
            } else {
                imageButton3.setVisibility(0);
                imageButton3.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.midas.jsbridge.APX5WebPage.6
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        APLog.d(APX5WebPage.TAG, "refreshBtn() clicked");
                        APPluginReportManager.getInstance().insertData(APPluginDataInterface.singleton().getLaunchInterface(), APPluginReportManager.MIDASPLUGIN_WEBPAGE_X5_REFRESH, "", "");
                        APX5WebView aPX5WebView = APX5WebPage.this.webView;
                        if (aPX5WebView == null || aPX5WebView.getWebView() == null) {
                            return;
                        }
                        APX5WebPage.this.webView.getWebView().reload();
                    }
                });
            }
        } catch (Throwable unused2) {
        }
    }

    @Override // com.tencent.midas.jsbridge.IAPWebPage
    public void initUI(Activity activity) {
        this.activity = activity;
        activity.setContentView(a.d(activity, "unipay_layout_activity_web_x5"));
        WebView webViewFindViewById = activity.findViewById(a.c(activity, "unipay_id_WebView"));
        this.webView = new APX5WebView(activity, webViewFindViewById, this.webviewCallback);
        APProgressDialog aPProgressDialogCreateDialog = createDialog();
        this.waitDialog = aPProgressDialogCreateDialog;
        aPProgressDialogCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tencent.midas.jsbridge.APX5WebPage.3
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        ViewParent parent = webViewFindViewById.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) parent).setFitsSystemWindows(true);
    }

    @Override // com.tencent.midas.jsbridge.IAPWebPage
    public void loadUrl(String str) {
        this.webView.loadUrl(str);
    }

    @Override // com.tencent.midas.jsbridge.IAPWebPage
    public void toPureH5Pay(Activity activity, APMidasBaseRequest aPMidasBaseRequest) {
        this.activity = activity;
        activity.setContentView(a.d(activity, "unipay_layout_activity_web_x5"));
        WebView webViewFindViewById = activity.findViewById(a.c(activity, "unipay_id_WebView"));
        activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) webViewFindViewById.getLayoutParams();
        layoutParams.width = (int) (r0.widthPixels * 0.85f);
        layoutParams.height = (int) (r0.heightPixels * 0.85f);
        layoutParams.topMargin = 20;
        layoutParams.gravity = 17;
        webViewFindViewById.setLayoutParams(layoutParams);
        this.webView = new APX5WebView(activity, webViewFindViewById, this.webviewCallback);
        APProgressDialog aPProgressDialogCreateDialog = createDialog();
        this.waitDialog = aPProgressDialogCreateDialog;
        aPProgressDialogCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tencent.midas.jsbridge.APX5WebPage.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
            }
        });
        ViewParent parent = webViewFindViewById.getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            return;
        }
        ((ViewGroup) parent).setFitsSystemWindows(true);
    }

    @Override // com.tencent.midas.jsbridge.IAPWebPage
    public void updateWebViewSize(String str) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.webView.getWebView().getLayoutParams();
        APLog.i("webviewclient == ", "updateWebViewSize ");
        String strC = b.c(str, "mpwidth");
        int iIntValue = !TextUtils.isEmpty(strC) ? Integer.valueOf(strC).intValue() : 0;
        String strC2 = b.c(str, "mpheight");
        int iIntValue2 = TextUtils.isEmpty(strC2) ? 0 : Integer.valueOf(strC2).intValue();
        if (iIntValue2 == 0 || iIntValue == 0) {
            return;
        }
        layoutParams.width = a.a(this.activity, iIntValue);
        layoutParams.height = a.a(this.activity, iIntValue2);
        this.webView.getWebView().setLayoutParams(layoutParams);
    }
}
