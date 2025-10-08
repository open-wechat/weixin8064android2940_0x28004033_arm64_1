package gf5;

/* loaded from: classes9.dex */
public enum jd0 implements com.tencent.mm.protobuf.h {
    StatusXmlUpdateNone(0),
    StatusXmlUpdateExtInfo(1),
    StatusXmlDelete(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f241308d;

    jd0(int i16) {
        this.f241308d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f241308d;
    }
}
