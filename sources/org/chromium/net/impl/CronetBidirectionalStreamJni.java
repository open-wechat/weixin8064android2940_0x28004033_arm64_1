package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.impl.CronetBidirectionalStream;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class CronetBidirectionalStreamJni implements CronetBidirectionalStream.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.impl.CronetBidirectionalStreamJni.1
        public void setInstanceForTesting(CronetBidirectionalStream.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetBidirectionalStreamJni.testInstance = natives;
        }
    };
    private static CronetBidirectionalStream.Natives testInstance;

    /* renamed from: org.chromium.net.impl.CronetBidirectionalStreamJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(CronetBidirectionalStream.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetBidirectionalStreamJni.testInstance = natives;
        }
    }

    public static CronetBidirectionalStream.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            CronetBidirectionalStream.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetBidirectionalStream.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new CronetBidirectionalStreamJni();
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public long createBidirectionalStream(CronetBidirectionalStream cronetBidirectionalStream, long j16, boolean z16, boolean z17, int i16, boolean z18, int i17, long j17) {
        return GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_createBidirectionalStream(cronetBidirectionalStream, j16, z16, z17, i16, z18, i17, j17);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public void destroy(long j16, CronetBidirectionalStream cronetBidirectionalStream, boolean z16) {
        GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_destroy(j16, cronetBidirectionalStream, z16);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public boolean readData(long j16, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer byteBuffer, int i16, int i17) {
        return GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_readData(j16, cronetBidirectionalStream, byteBuffer, i16, i17);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public void sendRequestHeaders(long j16, CronetBidirectionalStream cronetBidirectionalStream) {
        GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_sendRequestHeaders(j16, cronetBidirectionalStream);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public int start(long j16, CronetBidirectionalStream cronetBidirectionalStream, String str, int i16, String str2, String[] strArr, boolean z16) {
        return GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_start(j16, cronetBidirectionalStream, str, i16, str2, strArr, z16);
    }

    @Override // org.chromium.net.impl.CronetBidirectionalStream.Natives
    public boolean writevData(long j16, CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer[] byteBufferArr, int[] iArr, int[] iArr2, boolean z16) {
        return GEN_JNI.org_chromium_net_impl_CronetBidirectionalStream_writevData(j16, cronetBidirectionalStream, byteBufferArr, iArr, iArr2, z16);
    }
}
