package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class VoidKCollectPayerMsgCallback {

    public static final class CppProxy extends VoidKCollectPayerMsgCallback {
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

        private native void native_call(long j16, KCollectPayerMsg kCollectPayerMsg);

        @Override // com.tencent.kinda.gen.VoidKCollectPayerMsgCallback
        public void call(KCollectPayerMsg kCollectPayerMsg) {
            native_call(this.nativeRef, kCollectPayerMsg);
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

    public abstract void call(KCollectPayerMsg kCollectPayerMsg);
}
