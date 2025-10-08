package org.chromium.net.impl;

import org.chromium.net.impl.CronetUploadDataStream;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class CronetUploadDataStreamJni implements CronetUploadDataStream.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.impl.CronetUploadDataStreamJni.1
        public void setInstanceForTesting(CronetUploadDataStream.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetUploadDataStreamJni.testInstance = natives;
        }
    };
    private static CronetUploadDataStream.Natives testInstance;

    /* renamed from: org.chromium.net.impl.CronetUploadDataStreamJni$1 */
    public class AnonymousClass1 implements gn5.a {
        public void setInstanceForTesting(CronetUploadDataStream.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetUploadDataStreamJni.testInstance = natives;
        }
    }

    public static CronetUploadDataStream.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            CronetUploadDataStream.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetUploadDataStream.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new CronetUploadDataStreamJni();
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public long attachUploadDataToRequest(CronetUploadDataStream cronetUploadDataStream, long j16, long j17) {
        return GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_attachUploadDataToRequest(cronetUploadDataStream, j16, j17);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createAdapterForTesting(CronetUploadDataStream cronetUploadDataStream) {
        return GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_createAdapterForTesting(cronetUploadDataStream);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public long createUploadDataStreamForTesting(CronetUploadDataStream cronetUploadDataStream, long j16, long j17) {
        return GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_createUploadDataStreamForTesting(cronetUploadDataStream, j16, j17);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public void destroy(long j16) {
        GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_destroy(j16);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onReadSucceeded(long j16, CronetUploadDataStream cronetUploadDataStream, int i16, boolean z16) {
        GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_onReadSucceeded(j16, cronetUploadDataStream, i16, z16);
    }

    @Override // org.chromium.net.impl.CronetUploadDataStream.Natives
    public void onRewindSucceeded(long j16, CronetUploadDataStream cronetUploadDataStream) {
        GEN_JNI.org_chromium_net_impl_CronetUploadDataStream_onRewindSucceeded(j16, cronetUploadDataStream);
    }
}
