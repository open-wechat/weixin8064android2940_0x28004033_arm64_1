package wq4;

/* loaded from: classes9.dex */
public enum p4 implements com.tencent.mm.protobuf.h {
    AddSongSourceType_MusicBoard(1),
    /* JADX INFO: Fake field, exist only in values array */
    AddSongSourceType_SongList(2),
    AddSongSourceType_Search(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f407038d;

    p4(int i16) {
        this.f407038d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f407038d;
    }
}
