package qj5;

import uj5.w;

/* loaded from: classes12.dex */
public enum o implements w {
    NONE(0, 0),
    INTERNAL_TO_CLASS_ID(1, 1),
    DESC_TO_CLASS_ID(2, 2);


    /* renamed from: d, reason: collision with root package name */
    public final int f337664d;

    o(int i16, int i17) {
        this.f337664d = i17;
    }

    @Override // uj5.w
    public final int getNumber() {
        return this.f337664d;
    }
}
