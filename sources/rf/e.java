package rf;

import com.google.protobuf.p6;

/* loaded from: classes14.dex */
public enum e implements p6 {
    FILE_PATH(2),
    PH_LOCAL_IDENTIFIER(3),
    IDENTIFIER_NOT_SET(0);


    /* renamed from: d, reason: collision with root package name */
    public final int f344744d;

    e(int i16) {
        this.f344744d = i16;
    }

    @Override // com.google.protobuf.p6
    public int getNumber() {
        return this.f344744d;
    }
}
