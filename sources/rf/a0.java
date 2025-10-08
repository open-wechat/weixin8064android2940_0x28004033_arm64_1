package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum a0 implements p6 {
    ContentScaleModeCenter(0),
    ContentScaleModeFill(1),
    ContentScaleModeAspectFit(2),
    ContentScaleModeAspectFill(3),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344713d;

    static {
        values();
    }

    a0(int i16) {
        this.f344713d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344713d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
