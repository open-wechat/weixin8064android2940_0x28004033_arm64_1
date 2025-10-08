package com.google.protobuf;

/* loaded from: classes14.dex */
public enum s1 implements p6 {
    LABEL_OPTIONAL(1),
    LABEL_REQUIRED(2),
    LABEL_REPEATED(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f27101d;

    static {
        values();
    }

    s1(int i16) {
        this.f27101d = i16;
    }

    public static s1 a(int i16) {
        if (i16 == 1) {
            return LABEL_OPTIONAL;
        }
        if (i16 == 2) {
            return LABEL_REQUIRED;
        }
        if (i16 != 3) {
            return null;
        }
        return LABEL_REPEATED;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        return this.f27101d;
    }
}
