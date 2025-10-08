package l6;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.m0;
import kotlin.jvm.internal.o;
import ph5.h0;
import qh5.m;
import qh5.q;
import z6.k;

/* loaded from: classes12.dex */
public final class f implements a {

    /* renamed from: j */
    public static final Set f296102j;

    /* renamed from: a */
    public final int f296103a;

    /* renamed from: b */
    public final Set f296104b;

    /* renamed from: c */
    public final b f296105c;

    /* renamed from: d */
    public final HashSet f296106d;

    /* renamed from: e */
    public int f296107e;

    /* renamed from: f */
    public int f296108f;

    /* renamed from: g */
    public int f296109g;

    /* renamed from: h */
    public int f296110h;

    /* renamed from: i */
    public int f296111i;

    static {
        q qVar = new q();
        qVar.add(Bitmap.Config.ALPHA_8);
        qVar.add(Bitmap.Config.RGB_565);
        qVar.add(Bitmap.Config.ARGB_4444);
        qVar.add(Bitmap.Config.ARGB_8888);
        if (Build.VERSION.SDK_INT >= 26) {
            qVar.add(Bitmap.Config.RGBA_F16);
        }
        m mVar = qVar.f337182d;
        mVar.c();
        mVar.f337177s = true;
        if (mVar.f337173o <= 0) {
            o.e(m.f337164t, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        }
        if (mVar.f337173o <= 0) {
            qVar = q.f337181e;
        }
        f296102j = qVar;
    }

    public f(int i16, Set allowedConfigs, b strategy, k kVar, int i17, kotlin.jvm.internal.i iVar) {
        allowedConfigs = (i17 & 2) != 0 ? f296102j : allowedConfigs;
        if ((i17 & 4) != 0) {
            int i18 = b.f296100a;
            strategy = new i();
        }
        o.g(allowedConfigs, "allowedConfigs");
        o.g(strategy, "strategy");
        this.f296103a = i16;
        this.f296104b = allowedConfigs;
        this.f296105c = strategy;
        this.f296106d = new HashSet();
        if (!(i16 >= 0)) {
            throw new IllegalArgumentException("maxSize must be >= 0.".toString());
        }
    }

    @Override // l6.a
    public synchronized void a(int i16) {
        if (i16 >= 40) {
            f(-1);
        } else {
            boolean z16 = false;
            if (10 <= i16 && i16 < 20) {
                z16 = true;
            }
            if (z16) {
                f(this.f296107e / 2);
            }
        }
    }

    @Override // l6.a
    public synchronized void b(Bitmap bitmap) {
        o.g(bitmap, "bitmap");
        if (bitmap.isRecycled()) {
            return;
        }
        int iA = z6.a.a(bitmap);
        if (bitmap.isMutable() && iA <= this.f296103a && this.f296104b.contains(bitmap.getConfig())) {
            if (this.f296106d.contains(bitmap)) {
                return;
            }
            ((i) this.f296105c).c(bitmap);
            this.f296106d.add(bitmap);
            this.f296107e += iA;
            this.f296110h++;
            f(this.f296103a);
            return;
        }
        bitmap.recycle();
    }

    @Override // l6.a
    public Bitmap c(int i16, int i17, Bitmap.Config config) {
        o.g(config, "config");
        Bitmap bitmapE = e(i16, i17, config);
        if (bitmapE != null) {
            return bitmapE;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "coil/bitmap/RealBitmapPool", "getDirty", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "coil/bitmap/RealBitmapPool", "getDirty", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(width, height, config)");
        return bitmapCreateBitmap;
    }

    @Override // l6.a
    public Bitmap d(int i16, int i17, Bitmap.Config config) {
        o.g(config, "config");
        Bitmap bitmapE = e(i16, i17, config);
        if (bitmapE == null) {
            bitmapE = null;
        } else {
            bitmapE.eraseColor(0);
        }
        if (bitmapE != null) {
            return bitmapE;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "coil/bitmap/RealBitmapPool", "get", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "coil/bitmap/RealBitmapPool", "get", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(width, height, config)");
        return bitmapCreateBitmap;
    }

    public synchronized Bitmap e(int i16, int i17, Bitmap.Config config) {
        Bitmap bitmapB;
        o.g(config, "config");
        if (!(!z6.a.b(config))) {
            throw new IllegalArgumentException("Cannot create a mutable hardware bitmap.".toString());
        }
        bitmapB = ((i) this.f296105c).b(i16, i17, config);
        if (bitmapB == null) {
            this.f296109g++;
        } else {
            this.f296106d.remove(bitmapB);
            this.f296107e -= z6.a.a(bitmapB);
            this.f296108f++;
            bitmapB.setDensity(0);
            bitmapB.setHasAlpha(true);
            bitmapB.setPremultiplied(true);
        }
        return bitmapB;
    }

    public final synchronized void f(int i16) {
        Object objD;
        while (this.f296107e > i16) {
            i iVar = (i) this.f296105c;
            m6.b bVar = iVar.f296122b;
            m6.a aVar = bVar.f302747a;
            m6.a aVar2 = aVar.f302745c;
            while (true) {
                objD = null;
                if (o.b(aVar2, aVar)) {
                    break;
                }
                List list = aVar2.f302744b;
                if (list != null) {
                    objD = h0.D(list);
                }
                if (objD != null) {
                    break;
                }
                m6.a aVar3 = aVar2.f302745c;
                m6.a aVar4 = aVar2.f302746d;
                aVar3.getClass();
                o.g(aVar4, "<set-?>");
                aVar3.f302746d = aVar4;
                m6.a aVar5 = aVar2.f302746d;
                m6.a aVar6 = aVar2.f302745c;
                aVar5.getClass();
                o.g(aVar6, "<set-?>");
                aVar5.f302745c = aVar6;
                HashMap map = bVar.f302748b;
                if (map == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                }
                m0.c(map).remove(aVar2.f302743a);
                aVar2 = aVar2.f302745c;
            }
            Bitmap bitmap = (Bitmap) objD;
            if (bitmap != null) {
                iVar.a(bitmap.getAllocationByteCount());
            }
            if (bitmap == null) {
                this.f296107e = 0;
                return;
            }
            this.f296106d.remove(bitmap);
            this.f296107e -= z6.a.a(bitmap);
            this.f296111i++;
            bitmap.recycle();
        }
    }
}
