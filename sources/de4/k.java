package de4;

/* loaded from: classes13.dex */
public enum k implements com.tencent.mm.protobuf.h {
    MP_MALE(0),
    MP_FEMALE(1),
    MP_UNKOWN(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f210703d;

    k(int i16) {
        this.f210703d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210703d;
    }
}
