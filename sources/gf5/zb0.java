package gf5;

/* loaded from: classes9.dex */
public enum zb0 implements com.tencent.mm.protobuf.h {
    TingNetType_Unknown(0),
    TingNetType_Wifi(1),
    TingNetType_2G(2),
    TingNetType_3G(3),
    TingNetType_4G(4),
    TingNetType_5G(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f246629d;

    zb0(int i16) {
        this.f246629d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246629d;
    }
}
