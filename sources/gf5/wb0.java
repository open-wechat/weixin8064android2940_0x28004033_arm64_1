package gf5;

/* loaded from: classes2.dex */
public enum wb0 implements com.tencent.mm.protobuf.h {
    TingMusicSquareFetchDataReason_None(0),
    TingMusicSquareFetchDataReason_Init(1),
    TingMusicSquareFetchDataReason_Reddot(2),
    TingMusicSquareFetchDataReason_PullDown(3),
    TingMusicSquareFetchDataReason_ClickErrorTips(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f245797d;

    wb0(int i16) {
        this.f245797d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f245797d;
    }
}
