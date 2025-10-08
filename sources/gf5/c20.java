package gf5;

/* loaded from: classes9.dex */
public enum c20 implements com.tencent.mm.protobuf.h {
    kUnknown(0),
    kMusicDiscoverPreLoad(1),
    kAudioDiscoverInsertion(2),
    kMusicRecentList(3),
    kMusicCategoryPreLoad(4),
    kMusicClientInsertion(5),
    kMusicClientInsertionSyncRecentList(6),
    kMusicRefreshDiscoverLine(7);


    /* renamed from: d, reason: collision with root package name */
    public final int f238769d;

    c20(int i16) {
        this.f238769d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238769d;
    }
}
