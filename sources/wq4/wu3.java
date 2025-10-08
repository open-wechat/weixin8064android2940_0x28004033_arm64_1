package wq4;

/* loaded from: classes3.dex */
public enum wu3 implements com.tencent.mm.protobuf.h {
    LOADING(2),
    SUCCESS(0),
    FAILED(1);


    /* renamed from: d, reason: collision with root package name */
    public final int f413728d;

    wu3(int i16) {
        this.f413728d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f413728d;
    }
}
