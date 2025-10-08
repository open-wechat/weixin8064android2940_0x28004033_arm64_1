package wq4;

/* loaded from: classes.dex */
public enum hl4 implements com.tencent.mm.protobuf.h {
    Auto(0),
    Manual(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f400889d;

    hl4(int i16) {
        this.f400889d = i16;
    }

    public static hl4 a(int i16) {
        if (i16 == 0) {
            return Auto;
        }
        if (i16 != 1) {
            return null;
        }
        return Manual;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f400889d;
    }
}
