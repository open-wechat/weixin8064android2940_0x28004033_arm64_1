package com.tencent.mm.network;

import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public interface v0 {
    int getEncryptAlgo();

    boolean getIsLongPolling();

    boolean getIsUserCmd();

    int getLongPollingTimeout();

    int getNewDNSBusinessType();

    int getNewExtFlags();

    int getOptions();

    String getReqHost();

    og getReqObj();

    pg getRespObj();

    int getTimeOut();

    byte[] getTransHeader();

    int getType();

    String getUri();

    boolean isBindCellular();

    boolean isSingleSession();

    boolean keepAlive();

    void setBindCellular(boolean z16);

    void setConnectionInfo(String str);

    void setEncryptAlgo(int i16);

    void setNewDNSBusinessType(int i16);

    void setReqHost(String str);

    void setSingleSession(boolean z16);
}
