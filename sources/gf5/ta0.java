package gf5;

/* loaded from: classes9.dex */
public enum ta0 implements com.tencent.mm.protobuf.h {
    TingAppDisplayMode_Unknown(0),
    TingAppDisplayMode_BottomBarPlayer(1),
    TingAppDisplayMode_FullscreenPlayer(2),
    TingAppDisplayMode_NonePlayer(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f244605d;

    ta0(int i16) {
        this.f244605d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f244605d;
    }
}
