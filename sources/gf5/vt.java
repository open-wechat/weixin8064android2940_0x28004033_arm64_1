package gf5;

/* loaded from: classes2.dex */
public enum vt implements com.tencent.mm.protobuf.h {
    Unknown(0),
    On(1),
    Off(2),
    Deleted(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f245609d;

    vt(int i16) {
        this.f245609d = i16;
    }

    public static vt a(int i16) {
        if (i16 == 0) {
            return Unknown;
        }
        if (i16 == 1) {
            return On;
        }
        if (i16 == 2) {
            return Off;
        }
        if (i16 != 3) {
            return null;
        }
        return Deleted;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f245609d;
    }
}
