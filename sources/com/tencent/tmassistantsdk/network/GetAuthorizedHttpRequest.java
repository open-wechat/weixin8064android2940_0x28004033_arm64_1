package com.tencent.tmassistantsdk.network;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.TMOpenSDKAuthorizedInfo;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.ActionButton;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.AuthorizedResult;
import com.tencent.tmassistantsdk.openSDK.opensdktomsdk.data.TipsInfo;
import com.tencent.tmassistantsdk.util.TMLog;
import java.net.URLEncoder;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class GetAuthorizedHttpRequest extends GetHttpRequest {
    protected static final String TAG = "GetAuthorizedHttpRequest";
    protected IGetAuthorizedHttpRequestListenner mGetAuthorizedListener = null;

    private String authorizedInfoToString(TMOpenSDKAuthorizedInfo tMOpenSDKAuthorizedInfo) {
        return ((((((((((("?appId=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.appId)) + "&userId=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.userId)) + "&userIdType=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.userIdType)) + "&identityInfo=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.identityInfo)) + "&identityType=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.identityType)) + "&gamePackageName=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.gamePackageName)) + "&gameVersionCode=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.gameVersionCode)) + "&gameChannelId=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.gameChannelId)) + "&actionFlag=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.actionFlag)) + "&verifyType=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.verifyType)) + "&via=" + URLEncoder.encode(tMOpenSDKAuthorizedInfo.via)) + "&actionType=" + tMOpenSDKAuthorizedInfo.actionType;
    }

    private AuthorizedResult jsonObjectToRespData(JSONObject jSONObject) throws JSONException {
        TipsInfo tipsInfo;
        AuthorizedResult authorizedResult = new AuthorizedResult();
        authorizedResult.hasAuthoried = jSONObject.getInt("hasAuthoried");
        authorizedResult.errorCode = jSONObject.getInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE);
        authorizedResult.downloadUrl = jSONObject.getString("downloadUrl");
        authorizedResult.versionCode = jSONObject.getInt(AssistantStore.DownloadInfos.DownloadInfoColumns.VERSIONCODE);
        JSONObject jSONObject2 = jSONObject.getJSONObject("tipsInfo");
        if (jSONObject2 == null || jSONObject2.length() <= 0) {
            tipsInfo = null;
        } else {
            tipsInfo = new TipsInfo();
            tipsInfo.title = jSONObject2.getString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            tipsInfo.content = jSONObject2.getString("content");
            JSONArray jSONArray = jSONObject2.getJSONArray("actionButton");
            ArrayList<ActionButton> arrayList = new ArrayList<>();
            if (jSONArray != null && jSONArray.length() > 0) {
                for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                    ActionButton actionButton = new ActionButton();
                    actionButton.textInstalled = jSONArray.getJSONObject(i16).getString("textInstalled");
                    actionButton.textUninstalled = jSONArray.getJSONObject(i16).getString("textUninstalled");
                    actionButton.jumpType = jSONArray.getJSONObject(i16).getInt("jumpType");
                    actionButton.jumpUrl = jSONArray.getJSONObject(i16).getString("jumpUrl");
                    arrayList.add(actionButton);
                }
            }
            tipsInfo.actionButton = arrayList;
        }
        authorizedResult.tipsInfo = tipsInfo;
        TMLog.i(TAG, "dataInfo :" + authorizedResult.toString());
        return authorizedResult;
    }

    @Override // com.tencent.tmassistantsdk.network.GetHttpRequest
    public void onFinished(JSONObject jSONObject, int i16) {
        IGetAuthorizedHttpRequestListenner iGetAuthorizedHttpRequestListenner = this.mGetAuthorizedListener;
        if (iGetAuthorizedHttpRequestListenner == null) {
            TMLog.i(TAG, "mGetAuthorizedListener is null !");
            return;
        }
        try {
            if (i16 != 0 || jSONObject == null) {
                iGetAuthorizedHttpRequestListenner.onGetAuthorizedRequestFinished(null, i16);
            } else {
                AuthorizedResult authorizedResultJsonObjectToRespData = jsonObjectToRespData(jSONObject);
                if (authorizedResultJsonObjectToRespData != null) {
                    this.mGetAuthorizedListener.onGetAuthorizedRequestFinished(authorizedResultJsonObjectToRespData, 0);
                }
            }
        } catch (JSONException e16) {
            this.mGetAuthorizedListener.onGetAuthorizedRequestFinished(null, 704);
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    public void sendRequest(TMOpenSDKAuthorizedInfo tMOpenSDKAuthorizedInfo) {
        if (tMOpenSDKAuthorizedInfo != null) {
            super.sendData(authorizedInfoToString(tMOpenSDKAuthorizedInfo));
        }
    }

    public void setListenner(IGetAuthorizedHttpRequestListenner iGetAuthorizedHttpRequestListenner) {
        this.mGetAuthorizedListener = iGetAuthorizedHttpRequestListenner;
    }
}
