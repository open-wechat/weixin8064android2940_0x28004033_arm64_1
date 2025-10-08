package com.google.protobuf;

/* loaded from: classes14.dex */
public enum f2 implements p6 {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);


    /* renamed from: d, reason: collision with root package name */
    public final int f26689d;

    static {
        values();
    }

    f2(int i16) {
        this.f26689d = i16;
    }

    public static f2 a(int i16) {
        if (i16 == 1) {
            return SPEED;
        }
        if (i16 == 2) {
            return CODE_SIZE;
        }
        if (i16 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    @Override // com.google.protobuf.p6
    public final int getNumber() {
        return this.f26689d;
    }
}
