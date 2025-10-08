package gf5;

/* loaded from: classes14.dex */
public enum cf implements com.tencent.mm.protobuf.h {
    Unknown(0),
    Reward(1),
    GlobalReward(2),
    GameRank(3),
    Intimacy(4),
    Role(5),
    GameEsport(6),
    Concert(7),
    Invisiable(8),
    Member(9),
    Mysterious(10),
    GloryList(11),
    SuperFans(12),
    PayCnt(13),
    OrdinaryBuyer(14),
    Follower(15),
    FrequentWatch(16),
    SeniorBuyer(17),
    Anonymity(18),
    Location(19);


    /* renamed from: d, reason: collision with root package name */
    public final int f238988d;

    cf(int i16) {
        this.f238988d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238988d;
    }
}
