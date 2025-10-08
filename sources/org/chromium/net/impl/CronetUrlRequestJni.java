package org.chromium.net.impl;

import java.nio.ByteBuffer;
import org.chromium.net.impl.CronetUrlRequest;
import org.chromium.net.impl.VersionSafeCallbacks;
import org.jni_zero.GEN_JNI;

/* loaded from: classes15.dex */
class CronetUrlRequestJni implements CronetUrlRequest.Natives {
    public static final gn5.a TEST_HOOKS = new gn5.a() { // from class: org.chromium.net.impl.CronetUrlRequestJni.1
        public void setInstanceForTesting(CronetUrlRequest.Natives natives) {
            if (!GEN_JNI.TESTING_ENABLED) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren't enabled!");
            }
            CronetUrlRequestJni.testInstance = natives;
        }
    };
    private static CronetUrlRequest.Natives testInstance;

    public static CronetUrlRequest.Natives get() {
        if (GEN_JNI.TESTING_ENABLED) {
            CronetUrlRequest.Natives natives = testInstance;
            if (natives != null) {
                return natives;
            }
            if (GEN_JNI.REQUIRE_MOCK) {
                throw new UnsupportedOperationException("No mock found for the native implementation of CronetUrlRequest.Natives. The current configuration requires implementations be mocked.");
            }
        }
        return new CronetUrlRequestJni();
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean addRequestHeader(long j16, CronetUrlRequest cronetUrlRequest, String str, String str2) {
        return GEN_JNI.org_chromium_net_impl_CronetUrlRequest_addRequestHeader(j16, cronetUrlRequest, str, str2);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public long createRequestAdapter(CronetUrlRequest cronetUrlRequest, long j16, String str, int i16, boolean z16, boolean z17, boolean z18, int i17, boolean z19, int i18, int i19, long j17) {
        return GEN_JNI.org_chromium_net_impl_CronetUrlRequest_createRequestAdapter(cronetUrlRequest, j16, str, i16, z16, z17, z18, i17, z19, i18, i19, j17);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public void destroy(long j16, CronetUrlRequest cronetUrlRequest, boolean z16) {
        GEN_JNI.org_chromium_net_impl_CronetUrlRequest_destroy(j16, cronetUrlRequest, z16);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public void followDeferredRedirect(long j16, CronetUrlRequest cronetUrlRequest) {
        GEN_JNI.org_chromium_net_impl_CronetUrlRequest_followDeferredRedirect(j16, cronetUrlRequest);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public void getStatus(long j16, CronetUrlRequest cronetUrlRequest, VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener) {
        GEN_JNI.org_chromium_net_impl_CronetUrlRequest_getStatus(j16, cronetUrlRequest, urlRequestStatusListener);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean readData(long j16, CronetUrlRequest cronetUrlRequest, ByteBuffer byteBuffer, int i16, int i17) {
        return GEN_JNI.org_chromium_net_impl_CronetUrlRequest_readData(j16, cronetUrlRequest, byteBuffer, i16, i17);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public boolean setHttpMethod(long j16, CronetUrlRequest cronetUrlRequest, String str) {
        return GEN_JNI.org_chromium_net_impl_CronetUrlRequest_setHttpMethod(j16, cronetUrlRequest, str);
    }

    @Override // org.chromium.net.impl.CronetUrlRequest.Natives
    public void start(long j16, CronetUrlRequest cronetUrlRequest) {
        GEN_JNI.org_chromium_net_impl_CronetUrlRequest_start(j16, cronetUrlRequest);
    }
}
