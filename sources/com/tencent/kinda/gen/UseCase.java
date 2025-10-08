package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class UseCase {

    public static final class CppProxy extends UseCase {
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

        private native void native_notify(long j16, ITransmitKvData iTransmitKvData);

        private native void native_preStepDidDestory(long j16);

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

        @Override // com.tencent.kinda.gen.UseCase
        public void notify(ITransmitKvData iTransmitKvData) {
            native_notify(this.nativeRef, iTransmitKvData);
        }

        @Override // com.tencent.kinda.gen.UseCase
        public void preStepDidDestory() {
            native_preStepDidDestory(this.nativeRef);
        }
    }

    public abstract void notify(ITransmitKvData iTransmitKvData);

    public abstract void preStepDidDestory();
}
