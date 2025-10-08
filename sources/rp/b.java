package rp;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f347648a;

    public b() {
        m2.s("MicroMsg.EmptyDecoder", "init: should not call this, something error", null);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1);
        arrayList.add(1);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/emoji/decode/EmptyDecoder", "<init>", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/emoji/decode/EmptyDecoder", "<init>", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        this.f347648a = bitmapCreateBitmap;
    }

    @Override // rp.d
    public int a() {
        return Integer.MAX_VALUE;
    }

    @Override // rp.d
    public int b() {
        return this.f347648a.getHeight();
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
        return this.f347648a.getWidth();
    }

    @Override // rp.d
    public Bitmap getFrame() {
        return this.f347648a;
    }

    @Override // rp.d
    public void seekTo(long j16) {
    }
}
