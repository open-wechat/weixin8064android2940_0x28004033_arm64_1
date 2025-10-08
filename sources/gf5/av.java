package gf5;

/* loaded from: classes8.dex */
public enum av implements com.tencent.mm.protobuf.h {
    /* JADX INFO: Fake field, exist only in values array */
    INIT_CMD_UNKNOWN(0),
    INIT_CMD_GET_CARD_HOLDER_ENTRANCE_INFO(1),
    INIT_CMD_GET_ECS_STRATEGY(2),
    INIT_CMD_GET_PRESENT_ENTRANCE_INFO(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f238392d;

    av(int i16) {
        this.f238392d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238392d;
    }
}
