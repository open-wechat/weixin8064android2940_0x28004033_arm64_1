package org.tensorflow.lite;

/* loaded from: classes11.dex */
public final class TensorFlowLite {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f321666a;

    public static void a() {
        if (f321666a) {
            return;
        }
        try {
            nativeRuntimeVersion();
            f321666a = true;
        } catch (UnsatisfiedLinkError unused) {
            throw new UnsatisfiedLinkError("Failed to load native TensorFlow Lite methods. Check that the correct native libraries are present, and, if using a custom native library, have been properly loaded via System.loadLibrary():");
        }
    }

    public static native String nativeRuntimeVersion();

    public static native String nativeSchemaVersion();
}
