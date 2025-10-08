package com.tencent.wechat.zidl;

import com.tencent.wechat.zidl.ZidlBrush;

/* loaded from: classes14.dex */
public interface MagicSclBizFlutterApi {

    public interface Callback {
        void onInvokeBizFlutterApiComplete(long j16, ZidlBrush.MagicSclBizApiResponse magicSclBizApiResponse);
    }

    void invokeBizFlutterApiAsync(long j16, String str, String str2, byte[] bArr);

    void setCallback(Callback callback);
}
