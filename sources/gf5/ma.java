package gf5;

/* loaded from: classes8.dex */
public enum ma implements com.tencent.mm.protobuf.h {
    Normal(1),
    ReturnFinder(2),
    ChangeTag(3),
    JumpOther(4);


    /* renamed from: d, reason: collision with root package name */
    public final int f242269d;

    ma(int i16) {
        this.f242269d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f242269d;
    }
}
