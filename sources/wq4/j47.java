package wq4;

/* loaded from: classes3.dex */
public enum j47 implements com.tencent.mm.protobuf.h {
    emFinderLiveGetMusicTabListType_Like(2),
    emFinderLiveGetMusicTabListType_Recommend(3),
    emFinderLiveGetMusicTabListType_FinderMusic(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f402084d;

    j47(int i16) {
        this.f402084d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f402084d;
    }
}
