package com.facebook.yoga;

/* loaded from: classes15.dex */
public class YogaConfigJNIFinalizer extends YogaConfigJNIBase {
    public void finalize() throws Throwable {
        try {
            freeNatives();
        } finally {
            super.finalize();
        }
    }

    public void freeNatives() {
        long j16 = this.mNativePointer;
        if (j16 != 0) {
            this.mNativePointer = 0L;
            YogaNative.jni_YGConfigFreeJNI(j16);
        }
    }
}
