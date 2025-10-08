package com.tencent.wechat.aff.newlife;

/* loaded from: classes14.dex */
public interface AffNewLifeDartToNativeManagerBase {

    public interface Callback {
        void onSayHhelloComplete(int i16, String str);
    }

    void sayHhelloAsync(int i16, String str);

    void setCallback(Callback callback);
}
