package x32;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f419843d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f419843d = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f419843d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmapCreateBitmap;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jUptimeMillis = SystemClock.uptimeMillis();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmap = this.f419843d;
        float height = 320.0f / (bitmap.getWidth() >= bitmap.getHeight() ? bitmap.getHeight() : bitmap.getWidth());
        if (height < 1.0f) {
            Matrix matrix = new Matrix();
            matrix.setScale(height, height);
            int width = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            je0.a aVar2 = new je0.a();
            ThreadLocal threadLocal = je0.c.f279565a;
            aVar2.c(Boolean.TRUE);
            aVar2.c(matrix);
            aVar2.c(Integer.valueOf(height2));
            aVar2.c(Integer.valueOf(width));
            aVar2.c(0);
            aVar2.c(0);
            aVar2.c(bitmap);
            Object obj2 = new Object();
            ie0.a.d(obj2, aVar2.b(), "com/tencent/mm/plugin/finder/core/WatermarkDetCore", "convert", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) aVar2.a(0), ((Integer) aVar2.a(1)).intValue(), ((Integer) aVar2.a(2)).intValue(), ((Integer) aVar2.a(3)).intValue(), ((Integer) aVar2.a(4)).intValue(), (Matrix) aVar2.a(5), ((Boolean) aVar2.a(6)).booleanValue());
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/core/WatermarkDetCore", "convert", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIIILandroid/graphics/Matrix;Z)Landroid/graphics/Bitmap;");
        } else {
            bitmapCreateBitmap = bitmap;
        }
        o.d(bitmapCreateBitmap);
        if (bitmapCreateBitmap.getConfig() != config) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList.add(Boolean.TRUE);
            arrayList.add(config);
            Collections.reverse(arrayList);
            Bitmap bitmap2 = bitmapCreateBitmap;
            ie0.a.d(bitmap2, arrayList.toArray(), "com/tencent/mm/plugin/finder/core/WatermarkDetCore", "convert", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            Bitmap bitmapCopy = bitmapCreateBitmap.copy((Bitmap.Config) arrayList.get(0), ((Boolean) arrayList.get(1)).booleanValue());
            ie0.a.e(bitmap2, bitmapCopy, "com/tencent/mm/plugin/finder/core/WatermarkDetCore", "convert", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
            o.d(bitmapCopy);
            bitmapCreateBitmap = bitmapCopy;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCreateBitmap.getByteCount());
        bitmapCreateBitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int length = bArrArray.length / 4;
        int i16 = length * 3;
        byte[] bArr = new byte[i16];
        Iterator it = ji5.p.l(0, length).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            int i17 = iB * 3;
            int i18 = iB * 4;
            bArr[i17] = bArrArray[i18];
            bArr[i17 + 1] = bArrArray[i18 + 1];
            bArr[i17 + 2] = bArrArray[i18 + 2];
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
        byteBufferAllocateDirect.put(bArr);
        m2.j("Finder.WatermarkDetCore", "handle bitmap time: " + (SystemClock.uptimeMillis() - jUptimeMillis) + ", width:" + bitmap.getWidth() + " height:" + bitmap.getHeight() + " new width:" + bitmapCreateBitmap.getWidth() + " new height:" + bitmapCreateBitmap.getHeight(), null);
        return new oh5.l(byteBufferAllocateDirect, new oh5.l(new Integer(bitmapCreateBitmap.getWidth()), new Integer(bitmapCreateBitmap.getHeight())));
    }
}
