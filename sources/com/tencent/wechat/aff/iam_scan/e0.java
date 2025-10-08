package com.tencent.wechat.aff.iam_scan;

/* loaded from: classes13.dex */
public enum e0 implements com.tencent.mm.protobuf.h {
    UNKNOWN(0),
    SCAN(1),
    SCAN_MERGE(2),
    SCAN_GALLERY(3),
    LONG_PRESS_IMAGE(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f202818d;

    e0(int i16) {
        this.f202818d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202818d;
    }
}
