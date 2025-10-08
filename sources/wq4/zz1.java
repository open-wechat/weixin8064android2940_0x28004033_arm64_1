package wq4;

/* loaded from: classes.dex */
public enum zz1 implements com.tencent.mm.protobuf.h {
    kActionType_ExplainProduct(6),
    kActionType_CreateNotice(8),
    kActionType_SetLiveRoomCoverImg(3),
    kActionType_CreateLottery(7),
    kActionType_ShareLive(1),
    kActionType_SetWishList(5),
    kActionType_SetBackGroundMusic(2),
    /* JADX INFO: Fake field, exist only in values array */
    kActionType_UnKnown(0),
    kActionType_CreateFansClub(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f416509d;

    zz1(int i16) {
        this.f416509d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f416509d;
    }
}
