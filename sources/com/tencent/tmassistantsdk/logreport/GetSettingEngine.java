package com.tencent.tmassistantsdk.logreport;

import com.tencent.tmassistantsdk.network.GetSettingHttpRequest;
import com.tencent.tmassistantsdk.network.IGetSettingHttpListener;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import com.tencent.tmassistantsdk.protocol.jce.GetSettingsRequest;
import com.tencent.tmassistantsdk.protocol.jce.GetSettingsResponse;
import com.tencent.tmassistantsdk.protocol.jce.SettingsCfg;
import com.tencent.tmassistantsdk.protocol.jce.StatCfg;
import com.tencent.tmassistantsdk.util.GlobalUtil;
import com.tencent.tmassistantsdk.util.TMLog;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class GetSettingEngine implements IGetSettingHttpListener {
    protected static final String TAG = "GetSettingEngine";
    protected static GetSettingEngine mInstance;
    protected GetSettingHttpRequest httpRequest = null;

    public static synchronized GetSettingEngine getInstance() {
        if (mInstance == null) {
            mInstance = new GetSettingEngine();
        }
        return mInstance;
    }

    public synchronized void cancleRequest() {
        GetSettingHttpRequest getSettingHttpRequest = this.httpRequest;
        if (getSettingHttpRequest != null) {
            getSettingHttpRequest.cancleRequest();
            this.httpRequest = null;
        }
    }

    @Override // com.tencent.tmassistantsdk.network.IGetSettingHttpListener
    public void onSettingHttpRequestFinish(GetSettingsRequest getSettingsRequest, GetSettingsResponse getSettingsResponse, boolean z16) {
        SettingsCfg settingsCfg;
        byte[] bArr;
        this.httpRequest = null;
        if (!z16) {
            TMLog.i(TAG, "get settings failed!");
            return;
        }
        ArrayList<SettingsCfg> arrayList = getSettingsResponse.settings;
        if (arrayList != null && arrayList.size() > 0 && (settingsCfg = getSettingsResponse.settings.get(0)) != null && (bArr = settingsCfg.cfg) != null) {
            StatCfg statCfg = (StatCfg) ProtocolPackage.bytes2JceObj(bArr, StatCfg.class);
            if (statCfg != null) {
                GlobalUtil.getInstance().setNetTypeValue(statCfg.netType);
            } else {
                TMLog.i(TAG, "response  StatCfg is null !");
            }
        }
        TMLog.i(TAG, "response.settings is null !");
    }

    public void sendRequest() {
        if (this.httpRequest != null) {
            return;
        }
        GetSettingHttpRequest getSettingHttpRequest = new GetSettingHttpRequest();
        this.httpRequest = getSettingHttpRequest;
        getSettingHttpRequest.setGetSettingHttpListener(this);
        this.httpRequest.sendSettingRequest();
    }
}
