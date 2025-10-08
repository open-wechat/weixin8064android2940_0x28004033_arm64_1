package com.tencent.mm.memory;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes11.dex */
public class u extends g {

    /* renamed from: d */
    public static final u f64973d = new u();

    @Override // com.tencent.mm.memory.g
    public void c() {
        try {
            if (x8.O(qy1.d.g().j("clicfg_sight_bitmap_pool_free_all", "0", false, true), 0) == 1) {
                synchronized (this.f64952a) {
                    for (Object obj : ((ConcurrentSkipListMap) this.f64952a).keySet()) {
                        if (obj != null && (obj instanceof Bitmap) && !((Bitmap) obj).isRecycled()) {
                            ((Bitmap) obj).recycle();
                        }
                    }
                    ((ConcurrentSkipListMap) this.f64952a).clear();
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.SightBitmapPool", e16, "", new Object[0]);
        }
        super.c();
    }

    @Override // com.tencent.mm.memory.g
    public long e(Object obj) {
        if (((Bitmap) obj) == null) {
            return 0L;
        }
        return eo.h.a(19) ? r3.getByteCount() : r3.getAllocationByteCount();
    }

    @Override // com.tencent.mm.memory.g
    public Comparable f(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        return new t(bitmap.getWidth(), bitmap.getHeight());
    }

    @Override // com.tencent.mm.memory.g
    public long g() {
        return 307200L;
    }

    @Override // com.tencent.mm.memory.g
    public long h() {
        return 1228800L;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable i(Comparable comparable) {
        return (t) comparable;
    }

    @Override // com.tencent.mm.memory.g
    public d j(Comparable comparable) {
        return new s((t) comparable);
    }

    @Override // com.tencent.mm.memory.g
    /* renamed from: l */
    public Bitmap b(t tVar) {
        int i16 = tVar.f64970d;
        Bitmap.Config config = n.f64957a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(tVar.f64971e));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/memory/SightBitmapPool", "alloc", "(Lcom/tencent/mm/memory/SightBitmapPool$SightBitmapSize;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/memory/SightBitmapPool", "alloc", "(Lcom/tencent/mm/memory/SightBitmapPool$SightBitmapSize;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    public synchronized Bitmap m(t tVar) {
        Bitmap bitmapB;
        bitmapB = (Bitmap) d(tVar);
        if (bitmapB == null || bitmapB.isRecycled()) {
            bitmapB = b(tVar);
        }
        return bitmapB;
    }

    public synchronized void n(Bitmap bitmap) {
        if (bitmap != null) {
            if (!bitmap.isRecycled()) {
                k(bitmap);
                try {
                    if (x8.O(qy1.d.g().j("clicfg_sight_bitmap_pool_recycle", "0", false, true), 0) == 1) {
                        bitmap.recycle();
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.SightBitmapPool", e16, "", new Object[0]);
                }
            }
        }
    }
}
