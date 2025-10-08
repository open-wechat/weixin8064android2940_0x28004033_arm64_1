package gf5;

/* loaded from: classes9.dex */
public enum fc0 implements com.tencent.mm.protobuf.h {
    PlayTaskInfoPlayRateChanged(2),
    PlayTaskInfoPlayingItemReplaced(3),
    PlayTaskInfoStartPlayingItemReplace(4),
    PlayTaskInfoListRefresh(24),
    PlayTaskInfoNextListChanged(25);


    /* renamed from: d, reason: collision with root package name */
    public final int f239947d;

    fc0(int i16) {
        this.f239947d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f239947d;
    }
}
