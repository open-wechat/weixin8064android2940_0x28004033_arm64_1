package gf5;

/* loaded from: classes9.dex */
public enum kc0 implements com.tencent.mm.protobuf.h {
    Idle(0),
    Playing(1),
    Loading(2),
    Paused(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f241619d;

    kc0(int i16) {
        this.f241619d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241619d;
    }
}
