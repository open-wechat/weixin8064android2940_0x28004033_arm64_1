package gf5;

/* loaded from: classes2.dex */
public enum h1 implements com.tencent.mm.protobuf.h {
    UnKnown(0),
    RedDotLoad(1),
    ReLoad(2),
    NormalInitLoad(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f240499d;

    h1(int i16) {
        this.f240499d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f240499d;
    }
}
