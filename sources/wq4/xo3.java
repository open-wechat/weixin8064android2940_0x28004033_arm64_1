package wq4;

/* loaded from: classes6.dex */
public enum xo3 implements com.tencent.mm.protobuf.h {
    kIdTypeNone(0),
    kIdTypeFeedId(2),
    kIdTypeListenId(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f414528d;

    xo3(int i16) {
        this.f414528d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f414528d;
    }
}
