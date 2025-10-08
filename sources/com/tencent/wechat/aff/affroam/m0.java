package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public enum m0 implements com.tencent.mm.protobuf.h {
    kDefault(0),
    /* JADX INFO: Fake field, exist only in values array */
    kShouldPause(1),
    kShouldDowngrade(2),
    /* JADX INFO: Fake field, exist only in values array */
    kCouldResume(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f202500d;

    m0(int i16) {
        this.f202500d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202500d;
    }
}
