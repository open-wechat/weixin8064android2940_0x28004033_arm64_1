package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum l implements p6 {
    CanvasOriginTypeTopLeft(0),
    CanvasOriginTypeBottomLeft(1),
    UNRECOGNIZED(-1);


    /* renamed from: d, reason: collision with root package name */
    public final int f344777d;

    static {
        values();
    }

    l(int i16) {
        this.f344777d = i16;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f344777d;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
