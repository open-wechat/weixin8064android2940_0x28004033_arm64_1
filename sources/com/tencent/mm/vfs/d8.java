package com.tencent.mm.vfs;

/* loaded from: classes7.dex */
public class d8 extends RuntimeException {
    public d8(Class cls, int i16, int i17) {
        super("Version mismatch when unmarhelling " + cls.getName() + " (" + i17 + " expected, " + i16 + " got");
    }
}
