package wq4;

/* loaded from: classes6.dex */
public enum jf5 implements com.tencent.mm.protobuf.h {
    Resolution_540p(1),
    Resolution_1080p(3),
    Resolution_720p(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f402345d;

    jf5(int i16) {
        this.f402345d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f402345d;
    }
}
