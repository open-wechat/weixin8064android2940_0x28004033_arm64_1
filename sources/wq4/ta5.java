package wq4;

/* loaded from: classes9.dex */
public enum ta5 implements com.tencent.mm.protobuf.h {
    CACHE_TIME_HALF_HOUR(1),
    CACHE_TIME_SEVEN_DAY(6),
    CACHE_TIME_THIRTY_DAY(7),
    CACHE_TIME_MORE_THAN_THIRTY_DAY(8),
    CACHE_TIME_THREE_DAY(5),
    CACHE_TIME_SIX_HOUR(3),
    CACHE_TIME_ONE_HOUR(2),
    CACHE_TIME_ONE_DAY(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f410626d;

    ta5(int i16) {
        this.f410626d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f410626d;
    }
}
