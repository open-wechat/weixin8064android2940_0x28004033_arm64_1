package com.tencent.mm.memory;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes11.dex */
public class c extends a {

    /* renamed from: d */
    public static int f64947d = 20971520;

    /* renamed from: e */
    public static final c f64948e = new c();

    public c() {
        int largeMemoryClass = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getLargeMemoryClass();
        m2.j("MicroMsg.BitmapPool", "BitmapPool %dMB", Integer.valueOf(largeMemoryClass));
        if (largeMemoryClass > 256) {
            f64947d = 20971520;
        } else if (largeMemoryClass > 128) {
            f64947d = 10485760;
        } else {
            f64947d = 5242880;
        }
        if (this.f64953b.size() > 0) {
            ot4.d.b(new e(this), "BucketPool_preload");
        }
    }

    @Override // com.tencent.mm.memory.g
    public Object b(Comparable comparable) {
        int iIntValue = ((Integer) comparable).intValue();
        Bitmap.Config config = n.f64957a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        arrayList.add(1);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/memory/BitmapPool", "alloc", "(Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/memory/BitmapPool", "alloc", "(Ljava/lang/Integer;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    @Override // com.tencent.mm.memory.g
    public void c() {
        try {
            if (x8.O(qy1.d.g().j("clicfg_bitmap_pool_free_all_v2", "1", false, true), 0) == 1) {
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
            m2.n("MicroMsg.BitmapPool", e16, "", new Object[0]);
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
    public long g() {
        return 1048576L;
    }

    @Override // com.tencent.mm.memory.g
    public long h() {
        return f64947d;
    }

    @Override // com.tencent.mm.memory.g
    public Comparable i(Comparable comparable) {
        return Integer.valueOf(((Integer) comparable).intValue() * 4);
    }

    @Override // com.tencent.mm.memory.g
    public d j(Comparable comparable) {
        return new b(((Integer) comparable).intValue());
    }

    @Override // com.tencent.mm.memory.g
    /* renamed from: n */
    public Integer f(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return Integer.valueOf(eo.h.a(19) ? bitmap.getByteCount() : bitmap.getAllocationByteCount());
    }
}
