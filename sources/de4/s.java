package de4;

/* loaded from: classes13.dex */
public enum s implements com.tencent.mm.protobuf.h {
    MP_ROOM_ROLE_CALLER(1),
    MP_ROOM_ROLE_CALLEE(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f210758d;

    s(int i16) {
        this.f210758d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210758d;
    }
}
