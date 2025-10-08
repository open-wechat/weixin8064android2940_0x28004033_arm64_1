package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class KPwdInputViewOnPasswordChangeCallback {

    public static final class CppProxy extends KPwdInputViewOnPasswordChangeCallback {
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

        private native void native_onPasswordChange(long j16, int i16, String str, String str2);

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

        @Override // com.tencent.kinda.gen.KPwdInputViewOnPasswordChangeCallback
        public void onPasswordChange(int i16, String str, String str2) {
            native_onPasswordChange(this.nativeRef, i16, str, str2);
        }
    }

    public abstract void onPasswordChange(int i16, String str, String str2);
}
