package com.tencent.xsummary.jni;

/* loaded from: classes13.dex */
public class XSummary {

    /* renamed from: a, reason: collision with root package name */
    public long f204176a = newNativeXSummary();

    private native void deleteNativeXSummary(long j16);

    private native XSummaryResult[] extractNative(long j16, String str);

    private native boolean initializeNative(long j16, String str);

    private native boolean isInitializedNative(long j16);

    private native long newNativeXSummary();

    public XSummaryResult[] a(String str) {
        return extractNative(this.f204176a, str);
    }

    public boolean b(String str) {
        return initializeNative(this.f204176a, str);
    }

    public void finalize() throws Throwable {
        long j16 = this.f204176a;
        if (0 != j16) {
            deleteNativeXSummary(j16);
            this.f204176a = 0L;
        }
        super.finalize();
    }
}
