package de4;

/* loaded from: classes13.dex */
public enum v implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    SCREEN_STATE_UNSPECIFIED(0),
    SCREEN_STATE_SCREEN_ON(1),
    SCREEN_STATE_SCREEN_OFF(2),
    SCREEN_STATE_USER_PRESENT(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f210775d;

    v(int i16) {
        this.f210775d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210775d;
    }
}
