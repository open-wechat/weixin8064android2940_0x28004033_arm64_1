package com.tencent.mapsdk.shell.events;

/* loaded from: classes11.dex */
public class NetFlowEventModel {
    public String bizType;
    public double downloadFlow;
    public long downloadTime;
    public int errorCode;
    public final String eventCode = "cm_nf";
    public double uploadFlow;
    public long uploadTime;
    public String url;

    public NetFlowEventModel(double d16, double d17, long j16, long j17, int i16, String str, String str2) {
        this.uploadFlow = d16;
        this.downloadFlow = d17;
        this.uploadTime = j16;
        this.downloadTime = j17;
        this.errorCode = i16;
        this.url = str;
        this.bizType = str2;
    }

    public NetFlowEventModel() {
    }
}
