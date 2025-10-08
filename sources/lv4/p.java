package lv4;

import com.google.protobuf.p6;

/* loaded from: classes13.dex */
public enum p implements p6 {
    PbDefault(0),
    /* JADX INFO: Fake field, exist only in values array */
    PbForbidOutside(1),
    PbJumpBack(2),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f301030d;

    static {
        values();
    }

    p(int i16) {
        this.f301030d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f301030d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
