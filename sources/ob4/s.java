package ob4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.vlog.model.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.IOException;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.Collections;
import oh5.f0;

/* loaded from: classes13.dex */
public final class s extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317730d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(y yVar) {
        super(2);
        this.f317730d = yVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        IntBuffer buffer = (IntBuffer) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(buffer, "buffer");
        m2.j("MicroMsg.VLogRemuxer", "on snapshot callback, buffer:" + buffer + ", frameCount:" + iIntValue, null);
        y yVar = this.f317730d;
        if (yVar.f317755t && iIntValue >= 1) {
            buffer.position(0);
            l1 l1Var = yVar.f317737b;
            int i16 = l1Var.f165588d;
            int i17 = l1Var.f165589e;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj3 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj3, arrayList.toArray(), "com/tencent/mm/plugin/vlog/remux/VLogRemuxer$remuxVideo$1$3", "invoke", "(Ljava/nio/IntBuffer;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/remux/VLogRemuxer$remuxVideo$1$3", "invoke", "(Ljava/nio/IntBuffer;I)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            bitmapCreateBitmap.copyPixelsFromBuffer(buffer);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            String str = yVar.f317756u;
            com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 60, compressFormat, str, true);
            m2.j("MicroMsg.VLogRemuxer", "remuxForThumb finish, thumbPath:" + str + ", thumb:[" + bitmapCreateBitmap.getWidth() + ", " + bitmapCreateBitmap.getHeight() + ']', null);
            yVar.f317755t = false;
            m2.j("MicroMsg.VLogRemuxer", "release", null);
            yVar.b();
            yVar.f317753r.b();
            x3.h(new r(yVar));
        }
        return f0.f319900a;
    }
}
