package gf5;

/* loaded from: classes9.dex */
public enum tu implements com.tencent.mm.protobuf.h {
    nullType(0),
    intType(1),
    floatType(2),
    boolType(3),
    stringType(4),
    bytesType(5),
    mapType(6),
    listType(7);


    /* renamed from: d, reason: collision with root package name */
    public final int f244787d;

    tu(int i16) {
        this.f244787d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f244787d;
    }
}
