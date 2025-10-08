package v61;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.utils.s3;
import com.tencent.mm.plugin.appbrand.utils.u3;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Bitmap bitmap, com.tencent.mm.plugin.appbrand.y env, boolean z16) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        kotlin.jvm.internal.o.g(env, "env");
        try {
            int[] iArr = {bitmap.getWidth(), bitmap.getHeight()};
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
            byteBufferAllocate.position(0);
            bitmap.copyPixelsToBuffer(byteBufferAllocate);
            byteBufferAllocate.position(0);
            HashMap map = new HashMap(2);
            map.put("buffer", byteBufferAllocate);
            map.put("shape", iArr);
            u3.d(env.getJsRuntime(), map, (s3) env.b(s3.class));
            e eVar = new e();
            eVar.t(map);
            eVar.u(env);
            eVar.m();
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
