package wq4;

/* loaded from: classes2.dex */
public enum n47 implements com.tencent.mm.protobuf.h {
    English(1),
    origin(2),
    Chinese(0);


    /* renamed from: d, reason: collision with root package name */
    public final int f405387d;

    n47(int i16) {
        this.f405387d = i16;
    }

    public static n47 a(int i16) {
        if (i16 == 0) {
            return Chinese;
        }
        if (i16 == 1) {
            return English;
        }
        if (i16 != 2) {
            return null;
        }
        return origin;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f405387d;
    }
}
