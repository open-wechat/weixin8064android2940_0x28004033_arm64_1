package gf5;

/* loaded from: classes10.dex */
public enum c70 implements com.tencent.mm.protobuf.h {
    NotUseReadType(0),
    Read(1),
    Unread(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f238835d;

    c70(int i16) {
        this.f238835d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238835d;
    }
}
