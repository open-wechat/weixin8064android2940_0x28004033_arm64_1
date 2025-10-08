package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public enum n0 implements com.tencent.mm.protobuf.h {
    STATUS_NORMAL(0),
    STATUS_ERROR(1),
    STATUS_PREPARING(2),
    STATUS_RUNNING(3),
    STATUS_IMPORTING(4),
    STATUS_DELETING(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f202515d;

    n0(int i16) {
        this.f202515d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f202515d;
    }
}
