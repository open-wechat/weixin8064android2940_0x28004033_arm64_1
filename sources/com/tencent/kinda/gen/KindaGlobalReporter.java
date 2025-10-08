package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class KindaGlobalReporter {

    public static final class CppProxy extends KindaGlobalReporter {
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

        private native String native_getCppSessionId(long j16);

        private native void native_listenSessionId(long j16, KindaSessionIdListener kindaSessionIdListener);

        private native void native_log(long j16, KindaLogRecord kindaLogRecord);

        private native void native_unlistenSessionId(long j16, KindaSessionIdListener kindaSessionIdListener);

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

        @Override // com.tencent.kinda.gen.KindaGlobalReporter
        public String getCppSessionId() {
            return native_getCppSessionId(this.nativeRef);
        }

        @Override // com.tencent.kinda.gen.KindaGlobalReporter
        public void listenSessionId(KindaSessionIdListener kindaSessionIdListener) {
            native_listenSessionId(this.nativeRef, kindaSessionIdListener);
        }

        @Override // com.tencent.kinda.gen.KindaGlobalReporter
        public void log(KindaLogRecord kindaLogRecord) {
            native_log(this.nativeRef, kindaLogRecord);
        }

        @Override // com.tencent.kinda.gen.KindaGlobalReporter
        public void unlistenSessionId(KindaSessionIdListener kindaSessionIdListener) {
            native_unlistenSessionId(this.nativeRef, kindaSessionIdListener);
        }
    }

    public static native KindaGlobalReporter createReporter();

    public abstract String getCppSessionId();

    public abstract void listenSessionId(KindaSessionIdListener kindaSessionIdListener);

    public abstract void log(KindaLogRecord kindaLogRecord);

    public abstract void unlistenSessionId(KindaSessionIdListener kindaSessionIdListener);
}
