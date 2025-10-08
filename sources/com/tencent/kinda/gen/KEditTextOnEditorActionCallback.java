package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class KEditTextOnEditorActionCallback {

    public static final class CppProxy extends KEditTextOnEditorActionCallback {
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

        private native void native_onEditorAction(long j16, KeyEvent keyEvent);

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

        @Override // com.tencent.kinda.gen.KEditTextOnEditorActionCallback
        public void onEditorAction(KeyEvent keyEvent) {
            native_onEditorAction(this.nativeRef, keyEvent);
        }
    }

    public abstract void onEditorAction(KeyEvent keyEvent);
}
