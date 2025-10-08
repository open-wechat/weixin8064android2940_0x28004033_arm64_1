package gf5;

/* loaded from: classes2.dex */
public enum mg implements com.tencent.mm.protobuf.h {
    FinderLiveImgRatio_Default(0),
    FinderLiveImgRatio_16vs9(1),
    FinderLiveImgRatio_4vs3(2);


    /* renamed from: d, reason: collision with root package name */
    public final int f242476d;

    mg(int i16) {
        this.f242476d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f242476d;
    }
}
