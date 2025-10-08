package wq4;

/* loaded from: classes6.dex */
public enum fo0 implements com.tencent.mm.protobuf.h {
    MediaTypePic(1),
    MediaTypeAudio(2),
    MediaTypeNone(0),
    MediaTypeVideo(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f399239d;

    fo0(int i16) {
        this.f399239d = i16;
    }

    @Override // com.tencent.mm.protobuf.h
    public final int getNumber() {
        return this.f399239d;
    }
}
