package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum c2 implements p6 {
    TimeTypeNumeric(0),
    TimeTypeInvalid(1),
    TimeTypePositiveInfinity(2),
    TimeTypeNegativeInfinity(3),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344731d;

    static {
        values();
    }

    c2(int i16) {
        this.f344731d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344731d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
