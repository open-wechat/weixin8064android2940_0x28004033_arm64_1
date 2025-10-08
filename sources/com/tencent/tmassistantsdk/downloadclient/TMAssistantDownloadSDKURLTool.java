package com.tencent.tmassistantsdk.downloadclient;

import com.tencent.tmassistantsdk.network.GetAppSimpleDetailEngine;
import com.tencent.tmassistantsdk.protocol.jce.AppDetailParam;
import com.tencent.tmassistantsdk.protocol.jce.AppSimpleDetail;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class TMAssistantDownloadSDKURLTool implements ITMAssistantExchangeURLListenner {
    protected static final String TAG = "TMAssistantDownloadSDKExchangeURL";
    protected static TMAssistantDownloadSDKURLTool mInstance;
    protected GetAppSimpleDetailEngine engine;
    protected ITMAssistantExchangeURLListenner mListener;

    private TMAssistantDownloadSDKURLTool(ITMAssistantExchangeURLListenner iTMAssistantExchangeURLListenner) {
        this.mListener = null;
        this.engine = null;
        if (iTMAssistantExchangeURLListenner == null) {
            TMLog.e(TAG, "ITMAssistantExchangeURLListenner listener shouldn't be null!");
        } else {
            this.mListener = iTMAssistantExchangeURLListenner;
            this.engine = new GetAppSimpleDetailEngine(this.mListener);
        }
    }

    public static synchronized TMAssistantDownloadSDKURLTool getInstance(ITMAssistantExchangeURLListenner iTMAssistantExchangeURLListenner) {
        if (mInstance == null) {
            mInstance = new TMAssistantDownloadSDKURLTool(iTMAssistantExchangeURLListenner);
        }
        return mInstance;
    }

    public void exchangeUrlsFromPackageNames(ArrayList<String> arrayList) {
        GetAppSimpleDetailEngine getAppSimpleDetailEngine;
        if (arrayList == null) {
            TMLog.w(TAG, "packageNames is null!");
            return;
        }
        ArrayList<AppDetailParam> arrayList2 = new ArrayList<>();
        Iterator<String> it = arrayList.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = it.next().split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                AppDetailParam appDetailParam = new AppDetailParam();
                appDetailParam.packageName = strArrSplit[0];
                if (strArrSplit.length > 1) {
                    appDetailParam.channelId = strArrSplit[1];
                }
                arrayList2.add(appDetailParam);
            }
        }
        if (arrayList2.size() <= 0 || (getAppSimpleDetailEngine = this.engine) == null) {
            return;
        }
        getAppSimpleDetailEngine.sendReuqest(arrayList2);
    }

    @Override // com.tencent.tmassistantsdk.downloadclient.ITMAssistantExchangeURLListenner
    public void onExchangedURLSucceed(ArrayList<AppSimpleDetail> arrayList, boolean z16) {
        ITMAssistantExchangeURLListenner iTMAssistantExchangeURLListenner = this.mListener;
        if (iTMAssistantExchangeURLListenner != null) {
            iTMAssistantExchangeURLListenner.onExchangedURLSucceed(arrayList, z16);
        }
    }
}
