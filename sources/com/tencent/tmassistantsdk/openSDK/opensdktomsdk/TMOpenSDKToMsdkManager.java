package com.tencent.tmassistantsdk.openSDK.opensdktomsdk;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ProgressBar;
import com.tencent.mm.pluginsdk.model.app.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.tmassistantsdk.channel.TMAssistantSDKChannel;
import com.tencent.tmassistantsdk.channel.TMAssistantSDKChannelDataItem;
import com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKClient;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadSDKManager;
import com.tencent.tmassistantsdk.downloadclient.TMAssistantDownloadTaskInfo;
import com.tencent.tmassistantsdk.logreport.TipsInfoReportManager;
import com.tencent.tmassistantsdk.network.GetAuthorizedHttpRequest;
import com.tencent.tmassistantsdk.network.IGetAuthorizedHttpRequestListenner;
import com.tencent.tmassistantsdk.openSDK.TMQQDownloaderOpenSDK;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.component.PopDialog;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.ActionButton;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.AuthorizedResult;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.TipsInfo;
import com.tencent.tmassistantsdk.protocol.jce.TipsInfoLog;
import com.tencent.tmassistantsdk.util.Res;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class TMOpenSDKToMsdkManager {
    protected static final String CLIENT_NAME = "downloadSDKClient";
    protected static final String TAG = "OpensdkToMsdkManager";
    protected static TMOpenSDKToMsdkManager mInstance;
    protected Context mContext;
    protected GetAuthorizedHttpRequest mHttpRequest = null;
    protected ITMOpenSDKToMsdkListener mToMsdkListener = null;
    protected TMOpenSDKAuthorizedInfo mAuthorizedInfo = null;
    protected String mDownloadUrl = null;
    protected int mSupportVersionCode = 0;
    protected int authorizedState = 0;
    protected boolean hasNotify = false;
    protected boolean isInstallFinished = false;
    protected long insertActionId = -1;
    protected TMAssistantSDKChannel sdkChannel = null;
    protected PopDialog dialog = null;
    protected TMQQDownloaderOpenSDK mOpenSDK = null;
    protected HandlerThread mSubMessagehandlerThread = null;
    protected q3 mSubMessageHandler = null;
    protected q3 mMainMessageHandler = null;
    protected TMAssistantDownloadSDKClient mClient = null;
    protected IGetAuthorizedHttpRequestListenner mRequestListener = new IGetAuthorizedHttpRequestListenner() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.2
        @Override // com.tencent.tmassistantsdk.network.IGetAuthorizedHttpRequestListenner
        public void onGetAuthorizedRequestFinished(AuthorizedResult authorizedResult, int i16) {
            Message message = new Message();
            if (i16 != 0) {
                message.what = 5;
                message.obj = Integer.valueOf(i16);
            } else {
                if (authorizedResult == null) {
                    return;
                }
                message.what = 4;
                message.obj = authorizedResult;
            }
            TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
        }
    };
    protected View.OnClickListener retryBtnListener = new View.OnClickListener() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.4
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager = TMOpenSDKToMsdkManager.this;
            TMOpenSDKAuthorizedInfo tMOpenSDKAuthorizedInfo = tMOpenSDKToMsdkManager.mAuthorizedInfo;
            if (tMOpenSDKAuthorizedInfo == null) {
                return;
            }
            Context context = tMOpenSDKToMsdkManager.mContext;
            if (context != null) {
                tMOpenSDKToMsdkManager.getUserAuthorizedInfo(tMOpenSDKAuthorizedInfo, context);
            }
            TMOpenSDKToMsdkManager.this.dialog.dismiss();
        }
    };
    protected View.OnClickListener negativeBtnListenner = new View.OnClickListener() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.5
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TMOpenSDKToMsdkManager.this.dialog.isShowing()) {
                TMOpenSDKToMsdkManager.this.dialog.dismiss();
                TMOpenSDKToMsdkManager.this.mHttpRequest = null;
            }
            TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(TMOpenSDKToMsdkManager.this.mAuthorizedInfo);
            tipsInfoLogCreateTipsInfoLog.cancelBtnClickCount++;
            TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
            try {
                TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager = TMOpenSDKToMsdkManager.this;
                if (tMOpenSDKToMsdkManager.mClient != null) {
                    tMOpenSDKToMsdkManager.pauseDownloadTask(tMOpenSDKToMsdkManager.mDownloadUrl);
                }
            } catch (Exception e16) {
                m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
            }
            TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager2 = TMOpenSDKToMsdkManager.this;
            if (tMOpenSDKToMsdkManager2.authorizedState == 2) {
                tMOpenSDKToMsdkManager2.notifyAuthorizedFinished(true, tMOpenSDKToMsdkManager2.mAuthorizedInfo);
            } else {
                tMOpenSDKToMsdkManager2.notifyAuthorizedFinished(false, tMOpenSDKToMsdkManager2.mAuthorizedInfo);
            }
        }
    };
    protected View.OnClickListener positiveBtnListener = new View.OnClickListener() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.6
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TMOpenSDKToMsdkManager.this.mContext == null) {
                return;
            }
            ActionButton actionButton = (ActionButton) view.getTag();
            try {
                TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager = TMOpenSDKToMsdkManager.this;
                int iCheckQQDownloaderInstalled = tMOpenSDKToMsdkManager.mOpenSDK.checkQQDownloaderInstalled(tMOpenSDKToMsdkManager.mSupportVersionCode);
                if (iCheckQQDownloaderInstalled == 0) {
                    try {
                        TMOpenSDKToMsdkManager.this.startToQQDownloaderAuthorized(actionButton.jumpUrl);
                    } catch (Exception e16) {
                        m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
                    }
                } else if (iCheckQQDownloaderInstalled == 1) {
                    TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager2 = TMOpenSDKToMsdkManager.this;
                    tMOpenSDKToMsdkManager2.startDownloadTask(tMOpenSDKToMsdkManager2.mDownloadUrl, actionButton.jumpUrl);
                } else if (iCheckQQDownloaderInstalled == 2) {
                    TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager3 = TMOpenSDKToMsdkManager.this;
                    tMOpenSDKToMsdkManager3.startDownloadTask(tMOpenSDKToMsdkManager3.mDownloadUrl, actionButton.jumpUrl);
                }
            } catch (Exception e17) {
                m2.n(TMOpenSDKToMsdkManager.TAG, e17, "", new Object[0]);
            }
        }
    };
    protected ITMAssistantDownloadSDKClientListener mDownloadSDKListener = new ITMAssistantDownloadSDKClientListener() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.9
        @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
        public void OnDownloadSDKTaskProgressChanged(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, String str, long j16, long j17) {
            Message message = new Message();
            message.what = 1;
            Bundle bundle = new Bundle();
            bundle.putLong("receiveDataLen", j16);
            bundle.putLong("totalDataLen", j17);
            message.setData(bundle);
            TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
        }

        @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
        public void OnDownloadSDKTaskStateChanged(final TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient, final String str, int i16, int i17, String str2, boolean z16, boolean z17) {
            TMLog.i(TMOpenSDKToMsdkManager.TAG, "OnDownloadSDKTaskStateChanged client:" + tMAssistantDownloadSDKClient + " | state:" + i16 + " | errorcode:" + i17 + " | errorMsg:" + str2);
            if (tMAssistantDownloadSDKClient == null || TextUtils.isEmpty(str)) {
                return;
            }
            if (4 == i16) {
                TMOpenSDKToMsdkManager.this.mSubMessageHandler.post(new Runnable() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.9.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String str3 = tMAssistantDownloadSDKClient.getDownloadTaskState(str).mSavePath;
                            if (TextUtils.isEmpty(str3)) {
                                return;
                            }
                            Message message = new Message();
                            message.what = 0;
                            message.obj = str3;
                            TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
                        } catch (Exception e16) {
                            m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
                        }
                    }
                });
            } else if (5 == i16) {
                Message message = new Message();
                message.what = 3;
                TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
            }
        }

        @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantDownloadSDKClientListener
        public void OnDwonloadSDKServiceInvalid(TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient) {
        }
    };

    private TMOpenSDKToMsdkManager(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    public static String about() {
        return "TMOpenSDKToMsdkManager_2014_04_01_19_51_release_25434";
    }

    public static synchronized TMOpenSDKToMsdkManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new TMOpenSDKToMsdkManager(context);
        }
        return mInstance;
    }

    public void continueDownload() {
        this.mSubMessageHandler.post(new Runnable() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    TMAssistantDownloadTaskInfo downloadTaskState = TMOpenSDKToMsdkManager.this.getClient().getDownloadTaskState(TMOpenSDKToMsdkManager.this.mDownloadUrl);
                    if (downloadTaskState != null) {
                        int i16 = downloadTaskState.mState;
                        if (i16 == 3) {
                            Message message = new Message();
                            message.what = 6;
                            Bundle bundle = new Bundle();
                            bundle.putLong("receiveDataLen", downloadTaskState.mReceiveDataLen);
                            bundle.putLong("totalDataLen", downloadTaskState.mTotalDataLen);
                            message.setData(bundle);
                            TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
                        } else if (i16 == 4) {
                            Message message2 = new Message();
                            message2.what = 0;
                            message2.arg1 = 1;
                            message2.obj = downloadTaskState.mSavePath;
                            TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message2);
                        }
                    }
                    if (downloadTaskState == null || downloadTaskState.mState != 4) {
                        TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(TMOpenSDKToMsdkManager.this.mAuthorizedInfo);
                        tipsInfoLogCreateTipsInfoLog.downloadTipsCount++;
                        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
                    } else {
                        TipsInfoLog tipsInfoLogCreateTipsInfoLog2 = TipsInfoReportManager.getInstance().createTipsInfoLog(TMOpenSDKToMsdkManager.this.mAuthorizedInfo);
                        tipsInfoLogCreateTipsInfoLog2.installTipsCount++;
                        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog2);
                    }
                } catch (Exception e16) {
                    m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
                }
            }
        });
    }

    public TMAssistantDownloadSDKClient getClient() {
        Context context = this.mContext;
        if (context == null) {
            return null;
        }
        TMAssistantDownloadSDKClient tMAssistantDownloadSDKClient = this.mClient;
        if (tMAssistantDownloadSDKClient != null) {
            return tMAssistantDownloadSDKClient;
        }
        TMAssistantDownloadSDKClient downloadSDKClient = TMAssistantDownloadSDKManager.getInstance(context).getDownloadSDKClient(CLIENT_NAME);
        downloadSDKClient.registerDownloadTaskListener(this.mDownloadSDKListener);
        this.mClient = downloadSDKClient;
        return downloadSDKClient;
    }

    public void getUserAuthorizedInfo(TMOpenSDKAuthorizedInfo tMOpenSDKAuthorizedInfo, Context context) {
        if (context != null) {
            this.mContext = context;
        }
        TMLog.i(TAG, "getUserAuthorizedInfo method called!");
        this.hasNotify = false;
        GetAuthorizedHttpRequest getAuthorizedHttpRequest = this.mHttpRequest;
        if (getAuthorizedHttpRequest != null) {
            TMLog.i(TAG, "mHttpRequest != null, request didn't finish!");
            return;
        }
        if (tMOpenSDKAuthorizedInfo == null) {
            TMLog.i(TAG, "AuthorizedInfo object is null!");
            return;
        }
        this.mAuthorizedInfo = tMOpenSDKAuthorizedInfo;
        if (getAuthorizedHttpRequest == null) {
            this.authorizedState = 1;
            GetAuthorizedHttpRequest getAuthorizedHttpRequest2 = new GetAuthorizedHttpRequest();
            this.mHttpRequest = getAuthorizedHttpRequest2;
            getAuthorizedHttpRequest2.setListenner(this.mRequestListener);
            this.mHttpRequest.sendRequest(tMOpenSDKAuthorizedInfo);
        }
    }

    public void handleDownloadContinue(long j16, long j17) {
        Context context = this.mContext;
        if (context == null) {
            TMLog.i(TAG, "handleDownloading context = null!");
            return;
        }
        Res res = new Res(context);
        String string = this.mContext.getString(res.string("white_list_positive_continue"));
        StringBuilder sb6 = new StringBuilder("(");
        float f16 = j17;
        sb6.append((int) (((100 * j16) + 0.0f) / f16));
        sb6.append("%)");
        String string2 = sb6.toString();
        this.dialog.downloadText.setText(string + string2);
        ProgressBar progressBar = this.dialog.downloadProgressBar;
        progressBar.setProgress((int) (((((float) j16) + 0.0f) / f16) * ((float) progressBar.getMax())));
        if (this.dialog.downloadProgressBar.getProgress() > 0) {
            this.dialog.setPositiveBtnBgResource(res.drawable("com_tencent_tmassistant_sdk_button_bg"));
        }
    }

    public void handleDownloadFailed() {
        Context context = this.mContext;
        if (context == null) {
            TMLog.i(TAG, "handleDownloading context = null!");
            return;
        }
        Res res = new Res(context);
        this.dialog.setPositiveBtnEnable(true);
        this.dialog.downloadText.setText(this.mContext.getString(res.string("white_list_positive_retry")));
        if (this.dialog.downloadProgressBar.getProgress() > 0) {
            this.dialog.setPositiveBtnBgResource(res.drawable("com_tencent_tmassistant_sdk_button_bg"));
        }
    }

    public void handleDownloading(long j16, long j17) {
        Context context = this.mContext;
        if (context == null) {
            TMLog.i(TAG, "handleDownloading context = null!");
            return;
        }
        String string = this.mContext.getString(new Res(context).string("white_list_positive_downloading"));
        StringBuilder sb6 = new StringBuilder("(");
        float f16 = j17;
        sb6.append((int) (((100 * j16) + 0.0f) / f16));
        sb6.append("%)");
        String string2 = sb6.toString();
        this.dialog.downloadText.setText(string + string2);
        ProgressBar progressBar = this.dialog.downloadProgressBar;
        progressBar.setProgress((int) (((((float) j16) + 0.0f) / f16) * ((float) progressBar.getMax())));
        TMLog.i(TAG, "handleDownloading : receivedlen:" + j16 + " | totalLen:" + j17);
    }

    public void handleInstall(String str, int i16) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        Res res = new Res(context);
        this.dialog.setPositiveBtnEnable(true);
        this.dialog.downloadText.setText(this.mContext.getString(res.string("white_list_positive_install")));
        Context context2 = this.mContext;
        if (context2 == null) {
            TMLog.i(TAG, "handleDownloading context = null!");
            return;
        }
        this.isInstallFinished = true;
        if (i16 == 1) {
            return;
        }
        o1.d(context2, str, null, false);
    }

    public void initOpenSDK(ITMOpenSDKToMsdkListener iTMOpenSDKToMsdkListener) {
        TMQQDownloaderOpenSDK tMQQDownloaderOpenSDK = TMQQDownloaderOpenSDK.getInstance();
        this.mOpenSDK = tMQQDownloaderOpenSDK;
        tMQQDownloaderOpenSDK.initQQDownloaderOpenSDK(this.mContext);
        this.mToMsdkListener = iTMOpenSDKToMsdkListener;
        this.sdkChannel = new TMAssistantSDKChannel();
        this.mSubMessageHandler = new q3("OpenSDKToMsdkManager");
        this.mMainMessageHandler = new q3(Looper.getMainLooper(), new n3() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                Bundle data;
                int i16 = message.what;
                if (i16 == 0) {
                    TMOpenSDKToMsdkManager.this.handleInstall(message.obj.toString(), message.arg1);
                    return false;
                }
                if (i16 == 1) {
                    Bundle data2 = message.getData();
                    if (data2 == null) {
                        return false;
                    }
                    TMOpenSDKToMsdkManager.this.handleDownloading(data2.getLong("receiveDataLen"), data2.getLong("totalDataLen"));
                    return false;
                }
                if (i16 == 3) {
                    TMOpenSDKToMsdkManager.this.handleDownloadFailed();
                    return false;
                }
                if (i16 == 4) {
                    AuthorizedResult authorizedResult = (AuthorizedResult) message.obj;
                    if (authorizedResult == null) {
                        return false;
                    }
                    TMOpenSDKToMsdkManager.this.onNetworkFinishedSuccess(authorizedResult);
                    return false;
                }
                if (i16 == 5) {
                    TMOpenSDKToMsdkManager.this.onNetworkFinishedFailed(((Integer) message.obj).intValue());
                    return false;
                }
                if (i16 != 6 || (data = message.getData()) == null) {
                    return false;
                }
                TMOpenSDKToMsdkManager.this.handleDownloadContinue(data.getLong("receiveDataLen"), data.getLong("totalDataLen"));
                return false;
            }
        });
    }

    public boolean isExitsAction(long j16) {
        TMAssistantSDKChannel tMAssistantSDKChannel;
        if (j16 < 0 || (tMAssistantSDKChannel = this.sdkChannel) == null) {
            return false;
        }
        Iterator<TMAssistantSDKChannelDataItem> it = tMAssistantSDKChannel.getChannelDataItemList().iterator();
        while (it.hasNext()) {
            TMAssistantSDKChannelDataItem next = it.next();
            if (next.mDBIdentity == j16 && next.mDataItemEndTime - next.mDataItemStartTime <= 300000) {
                return true;
            }
        }
        return false;
    }

    public void notifyAuthorizedFinished(boolean z16, TMOpenSDKAuthorizedInfo tMOpenSDKAuthorizedInfo) {
        TMLog.i(TAG, "before realy notifyAuthorizedFinished: TMOpenSDKAuthorizedInfo:" + this.mAuthorizedInfo);
        if (this.mToMsdkListener == null) {
            TMLog.i(TAG, "before notifyAuthorizedFinished: mToMsdkListener = null !");
        }
        if (this.mToMsdkListener == null || this.mAuthorizedInfo == null) {
            return;
        }
        TMLog.i(TAG, "notifyAuthorizedFinished: result:" + z16);
        this.mToMsdkListener.onAuthorizedFinished(z16, this.mAuthorizedInfo);
        this.mHttpRequest = null;
        this.hasNotify = true;
    }

    public void onDestroy() {
        PopDialog popDialog = this.dialog;
        if (popDialog != null && popDialog.isShowing()) {
            this.dialog.dismiss();
        }
        TMQQDownloaderOpenSDK tMQQDownloaderOpenSDK = this.mOpenSDK;
        if (tMQQDownloaderOpenSDK != null) {
            tMQQDownloaderOpenSDK.destroyQQDownloaderOpenSDK();
        }
        this.mToMsdkListener = null;
        this.hasNotify = false;
        this.isInstallFinished = false;
        this.authorizedState = 0;
        this.mHttpRequest = null;
        this.mAuthorizedInfo = null;
        this.sdkChannel = null;
        this.insertActionId = -1L;
        Context context = this.mContext;
        if (context != null) {
            TMAssistantDownloadSDKManager.closeAllService(context);
        }
        this.mClient = null;
    }

    public void onNetworkException(int i16) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        Res res = new Res(context);
        String string = 1 == i16 ? this.mContext.getString(res.string("white_list_network_not_connected")) : this.mContext.getString(res.string("white_list_network_error"));
        TipsInfo tipsInfo = new TipsInfo();
        tipsInfo.title = this.mContext.getString(res.string("white_list_dlg_title"));
        tipsInfo.content = string;
        ArrayList<ActionButton> arrayList = new ArrayList<>();
        ActionButton actionButton = new ActionButton();
        actionButton.jumpType = 3;
        arrayList.add(actionButton);
        String string2 = this.mContext.getString(res.string("white_list_negtive_known"));
        actionButton.textInstalled = string2;
        actionButton.textUninstalled = string2;
        tipsInfo.actionButton = arrayList;
        showDialog(tipsInfo);
        this.mHttpRequest = null;
        this.mDownloadUrl = "";
        this.authorizedState = 3;
        TMLog.i(TAG, "network error happened!");
        TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(this.mAuthorizedInfo);
        tipsInfoLogCreateTipsInfoLog.networkErrorTipsCount++;
        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
    }

    public void onNetworkFinishedFailed(int i16) {
        if (i16 == 606 || i16 == 602 || i16 == 601 || i16 == 704) {
            onServerException(i16);
        } else {
            onNetworkException(i16);
        }
    }

    public void onNetworkFinishedSuccess(AuthorizedResult authorizedResult) {
        this.mDownloadUrl = authorizedResult.downloadUrl;
        this.mSupportVersionCode = authorizedResult.versionCode;
        this.mHttpRequest = null;
        TMLog.i(TAG, "onNetworkFinishedSuccess! authorizedResult.hasAuthoried=" + authorizedResult.hasAuthoried + "  listenner:" + this.mToMsdkListener + "  authroizedinfo:" + this.mAuthorizedInfo);
        if (authorizedResult.hasAuthoried == 1) {
            this.authorizedState = 2;
            TipsInfo tipsInfo = authorizedResult.tipsInfo;
            if (tipsInfo != null) {
                showDialog(tipsInfo);
                return;
            } else {
                notifyAuthorizedFinished(true, this.mAuthorizedInfo);
                return;
            }
        }
        this.authorizedState = 3;
        TipsInfo tipsInfo2 = authorizedResult.tipsInfo;
        if (tipsInfo2 != null) {
            showDialog(tipsInfo2);
        } else {
            onServerException(authorizedResult.errorCode);
            TMLog.i(TAG, "not in white list and no tips!");
        }
    }

    public void onResume() {
        int i16;
        Context context;
        tryToCloseDialog();
        if (this.hasNotify || (i16 = this.authorizedState) == 2) {
            return;
        }
        if ((i16 == 3 || i16 == 0) && (context = this.mContext) != null) {
            getUserAuthorizedInfo(this.mAuthorizedInfo, context);
        }
    }

    public void onServerException(int i16) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        Res res = new Res(context);
        TipsInfo tipsInfo = new TipsInfo();
        tipsInfo.title = this.mContext.getString(res.string("white_list_dlg_title"));
        if (i16 == 602 || i16 == 601) {
            tipsInfo.content = this.mContext.getString(res.string("white_list_network_error"));
        } else {
            tipsInfo.content = this.mContext.getString(res.string("white_list_server_error"));
        }
        ArrayList<ActionButton> arrayList = new ArrayList<>();
        ActionButton actionButton = new ActionButton();
        actionButton.jumpType = 4;
        String string = this.mContext.getString(res.string("white_list_positive_retry_again"));
        actionButton.textInstalled = string;
        actionButton.textUninstalled = string;
        ActionButton actionButton2 = new ActionButton();
        actionButton2.jumpType = 3;
        String string2 = this.mContext.getString(res.string("white_list_negtive"));
        actionButton2.textInstalled = string2;
        actionButton2.textUninstalled = string2;
        arrayList.add(actionButton);
        arrayList.add(actionButton2);
        tipsInfo.actionButton = arrayList;
        showDialog(tipsInfo);
        this.mHttpRequest = null;
        this.mDownloadUrl = "";
        this.authorizedState = 3;
        TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(this.mAuthorizedInfo);
        tipsInfoLogCreateTipsInfoLog.networkErrorTipsCount++;
        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
    }

    public void pauseDownloadTask(final String str) {
        if (TextUtils.isEmpty(str) || this.mAuthorizedInfo == null) {
            return;
        }
        this.mSubMessageHandler.post(new Runnable() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.8
            @Override // java.lang.Runnable
            public void run() {
                TMAssistantDownloadSDKClient client = TMOpenSDKToMsdkManager.this.getClient();
                try {
                    if (client.getDownloadTaskState(str) != null) {
                        client.pauseDownloadTask(str);
                    } else {
                        TMLog.i(TMOpenSDKToMsdkManager.TAG, "getDownloadTaskState taskinfo is null!");
                    }
                } catch (Exception e16) {
                    m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
                }
            }
        });
    }

    public void showDialog(TipsInfo tipsInfo) {
        ArrayList<ActionButton> arrayList;
        if (this.mContext == null) {
            return;
        }
        PopDialog popDialog = this.dialog;
        if (popDialog == null || !popDialog.isShowing()) {
            Context context = this.mContext;
            if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                TMLog.i(TAG, "context is finishing!  context" + this.mContext);
                return;
            }
            Res res = new Res(this.mContext);
            if (tipsInfo == null || (arrayList = tipsInfo.actionButton) == null || arrayList.size() <= 0) {
                return;
            }
            PopDialog popDialog2 = new PopDialog(this.mContext, res.style("while_list_dialog"), arrayList.size());
            this.dialog = popDialog2;
            popDialog2.show();
            this.dialog.setTitle(tipsInfo.title);
            this.dialog.setContent(tipsInfo.content);
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                ActionButton actionButton = arrayList.get(i16);
                int i17 = actionButton.jumpType;
                if (i17 == 3) {
                    this.dialog.setNegativeBtnText(actionButton.textInstalled);
                    this.dialog.setNegativeBtnClickListener(this.negativeBtnListenner);
                } else if (i17 == 4) {
                    this.dialog.setPositiveBtnText(actionButton.textUninstalled);
                    this.dialog.setPositiveBtnClickListener(this.retryBtnListener);
                } else {
                    try {
                        int iCheckQQDownloaderInstalled = this.mOpenSDK.checkQQDownloaderInstalled(this.mSupportVersionCode);
                        if (iCheckQQDownloaderInstalled == 0) {
                            this.dialog.setPositiveBtnText(actionButton.textInstalled);
                            TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(this.mAuthorizedInfo);
                            tipsInfoLogCreateTipsInfoLog.authorizedTipsCount++;
                            TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
                        } else if (iCheckQQDownloaderInstalled == 1) {
                            this.dialog.setPositiveBtnText(actionButton.textUninstalled);
                            continueDownload();
                        } else if (iCheckQQDownloaderInstalled == 2) {
                            this.dialog.setPositiveBtnText(this.mContext.getString(res.string("white_list_positive_update")));
                            continueDownload();
                        }
                    } catch (Exception e16) {
                        m2.n(TAG, e16, "", new Object[0]);
                    }
                    this.dialog.setPositiveBtnTag(actionButton);
                    this.dialog.setPositiveBtnClickListener(this.positiveBtnListener);
                }
            }
        }
    }

    public void startDownloadTask(final String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.dialog.setPositiveBtnEnable(false);
        this.mSubMessageHandler.post(new Runnable() { // from class: com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKToMsdkManager.7
            @Override // java.lang.Runnable
            public void run() {
                TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager = TMOpenSDKToMsdkManager.this;
                if (tMOpenSDKToMsdkManager.mContext != null && tMOpenSDKToMsdkManager.mOpenSDK != null && !TextUtils.isEmpty(str2)) {
                    TMOpenSDKToMsdkManager tMOpenSDKToMsdkManager2 = TMOpenSDKToMsdkManager.this;
                    tMOpenSDKToMsdkManager2.insertActionId = tMOpenSDKToMsdkManager2.mOpenSDK.addDownloadTaskFromAuthorize(str2);
                }
                TMAssistantDownloadSDKClient client = TMOpenSDKToMsdkManager.this.getClient();
                if (client == null) {
                    return;
                }
                try {
                    int iStartDownloadTask = client.startDownloadTask(str, "application/vnd.android.package-archive");
                    if (4 == iStartDownloadTask) {
                        String str3 = client.getDownloadTaskState(str).mSavePath;
                        Message message = new Message();
                        message.what = 0;
                        message.obj = str3;
                        TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message);
                    } else if (iStartDownloadTask == 0) {
                        TMLog.i(TMOpenSDKToMsdkManager.TAG, "start success!");
                    } else if (1 == iStartDownloadTask) {
                        Message message2 = new Message();
                        message2.what = 5;
                        message2.obj = 1;
                        TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message2);
                    } else {
                        Message message3 = new Message();
                        message3.what = 3;
                        TMOpenSDKToMsdkManager.this.mMainMessageHandler.sendMessage(message3);
                    }
                    if (iStartDownloadTask == 4) {
                        TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(TMOpenSDKToMsdkManager.this.mAuthorizedInfo);
                        tipsInfoLogCreateTipsInfoLog.installBtnClickCount++;
                        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
                    } else {
                        TipsInfoLog tipsInfoLogCreateTipsInfoLog2 = TipsInfoReportManager.getInstance().createTipsInfoLog(TMOpenSDKToMsdkManager.this.mAuthorizedInfo);
                        tipsInfoLogCreateTipsInfoLog2.downloadBtnClickCount++;
                        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog2);
                    }
                } catch (Exception e16) {
                    m2.n(TMOpenSDKToMsdkManager.TAG, e16, "", new Object[0]);
                }
            }
        });
    }

    public void startToQQDownloaderAuthorized(String str) {
        TMQQDownloaderOpenSDK tMQQDownloaderOpenSDK;
        if (this.dialog.isShowing()) {
            this.dialog.dismiss();
        }
        this.mHttpRequest = null;
        this.isInstallFinished = false;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TipsInfoLog tipsInfoLogCreateTipsInfoLog = TipsInfoReportManager.getInstance().createTipsInfoLog(this.mAuthorizedInfo);
        tipsInfoLogCreateTipsInfoLog.authorizedBtnClickCount++;
        TipsInfoReportManager.getInstance().addLogData(tipsInfoLogCreateTipsInfoLog);
        Context context = this.mContext;
        if (context == null || (tMQQDownloaderOpenSDK = this.mOpenSDK) == null) {
            return;
        }
        tMQQDownloaderOpenSDK.startToAuthorized(context, str);
    }

    public void tryToCloseDialog() {
        TMQQDownloaderOpenSDK tMQQDownloaderOpenSDK = this.mOpenSDK;
        if (tMQQDownloaderOpenSDK == null || this.mContext == null) {
            return;
        }
        try {
            int iCheckQQDownloaderInstalled = tMQQDownloaderOpenSDK.checkQQDownloaderInstalled(this.mSupportVersionCode);
            if (this.isInstallFinished && iCheckQQDownloaderInstalled == 0) {
                this.mHttpRequest = null;
                this.isInstallFinished = false;
                this.mDownloadUrl = null;
                if (this.dialog.isShowing()) {
                    this.dialog.dismiss();
                }
                TMAssistantDownloadSDKManager.closeAllService(this.mContext);
                this.mClient = null;
                if (isExitsAction(this.insertActionId)) {
                    this.mOpenSDK.startQQDownloader(this.mContext);
                }
            }
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }
}
