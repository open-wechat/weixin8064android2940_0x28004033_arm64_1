package gf5;

/* loaded from: classes2.dex */
public enum zp implements com.tencent.mm.protobuf.h {
    Chinese(0),
    English(1),
    Origin(2),
    Invalid(30000);


    /* renamed from: d, reason: collision with root package name */
    public final int f246731d;

    zp(int i16) {
        this.f246731d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f246731d;
    }
}
