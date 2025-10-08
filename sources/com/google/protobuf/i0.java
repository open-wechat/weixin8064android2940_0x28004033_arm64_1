package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class i0 extends IOException {
    public i0(Throwable th6) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(String str, Throwable th6) {
        String strValueOf = String.valueOf(str);
        super(strValueOf.length() != 0 ? "CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(strValueOf) : new String("CodedOutputStream was writing to a flat byte array and ran out of space.: "), th6);
    }
}
