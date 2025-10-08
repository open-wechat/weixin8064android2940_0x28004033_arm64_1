package de4;

/* loaded from: classes12.dex */
public enum f implements com.tencent.mm.protobuf.h {
    SPEAKER(1),
    EARPIECE(2),
    HEADSET(3),
    BLUETOOTH(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f210671d;

    f(int i16) {
        this.f210671d = i16;
    }

    public static f a(int i16) {
        if (i16 == 1) {
            return SPEAKER;
        }
        if (i16 == 2) {
            return EARPIECE;
        }
        if (i16 == 3) {
            return HEADSET;
        }
        if (i16 != 4) {
            return null;
        }
        return BLUETOOTH;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f210671d;
    }
}
