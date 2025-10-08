package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class VoidBoolStringI32StringCallback {

    public static final class CppProxy extends VoidBoolStringI32StringCallback {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private final AtomicBoolean destroyed = new AtomicBoolean(false);
        private final long nativeRef;

        private CppProxy(long j16) {
            if (j16 == 0) {
                throw new RuntimeException("nativeRef is zero");
            }
            this.nativeRef = j16;
        }

        private native void nativeDestroy(long j16);

        private native void native_call(long j16, boolean z16, String str, int i16, String str2);

        @Override // com.tencent.kinda.gen.VoidBoolStringI32StringCallback
        public void call(boolean z16, String str, int i16, String str2) {
            native_call(this.nativeRef, z16, str, i16, str2);
        }

        public void destroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() throws Throwable {
            destroy();
            super.finalize();
        }
    }

    public abstract void call(boolean z16, String str, int i16, String str2);
}
