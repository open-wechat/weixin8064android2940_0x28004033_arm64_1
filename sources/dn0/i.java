package dn0;

import android.graphics.Bitmap;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class i extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f215039d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f215040e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f215041f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, di5.l lVar, long j16) {
        super(1);
        this.f215039d = jVar;
        this.f215040e = lVar;
        this.f215041f = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IntBuffer it = (IntBuffer) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.position(0);
        j jVar = this.f215039d;
        pm0.c cVar = jVar.f215063v;
        int i16 = cVar != null ? cVar.i() : 0;
        pm0.c cVar2 = jVar.f215063v;
        int iH = cVar2 != null ? cVar2.h() : 0;
        di5.l lVar = this.f215040e;
        if (iH == 0 || iH == 0) {
            lVar.invoke(null);
        } else {
            try {
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iH));
                arrayList.add(Integer.valueOf(i16));
                Object obj2 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/media/widget/camerarecordview/CameraPreviewContainer$takePicture$2$1", "invoke", "(Ljava/nio/IntBuffer;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/media/widget/camerarecordview/CameraPreviewContainer$takePicture$2$1", "invoke", "(Ljava/nio/IntBuffer;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                bitmapCreateBitmap.copyPixelsFromBuffer(it);
                StringBuilder sb6 = new StringBuilder("take photo cost1 ");
                long j16 = this.f215041f;
                boolean z16 = x8.f182599a;
                sb6.append(SystemClock.elapsedRealtime() - j16);
                m2.j("MicroMsg.CameraPreviewContainer", sb6.toString(), null);
                lVar.invoke(bitmapCreateBitmap);
            } catch (Exception e16) {
                m2.n("MicroMsg.CameraPreviewContainer", e16, "", new Object[0]);
                lVar.invoke(null);
            }
        }
        return f0.f319900a;
    }
}
