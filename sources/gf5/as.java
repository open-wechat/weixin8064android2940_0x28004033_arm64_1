package gf5;

/* loaded from: classes4.dex */
public enum as implements com.tencent.mm.protobuf.h {
    Pcm(1),
    Wav(2),
    Silk(3),
    Aac(4),
    M4a(5);


    /* renamed from: d, reason: collision with root package name */
    public final int f238378d;

    as(int i16) {
        this.f238378d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f238378d;
    }
}
