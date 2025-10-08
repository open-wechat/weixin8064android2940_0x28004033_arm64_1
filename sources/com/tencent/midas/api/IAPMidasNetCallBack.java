package com.tencent.midas.api;

/* loaded from: classes15.dex */
public interface IAPMidasNetCallBack {
    void MidasNetError(String str, int i16, String str2);

    void MidasNetFinish(String str, String str2);

    void MidasNetStop(String str);
}
