package org.tensorflow.lite.nnapi;

import org.tensorflow.lite.b;

/* loaded from: classes10.dex */
public class NnApiDelegate implements b, AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public long f321679d;

    private static native long createDelegate(int i16, String str, String str2, String str3, int i17, boolean z16, boolean z17, boolean z18);

    private static native void deleteDelegate(long j16);

    private static native int getNnapiErrno(long j16);

    @Override // org.tensorflow.lite.b
    public long a() {
        return this.f321679d;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        long j16 = this.f321679d;
        if (j16 != 0) {
            deleteDelegate(j16);
            this.f321679d = 0L;
        }
    }
}
