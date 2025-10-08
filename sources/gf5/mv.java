package gf5;

/* loaded from: classes7.dex */
public enum mv implements com.tencent.mm.protobuf.h {
    LiteAppEmoticonStoreStatus_UNKNOWN(0),
    LiteAppEmoticonStoreStatus_UNDOWNLOAD(1),
    LiteAppEmoticonStoreStatus_DOWNLOADING(2),
    LiteAppEmoticonStoreStatus_DOWNLOADED(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f242538d;

    mv(int i16) {
        this.f242538d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f242538d;
    }
}
