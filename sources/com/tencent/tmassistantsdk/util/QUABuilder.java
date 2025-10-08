package com.tencent.tmassistantsdk.util;

import android.text.TextUtils;

/* loaded from: classes11.dex */
public final class QUABuilder {
    public String mAdrRelease;
    public String mBuildNo;
    public String mChannel;
    public String mChannelId;
    public int mDeviceHeight;
    public int mDeviceWidth;
    public int mRootStatus;
    public String mUA;
    public String mVersionName;

    private String getAppSpec() {
        StringBuffer stringBuffer = new StringBuffer("0");
        stringBuffer.append(this.mVersionName.subSequence(0, 1));
        stringBuffer.append(this.mBuildNo);
        return stringBuffer.toString();
    }

    public String get() {
        String appSpec = getAppSpec();
        StringBuffer stringBuffer = new StringBuffer("TMASDK_");
        stringBuffer.append(this.mVersionName);
        if (!TextUtils.isEmpty(this.mChannel)) {
            stringBuffer.append("_");
            stringBuffer.append(this.mChannel);
        }
        stringBuffer.append("/");
        stringBuffer.append(appSpec);
        stringBuffer.append("&NA/");
        stringBuffer.append(appSpec);
        stringBuffer.append("&");
        stringBuffer.append(this.mAdrRelease);
        stringBuffer.append("_");
        stringBuffer.append(this.mRootStatus);
        stringBuffer.append("&");
        stringBuffer.append(this.mDeviceWidth / 16);
        stringBuffer.append("_");
        stringBuffer.append(this.mDeviceHeight / 16);
        stringBuffer.append("_14&");
        stringBuffer.append(this.mUA);
        stringBuffer.append("&");
        stringBuffer.append(this.mChannelId);
        stringBuffer.append("&NA&V3");
        return stringBuffer.toString();
    }
}
