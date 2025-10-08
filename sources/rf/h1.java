package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum h1 implements p6 {
    StickerDecoderTypePlatform(0),
    StickerDecoderTypeWxAM(1),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344755d;

    static {
        values();
    }

    h1(int i16) {
        this.f344755d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344755d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
