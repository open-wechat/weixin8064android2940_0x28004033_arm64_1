package com.tencent.mm.plugin.vqm;

/* loaded from: classes14.dex */
public enum b0 implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    Common(0),
    /* JADX INFO: Fake field, exist only in values array */
    Audio(1),
    /* JADX INFO: Fake field, exist only in values array */
    Visual(2),
    Matrix(3),
    /* JADX INFO: Fake field, exist only in values array */
    Wxconf(4),
    /* JADX INFO: Fake field, exist only in values array */
    Systemauth(5),
    Notification(6),
    App(7);


    /* renamed from: d, reason: collision with root package name */
    public final int f167315d;

    b0(int i16) {
        this.f167315d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f167315d;
    }
}
