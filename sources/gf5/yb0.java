package gf5;

/* loaded from: classes2.dex */
public enum yb0 implements com.tencent.mm.protobuf.h {
    TingMusicSquareLoadingStatus_Idle(0),
    TingMusicSquareLoadingStatus_LoadingFirstPage(1),
    TingMusicSquareLoadingStatus_LoadingMorePage(2),
    TingMusicSquareLoadingStatus_Error(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f246364d;

    yb0(int i16) {
        this.f246364d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246364d;
    }
}
