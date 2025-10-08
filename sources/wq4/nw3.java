package wq4;

/* loaded from: classes11.dex */
public enum nw3 implements com.tencent.mm.protobuf.h {
    PASSWORD(1),
    SIZE(3),
    FILES(2),
    NONE(0),
    DEPTH(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f406098d;

    nw3(int i16) {
        this.f406098d = i16;
    }

    public static nw3 a(int i16) {
        if (i16 == 0) {
            return NONE;
        }
        if (i16 == 1) {
            return PASSWORD;
        }
        if (i16 == 2) {
            return FILES;
        }
        if (i16 == 3) {
            return SIZE;
        }
        if (i16 != 4) {
            return null;
        }
        return DEPTH;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f406098d;
    }
}
