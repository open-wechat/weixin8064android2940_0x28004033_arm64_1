package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class VoidF32I32F32I32Callback {

    public static final class CppProxy extends VoidF32I32F32I32Callback {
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

        private native void native_call(long j16, float f16, int i16, float f17, int i17);

        @Override // com.tencent.kinda.gen.VoidF32I32F32I32Callback
        public void call(float f16, int i16, float f17, int i17) {
            native_call(this.nativeRef, f16, i16, f17, i17);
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

    public abstract void call(float f16, int i16, float f17, int i17);
}
