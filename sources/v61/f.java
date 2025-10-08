package v61;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Bitmap bitmap, c0 service, boolean z16) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(service, "service");
        try {
            int[] iArr = {bitmap.getWidth(), bitmap.getHeight()};
            ByteBuffer byteBufferA = u.f379284a.a(bitmap, false);
            HashMap map = new HashMap(2);
            map.put("buffer", byteBufferA);
            map.put("shape", iArr);
            u3.d(service.getJsRuntime(), map, (s3) service.b(s3.class));
            g gVar = new g();
            gVar.t(map);
            gVar.u(service);
            gVar.m();
            if (z16) {
                try {
                    bitmap.recycle();
                } catch (Exception unused) {
                }
            }
        } catch (Throwable th6) {
            if (z16) {
                try {
                    bitmap.recycle();
                } catch (Exception unused2) {
                }
            }
            throw th6;
        }
    }
}
