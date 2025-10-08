package com.tencent.midas.api.request;

/* loaded from: classes14.dex */
public class APMidasDirectRequest extends APMidasBaseRequest {
    public String payInfo = "";
    public String reportDomain = "";
    public String reportSuffix = "";

    public String getPayInfo() {
        return this.payInfo;
    }

    public String getReportDomain() {
        return this.reportDomain;
    }

    public String getReportSuffix() {
        return this.reportSuffix;
    }

    public void setPayInfo(String str) {
        this.payInfo = str;
    }

    public void setReportDomain(String str) {
        this.reportDomain = str;
    }

    public void setReportSuffix(String str) {
        this.reportSuffix = str;
    }
}
