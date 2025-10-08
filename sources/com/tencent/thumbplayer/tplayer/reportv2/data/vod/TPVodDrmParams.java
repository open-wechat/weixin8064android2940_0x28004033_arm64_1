package com.tencent.thumbplayer.tplayer.reportv2.data.vod;

import com.tencent.thumbplayer.tplayer.reportv2.data.TPCommonParams;

/* loaded from: classes15.dex */
public class TPVodDrmParams extends TPCommonParams {

    @TPCommonParams.TPReportParam(key = "certificateetimems")
    private long mCertificateETimeMs;

    @TPCommonParams.TPReportParam(key = "certificatestimems")
    private long mCertificateSTimeMs;

    @TPCommonParams.TPReportParam(key = "getkeyreqetimems")
    private long mGetKeyReqETimeMs;

    @TPCommonParams.TPReportParam(key = "getkeyreqstimems")
    private long mGetKeyReqSTimeMs;

    @TPCommonParams.TPReportParam(key = "getprovisionreqetimems")
    private long mGetProvisionReqETimeMs;

    @TPCommonParams.TPReportParam(key = "getprovisionreqstimems")
    private long mGetProvisionReqSTimeMs;

    @TPCommonParams.TPReportParam(key = "licenseetimems")
    private long mLicenseETimeMs;

    @TPCommonParams.TPReportParam(key = "licensestimems")
    private long mLicenseSTimeMs;

    @TPCommonParams.TPReportParam(key = "opensessionetimems")
    private long mOpenSessionETimeMs;

    @TPCommonParams.TPReportParam(key = "opensessionstimems")
    private long mOpenSessionSTimeMs;

    @TPCommonParams.TPReportParam(key = "providekeyrespetimems")
    private long mProvideKeyRespETimeMs;

    @TPCommonParams.TPReportParam(key = "providekeyrespstimems")
    private long mProvideKeyRespSTimeMs;

    @TPCommonParams.TPReportParam(key = "provideprovisionrespetimems")
    private long mProvideProvisionRespETimeMs;

    @TPCommonParams.TPReportParam(key = "provideprovisionrespstimems")
    private long mProvideProvisionRespSTimeMs;

    @TPCommonParams.TPReportParam(key = "recvkeyresptimems")
    private long mRecvKeyRespTimeMs;

    @TPCommonParams.TPReportParam(key = "recvprovisionresptimems")
    private long mRecvProvisionRespTimeMs;

    @TPCommonParams.TPReportParam(key = "sendkeyreqtimems")
    private long mSendKeyReqTimeMs;

    @TPCommonParams.TPReportParam(key = "sendprovisionreqtimems")
    private long mSendProvisionReqTimeMs;

    @TPCommonParams.TPReportParam(key = "drmtype")
    private int mDrmType = -1;

    @TPCommonParams.TPReportParam(key = "securelevel")
    private int mSecureLevel = -1;

    @TPCommonParams.TPReportParam(key = "preparestimems")
    private long mPrepareSTimeMs = 0;

    @TPCommonParams.TPReportParam(key = "prepareetimems")
    private long mPrepareETimeMs = 0;

    @TPCommonParams.TPReportParam(key = "supportsecuredecoder")
    private int mSupportSecureDecoder = -1;

    @TPCommonParams.TPReportParam(key = "supportsecuredecrypt")
    private int mSupportSecureDecrypt = -1;

    @TPCommonParams.TPReportParam(key = "componentname")
    private String mComponentName = "";

    public long getCertificateETimeMs() {
        return this.mCertificateETimeMs;
    }

    public long getCertificateSTimeMs() {
        return this.mCertificateSTimeMs;
    }

    public String getComponentName() {
        return this.mComponentName;
    }

    public int getDrmType() {
        return this.mDrmType;
    }

    public long getGetKeyReqETimeMs() {
        return this.mGetKeyReqETimeMs;
    }

    public long getGetKeyReqSTimeMs() {
        return this.mGetKeyReqSTimeMs;
    }

    public long getGetProvisionReqETimeMs() {
        return this.mGetProvisionReqETimeMs;
    }

    public long getGetProvisionReqSTimeMs() {
        return this.mGetProvisionReqSTimeMs;
    }

    public long getLicenseETimeMs() {
        return this.mLicenseETimeMs;
    }

    public long getLicenseSTimeMs() {
        return this.mLicenseSTimeMs;
    }

    public long getOpenSessionETimeMs() {
        return this.mOpenSessionETimeMs;
    }

    public long getOpenSessionSTimeMs() {
        return this.mOpenSessionSTimeMs;
    }

    public long getPrepareETimeMs() {
        return this.mPrepareETimeMs;
    }

    public long getPrepareSTimeMs() {
        return this.mPrepareSTimeMs;
    }

    public long getProvideKeyRespETimeMs() {
        return this.mProvideKeyRespETimeMs;
    }

    public long getProvideKeyRespSTimeMs() {
        return this.mProvideKeyRespSTimeMs;
    }

    public long getProvideProvisionRespETimeMs() {
        return this.mProvideProvisionRespETimeMs;
    }

    public long getProvideProvisionRespSTimeMs() {
        return this.mProvideProvisionRespSTimeMs;
    }

    public long getRecvKeyRespTimeMs() {
        return this.mRecvKeyRespTimeMs;
    }

    public long getRecvProvisionRespTimeMs() {
        return this.mRecvProvisionRespTimeMs;
    }

    public int getSecureLevel() {
        return this.mSecureLevel;
    }

    public long getSendKeyReqTimeMs() {
        return this.mSendKeyReqTimeMs;
    }

    public long getSendProvisionReqTimeMs() {
        return this.mSendProvisionReqTimeMs;
    }

    public int getSupportSecureDecoder() {
        return this.mSupportSecureDecoder;
    }

    public int getSupportSecureDecrypt() {
        return this.mSupportSecureDecrypt;
    }

    public void setCertificateETimeMs(long j16) {
        this.mCertificateETimeMs = j16;
    }

    public void setCertificateSTimeMs(long j16) {
        this.mCertificateSTimeMs = j16;
    }

    public void setComponentName(String str) {
        this.mComponentName = str;
    }

    public void setDrmType(int i16) {
        this.mDrmType = i16;
    }

    public void setGetKeyReqETimeMs(long j16) {
        this.mGetKeyReqETimeMs = j16;
    }

    public void setGetKeyReqSTimeMs(long j16) {
        this.mGetKeyReqSTimeMs = j16;
    }

    public void setGetProvisionReqETimeMs(long j16) {
        this.mGetProvisionReqETimeMs = j16;
    }

    public void setGetProvisionReqSTimeMs(long j16) {
        this.mGetProvisionReqSTimeMs = j16;
    }

    public void setLicenseETimeMs(long j16) {
        this.mLicenseETimeMs = j16;
    }

    public void setLicenseSTimeMs(long j16) {
        this.mLicenseSTimeMs = j16;
    }

    public void setOpenSessionETimeMs(long j16) {
        this.mOpenSessionETimeMs = j16;
    }

    public void setOpenSessionSTimeMs(long j16) {
        this.mOpenSessionSTimeMs = j16;
    }

    public void setPrepareETimeMs(long j16) {
        this.mPrepareETimeMs = j16;
    }

    public void setPrepareSTimeMs(long j16) {
        this.mPrepareSTimeMs = j16;
    }

    public void setProvideKeyRespETimeMs(long j16) {
        this.mProvideKeyRespETimeMs = j16;
    }

    public void setProvideKeyRespSTimeMs(long j16) {
        this.mProvideKeyRespSTimeMs = j16;
    }

    public void setProvideProvisionRespETimeMs(long j16) {
        this.mProvideProvisionRespETimeMs = j16;
    }

    public void setProvideProvisionRespSTimeMs(long j16) {
        this.mProvideProvisionRespSTimeMs = j16;
    }

    public void setRecvKeyRespTimeMs(long j16) {
        this.mRecvKeyRespTimeMs = j16;
    }

    public void setRecvProvisionRespTimeMs(long j16) {
        this.mRecvProvisionRespTimeMs = j16;
    }

    public void setSecureLevel(int i16) {
        this.mSecureLevel = i16;
    }

    public void setSendKeyReqTimeMs(long j16) {
        this.mSendKeyReqTimeMs = j16;
    }

    public void setSendProvisionReqTimeMs(long j16) {
        this.mSendProvisionReqTimeMs = j16;
    }

    public void setSupportSecureDecoder(int i16) {
        this.mSupportSecureDecoder = i16;
    }

    public void setSupportSecureDecrypt(int i16) {
        this.mSupportSecureDecrypt = i16;
    }
}
