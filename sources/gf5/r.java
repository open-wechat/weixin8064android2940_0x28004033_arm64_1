package gf5;

/* loaded from: classes8.dex */
public enum r implements com.tencent.mm.protobuf.h {
    SUCCESS(1),
    NO_CHAT_LOG(2),
    MATCH_FAIL(3),
    QRCODE_EXPIRED(4),
    OTHER_ERROR(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f243844d;

    r(int i16) {
        this.f243844d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f243844d;
    }
}
