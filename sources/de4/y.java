package de4;

/* loaded from: classes13.dex */
public enum y implements com.tencent.mm.protobuf.h {
    VOIPMP_SYSTEM_CALL_STATUS_IDLE(0),
    VOIPMP_SYSTEM_CALL_STATUS_RINGING(1),
    VOIPMP_SYSTEM_CALL_STATUS_OFFHOOK(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f210790d;

    y(int i16) {
        this.f210790d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210790d;
    }
}
