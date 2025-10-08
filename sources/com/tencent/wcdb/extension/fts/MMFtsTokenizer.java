package com.tencent.wcdb.extension.fts;

import com.tencent.wcdb.extension.SQLiteExtension;

/* loaded from: classes10.dex */
public final class MMFtsTokenizer implements SQLiteExtension {
    public static final SQLiteExtension EXTENSION = new MMFtsTokenizer();

    private MMFtsTokenizer() {
    }

    private static native void nativeInitialize(long j16, long j17);

    @Override // com.tencent.wcdb.extension.SQLiteExtension
    public void initialize(long j16, long j17) {
        nativeInitialize(j16, j17);
    }
}
