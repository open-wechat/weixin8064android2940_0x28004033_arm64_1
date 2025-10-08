package gf5;

/* loaded from: classes2.dex */
public enum r8 implements com.tencent.mm.protobuf.h {
    CollectionEnterType_Unknow(0),
    CollectionEnterType_Active(1),
    CollectionEnterType_Passive(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f243936d;

    r8(int i16) {
        this.f243936d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f243936d;
    }
}
