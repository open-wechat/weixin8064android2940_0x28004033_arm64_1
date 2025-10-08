package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes13.dex */
public enum p implements com.tencent.mm.protobuf.h {
    Unknown(-1),
    Android_Native(1),
    Android_CrossPlatform(2),
    Ohos_CrossPlatform(3),
    iOS_Native(4),
    iOS_CrossPlatform(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f202905d;

    p(int i16) {
        this.f202905d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202905d;
    }
}
