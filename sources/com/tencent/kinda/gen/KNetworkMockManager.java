package com.tencent.kinda.gen;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class KNetworkMockManager {

    public static final class CppProxy extends KNetworkMockManager {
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

        private native byte[] native_jsonToRequestData(long j16, String str);

        private native byte[] native_jsonToResponseData(long j16, String str);

        private native String native_requestDataToJson(long j16, byte[] bArr);

        private native String native_responseDataToJson(long j16, byte[] bArr);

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

        @Override // com.tencent.kinda.gen.KNetworkMockManager
        public byte[] jsonToRequestData(String str) {
            return native_jsonToRequestData(this.nativeRef, str);
        }

        @Override // com.tencent.kinda.gen.KNetworkMockManager
        public byte[] jsonToResponseData(String str) {
            return native_jsonToResponseData(this.nativeRef, str);
        }

        @Override // com.tencent.kinda.gen.KNetworkMockManager
        public String requestDataToJson(byte[] bArr) {
            return native_requestDataToJson(this.nativeRef, bArr);
        }

        @Override // com.tencent.kinda.gen.KNetworkMockManager
        public String responseDataToJson(byte[] bArr) {
            return native_responseDataToJson(this.nativeRef, bArr);
        }
    }

    public static native HashMap<Integer, String> getCgiList();

    public abstract byte[] jsonToRequestData(String str);

    public abstract byte[] jsonToResponseData(String str);

    public abstract String requestDataToJson(byte[] bArr);

    public abstract String responseDataToJson(byte[] bArr);
}
