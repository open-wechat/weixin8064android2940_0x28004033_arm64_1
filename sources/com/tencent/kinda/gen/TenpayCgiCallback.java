package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public abstract class TenpayCgiCallback {

    public static final class CppProxy extends TenpayCgiCallback {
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

        private native void native_onError(long j16, int i16, String str);

        private native void native_onSuccess(long j16, String str);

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

        @Override // com.tencent.kinda.gen.TenpayCgiCallback
        public void onError(int i16, String str) {
            native_onError(this.nativeRef, i16, str);
        }

        @Override // com.tencent.kinda.gen.TenpayCgiCallback
        public void onSuccess(String str) {
            native_onSuccess(this.nativeRef, str);
        }
    }

    public abstract void onError(int i16, String str);

    public abstract void onSuccess(String str);
}
