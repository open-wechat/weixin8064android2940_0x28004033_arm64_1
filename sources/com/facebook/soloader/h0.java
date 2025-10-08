package com.facebook.soloader;

import java.io.DataInput;
import java.io.IOException;

/* loaded from: classes11.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final g0[] f25664a;

    public h0(g0[] g0VarArr) {
        this.f25664a = g0VarArr;
    }

    public static final h0 a(DataInput dataInput) throws IOException {
        if (dataInput.readByte() != 1) {
            throw new RuntimeException("wrong dso manifest version");
        }
        int i16 = dataInput.readInt();
        if (i16 < 0) {
            throw new RuntimeException("illegal number of shared libraries");
        }
        g0[] g0VarArr = new g0[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            g0VarArr[i17] = new g0(dataInput.readUTF(), dataInput.readUTF());
        }
        return new h0(g0VarArr);
    }
}
