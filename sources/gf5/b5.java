package gf5;

/* loaded from: classes8.dex */
public enum b5 implements com.tencent.mm.protobuf.h {
    EcsDecryptWordRespFlag_None(0),
    EcsDecryptWordRespFlag_IsSelf(1),
    EcsDecryptWordRespFlag_IsNotSelf(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f238485d;

    b5(int i16) {
        this.f238485d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238485d;
    }
}
