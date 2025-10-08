package gf5;

/* loaded from: classes4.dex */
public enum n8 implements com.tencent.mm.protobuf.h {
    NET_NULL(0),
    NET_WIFI(1),
    NET_2G(2),
    NET_3G(3),
    NET_4G(4),
    NET_5G(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f242694d;

    n8(int i16) {
        this.f242694d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f242694d;
    }
}
