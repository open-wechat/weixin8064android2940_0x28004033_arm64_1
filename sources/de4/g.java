package de4;

/* loaded from: classes13.dex */
public enum g implements com.tencent.mm.protobuf.h {
    RINGING_CALLEE(1),
    RINGING_CALLER(2),
    CALLING_CALLEE(3),
    CALLING_CALLER(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f210677d;

    g(int i16) {
        this.f210677d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210677d;
    }
}
