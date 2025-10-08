package com.tencent.midas.data;

/* loaded from: classes15.dex */
public class APMultiProcessData {
    private String guid = "";
    private long payInterfaceTime = 0;
    private int intervalTime = 0;

    public String getGuid() {
        return this.guid;
    }

    public int getIntervalTime() {
        return this.intervalTime;
    }

    public long getPayInterfaceTime() {
        return this.payInterfaceTime;
    }

    public void setGuid(String str) {
        this.guid = str;
    }

    public void setIntervalTime(int i16) {
        this.intervalTime = i16;
    }

    public void setPayInterfaceTime(long j16) {
        this.payInterfaceTime = j16;
    }
}
