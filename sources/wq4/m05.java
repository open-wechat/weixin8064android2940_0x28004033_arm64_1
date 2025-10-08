package wq4;

/* loaded from: classes12.dex */
public enum m05 implements com.tencent.mm.protobuf.h {
    IMAGE(1),
    VIDEO(2),
    ARCHIVE(3),
    DOCUMENT(0);


    /* renamed from: d, reason: collision with root package name */
    public final int f404575d;

    m05(int i16) {
        this.f404575d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f404575d;
    }
}
