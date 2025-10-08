package de4;

/* loaded from: classes13.dex */
public enum w implements com.tencent.mm.protobuf.h {
    SHUTDOWN_CODE_OTHER_APP_BROKEN(1),
    SHUTDOWN_CODE_CRASH(2),
    SHUTDOWN_CODE_WEAK_NET_BROKEN(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f210780d;

    w(int i16) {
        this.f210780d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210780d;
    }
}
