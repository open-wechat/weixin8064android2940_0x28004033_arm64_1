package lv4;

import com.google.protobuf.p6;

/* loaded from: classes13.dex */
public enum u implements p6 {
    UnknownType(0),
    Video(1),
    Audio(2),
    Image(3),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f301089d;

    static {
        values();
    }

    u(int i16) {
        this.f301089d = i16;
    }

    public static u a(int i16) {
        if (i16 == 0) {
            return UnknownType;
        }
        if (i16 == 1) {
            return Video;
        }
        if (i16 == 2) {
            return Audio;
        }
        if (i16 != 3) {
            return null;
        }
        return Image;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f301089d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
