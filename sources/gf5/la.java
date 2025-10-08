package gf5;

/* loaded from: classes8.dex */
public enum la implements com.tencent.mm.protobuf.h {
    HOT(1),
    FRESH(2),
    LIVE(3),
    NAV_LIVE(4),
    FRESH_AFTER_CACHE(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f241943d;

    la(int i16) {
        this.f241943d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241943d;
    }
}
