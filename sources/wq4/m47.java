package wq4;

/* loaded from: classes3.dex */
public enum m47 implements com.tencent.mm.protobuf.h {
    FinderLiveVoiceSubMode_SingleVoiceRoom(1),
    FinderLiveVoiceSubMode_MultiVoiceRoom(2),
    FinderLiveVoiceSubMode_KtvVoiceRoom(8);


    /* renamed from: d, reason: collision with root package name */
    public final int f404671d;

    m47(int i16) {
        this.f404671d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f404671d;
    }
}
