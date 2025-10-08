package gf5;

/* loaded from: classes2.dex */
public enum yi implements com.tencent.mm.protobuf.h {
    PkBattle(1),
    VoiceRoom(2),
    Game(3),
    KTV(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f246405d;

    yi(int i16) {
        this.f246405d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246405d;
    }
}
