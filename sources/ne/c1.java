package ne;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.jni.ISkylineResourceLoader;
import java.io.InputStream;

/* loaded from: classes8.dex */
public final class c1 implements ISkylineResourceLoader {

    /* renamed from: a, reason: collision with root package name */
    public final com.tencent.luggage.sdk.jsapi.component.service.x f310529a;

    public c1(com.tencent.luggage.sdk.jsapi.component.service.x service) {
        kotlin.jvm.internal.o.g(service, "service");
        this.f310529a = service;
        m2.j("Luggage.SkylineResourceLoaderImpl", service.getAppId() + " init " + service, null);
    }

    @Override // com.tencent.skyline.jni.ISkylineResourceLoader
    public Bitmap loadBitmap(String str) {
        return null;
    }

    @Override // com.tencent.skyline.jni.ISkylineResourceLoader
    public void loadBitmapAsync(String str, ISkylineResourceLoader.BitmapLoadCallback bitmapLoadCallback) {
    }

    @Override // com.tencent.skyline.jni.ISkylineResourceLoader
    public byte[] loadResource(String str) {
        if (str == null || wk5.n0.K(str)) {
            return new byte[0];
        }
        boolean zW = wk5.i0.w(str, "wxlibfile://", false);
        com.tencent.luggage.sdk.jsapi.component.service.x xVar = this.f310529a;
        if (zW) {
            ICommLibReader iCommLibReaderZ = xVar.z();
            if (iCommLibReaderZ == null) {
                m2.e("Luggage.SkylineResourceLoaderImpl", "loadResource fail: " + str + ", libReader is null", null);
                return new byte[0];
            }
            String strSubstring = str.substring(12);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            InputStream inputStreamA = iCommLibReaderZ.a(strSubstring);
            if (inputStreamA != null) {
                return zc1.h.b(inputStreamA);
            }
            m2.e("Luggage.SkylineResourceLoaderImpl", "loadResource, fileStream: " + str + " is null", null);
            return new byte[0];
        }
        try {
            com.tencent.mm.plugin.appbrand.appstorage.t1 fileSystem = xVar.getFileSystem();
            InputStream stream = fileSystem != null ? fileSystem.readStream(str) : null;
            if (stream == null) {
                m2.e("Luggage.SkylineResourceLoaderImpl", "loadResource, fileStream: " + str + " is null", null);
                return new byte[0];
            }
            byte[] bArrB = zc1.h.b(stream);
            StringBuilder sb6 = new StringBuilder("loadResource path:");
            sb6.append(str);
            sb6.append(": ");
            sb6.append(bArrB != null ? Integer.valueOf(bArrB.length) : null);
            sb6.append(" success");
            m2.j("Luggage.SkylineResourceLoaderImpl", sb6.toString(), null);
            return bArrB;
        } catch (Exception e16) {
            m2.e("Luggage.SkylineResourceLoaderImpl", "loadResource fail: " + e16 + ", fileStream: " + str, null);
            return new byte[0];
        }
    }

    @Override // com.tencent.skyline.jni.ISkylineResourceLoader
    public void loadResourceAsync(String str, ISkylineResourceLoader.ResourceLoadCallback resourceLoadCallback) {
        ((rd5.t0) rd5.t0.f344539d).a(new b1(this, str, resourceLoadCallback));
    }
}
