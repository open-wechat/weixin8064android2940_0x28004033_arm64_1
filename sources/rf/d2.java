package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum d2 implements p6 {
    TimingFillModeNone(0),
    TimingFillModeLooping(1),
    TimingFillModeLastFrame(2),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344739d;

    static {
        values();
    }

    d2(int i16) {
        this.f344739d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344739d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
