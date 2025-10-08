package rp;

import android.graphics.Bitmap;
import com.tencent.mapsdk.internal.km;
import com.tencent.mm.sdk.platformtools.x;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f347653a;

    public e(Bitmap bitmap) {
        if (bitmap == null) {
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            arrayList.add(1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/MMBitmapDecoder", "<init>", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmap, "com/tencent/mm/emoji/decode/MMBitmapDecoder", "<init>", "(Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            o.f(bitmap, "createBitmap(...)");
        }
        this.f347653a = bitmap;
        bitmap.setDensity(km.f31538e);
    }

    @Override // rp.d
    public int a() {
        return Integer.MAX_VALUE;
    }

    @Override // rp.d
    public int b() {
        return this.f347653a.getHeight();
    }

    @Override // rp.d
    public void c() {
    }

    @Override // rp.d
    public int d() {
        return 1;
    }

    @Override // rp.d
    public void destroy() {
    }

    @Override // rp.d
    public int e() {
        return this.f347653a.getWidth();
    }

    @Override // rp.d
    public Bitmap getFrame() {
        return this.f347653a;
    }

    @Override // rp.d
    public void seekTo(long j16) {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(byte[] bytes) {
        this(x.C(bytes));
        o.g(bytes, "bytes");
    }
}
