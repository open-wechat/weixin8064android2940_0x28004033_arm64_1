package com.tencent.kinda.gen;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public abstract class KListViewCallback {

    public static final class CppProxy extends KListViewCallback {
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

        private native KView native_fillData(long j16, int i16, KViewLayout kViewLayout);

        private native int native_getCount(long j16);

        private native int native_getViewType(long j16, int i16);

        private native int native_getViewTypeCount(long j16);

        public void destroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        @Override // com.tencent.kinda.gen.KListViewCallback
        public KView fillData(int i16, KViewLayout kViewLayout) {
            return native_fillData(this.nativeRef, i16, kViewLayout);
        }

        public void finalize() throws Throwable {
            destroy();
            super.finalize();
        }

        @Override // com.tencent.kinda.gen.KListViewCallback
        public int getCount() {
            return native_getCount(this.nativeRef);
        }

        @Override // com.tencent.kinda.gen.KListViewCallback
        public int getViewType(int i16) {
            return native_getViewType(this.nativeRef, i16);
        }

        @Override // com.tencent.kinda.gen.KListViewCallback
        public int getViewTypeCount() {
            return native_getViewTypeCount(this.nativeRef);
        }
    }

    public abstract KView fillData(int i16, KViewLayout kViewLayout);

    public abstract int getCount();

    public abstract int getViewType(int i16);

    public abstract int getViewTypeCount();
}
