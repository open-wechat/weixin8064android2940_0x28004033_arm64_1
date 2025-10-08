package ne;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.jni.ISkylineFileSystem;
import com.tencent.skyline.jni.ISkylineFileSystemCallback;

/* loaded from: classes6.dex */
public final class m0 implements ISkylineFileSystem {

    /* renamed from: a, reason: collision with root package name */
    public final t8 f310616a;

    public m0(t8 service) {
        kotlin.jvm.internal.o.g(service, "service");
        this.f310616a = service;
        m2.j("Luggage.SkylineFileSystemImpl", service.getAppId() + " init " + service, null);
    }

    @Override // com.tencent.skyline.jni.ISkylineFileSystem
    public void writeTempFileAsync(byte[] bytes, String suffix, ISkylineFileSystemCallback callback) {
        kotlin.jvm.internal.o.g(bytes, "bytes");
        kotlin.jvm.internal.o.g(suffix, "suffix");
        kotlin.jvm.internal.o.g(callback, "callback");
        ((rd5.t0) rd5.t0.f344539d).a(new l0(this, callback, bytes, suffix));
    }
}
