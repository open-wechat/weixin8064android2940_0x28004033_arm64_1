package if5;

/* loaded from: classes13.dex */
public enum h implements com.tencent.mm.protobuf.h {
    Weixin(0),
    MP(1),
    Finder(2),
    Fake(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f269842d;

    h(int i16) {
        this.f269842d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f269842d;
    }
}
