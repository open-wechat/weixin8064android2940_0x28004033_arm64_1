package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes12.dex */
public abstract class VoidKPickerOptionCallback {

    public static final class CppProxy extends VoidKPickerOptionCallback {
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

        private native void native_call(long j16, KPickerOption kPickerOption);

        @Override // com.tencent.kinda.gen.VoidKPickerOptionCallback
        public void call(KPickerOption kPickerOption) {
            native_call(this.nativeRef, kPickerOption);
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

    public abstract void call(KPickerOption kPickerOption);
}
