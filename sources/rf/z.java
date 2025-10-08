package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum z implements p6 {
    ContentRotationModeNone(0),
    ContentRotationModeCCW90(1),
    ContentRotationMode180(2),
    ContentRotationModeCW90(3),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344870d;

    static {
        values();
    }

    z(int i16) {
        this.f344870d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344870d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
