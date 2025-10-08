package gf5;

/* loaded from: classes10.dex */
public enum t3 implements com.tencent.mm.protobuf.h {
    NormalState(0),
    ServerDelete(1),
    LocalDelete(2),
    Posting(3),
    Fail(4),
    Fail_Retry(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f244513d;

    t3(int i16) {
        this.f244513d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f244513d;
    }
}
