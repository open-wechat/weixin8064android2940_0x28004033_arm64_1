package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes13.dex */
public enum m implements com.tencent.mm.protobuf.h {
    SCAN_VIDEO(1),
    SCAN_FILE(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f202882d;

    m(int i16) {
        this.f202882d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202882d;
    }
}
