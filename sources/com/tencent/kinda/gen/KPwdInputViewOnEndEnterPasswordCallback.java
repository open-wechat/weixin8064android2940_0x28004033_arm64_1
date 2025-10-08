package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class KPwdInputViewOnEndEnterPasswordCallback {

    public static final class CppProxy extends KPwdInputViewOnEndEnterPasswordCallback {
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

        private native void native_onEndEnterPassword(long j16, String str, String str2);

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

        @Override // com.tencent.kinda.gen.KPwdInputViewOnEndEnterPasswordCallback
        public void onEndEnterPassword(String str, String str2) {
            native_onEndEnterPassword(this.nativeRef, str, str2);
        }
    }

    public abstract void onEndEnterPassword(String str, String str2);
}
