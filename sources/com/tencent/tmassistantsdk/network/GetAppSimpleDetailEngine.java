package com.tencent.tmassistantsdk.network;

import com.qq.taf.jce.JceStruct;
import com.tencent.tmassistantsdk.downloadclient.ITMAssistantExchangeURLListenner;
import com.tencent.tmassistantsdk.protocol.jce.AppDetailParam;
import com.tencent.tmassistantsdk.protocol.jce.AppSimpleDetail;
import com.tencent.tmassistantsdk.protocol.jce.GetAppSimpleDetailRequest;
import com.tencent.tmassistantsdk.protocol.jce.GetAppSimpleDetailResponse;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class GetAppSimpleDetailEngine extends PostHttpRequest {
    protected static final String TAG = "GetAppSimpleDetailHttpRequest";
    protected ITMAssistantExchangeURLListenner mListener;

    public GetAppSimpleDetailEngine(ITMAssistantExchangeURLListenner iTMAssistantExchangeURLListenner) {
        this.mListener = iTMAssistantExchangeURLListenner;
    }

    @Override // com.tencent.tmassistantsdk.network.PostHttpRequest
    public void onFinished(JceStruct jceStruct, JceStruct jceStruct2, int i16) {
        if (jceStruct2 == null) {
            return;
        }
        if (this.mListener == null || i16 != 0) {
            TMLog.w(TAG, " error happened!!");
            ITMAssistantExchangeURLListenner iTMAssistantExchangeURLListenner = this.mListener;
            if (iTMAssistantExchangeURLListenner != null) {
                iTMAssistantExchangeURLListenner.onExchangedURLSucceed(null, false);
                return;
            }
            return;
        }
        if (jceStruct2 instanceof GetAppSimpleDetailResponse) {
            GetAppSimpleDetailResponse getAppSimpleDetailResponse = (GetAppSimpleDetailResponse) jceStruct2;
            if (getAppSimpleDetailResponse.ret != 0) {
                TMLog.w(TAG, " \u540e\u53f0\u8fd4\u56de\u7684ret\u9519\u8bef\uff0c\u9519\u8bef\u503c\u4e3a\uff1a" + getAppSimpleDetailResponse.ret);
                this.mListener.onExchangedURLSucceed(null, false);
                return;
            }
            ArrayList<AppSimpleDetail> arrayList = getAppSimpleDetailResponse.appSimpleDetailList;
            if (arrayList != null && arrayList.size() > 0) {
                this.mListener.onExchangedURLSucceed(arrayList, true);
            } else {
                TMLog.w(TAG, " appDetails \u4e3a\u7a7a!!");
                this.mListener.onExchangedURLSucceed(null, false);
            }
        }
    }

    public boolean sendReuqest(ArrayList<AppDetailParam> arrayList) {
        GetAppSimpleDetailRequest getAppSimpleDetailRequest = new GetAppSimpleDetailRequest();
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        getAppSimpleDetailRequest.appReqList = arrayList;
        super.sendRequest(getAppSimpleDetailRequest);
        return true;
    }
}
