package l6;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import t0.o;
import t6.d0;
import z6.k;

/* loaded from: classes12.dex */
public final class g implements c {

    /* renamed from: e, reason: collision with root package name */
    public static final Handler f296112e = new Handler(Looper.getMainLooper());

    /* renamed from: a, reason: collision with root package name */
    public final d0 f296113a;

    /* renamed from: b, reason: collision with root package name */
    public final a f296114b;

    /* renamed from: c, reason: collision with root package name */
    public final o f296115c;

    /* renamed from: d, reason: collision with root package name */
    public int f296116d;

    public g(d0 weakMemoryCache, a bitmapPool, k kVar) {
        kotlin.jvm.internal.o.g(weakMemoryCache, "weakMemoryCache");
        kotlin.jvm.internal.o.g(bitmapPool, "bitmapPool");
        this.f296113a = weakMemoryCache;
        this.f296114b = bitmapPool;
        this.f296115c = new o();
    }

    @Override // l6.c
    public synchronized void a(Bitmap bitmap, boolean z16) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int iIdentityHashCode = System.identityHashCode(bitmap);
        if (!z16) {
            h hVarE = e(iIdentityHashCode, bitmap);
            if (hVarE == null) {
                hVarE = new h(new WeakReference(bitmap), 0, false);
                this.f296115c.g(iIdentityHashCode, hVarE);
            }
            hVarE.f296121c = false;
        } else if (e(iIdentityHashCode, bitmap) == null) {
            this.f296115c.g(iIdentityHashCode, new h(new WeakReference(bitmap), 0, true));
        }
        d();
    }

    @Override // l6.c
    public synchronized boolean b(final Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int iIdentityHashCode = System.identityHashCode(bitmap);
        h hVarE = e(iIdentityHashCode, bitmap);
        boolean z16 = false;
        if (hVarE == null) {
            return false;
        }
        int i16 = hVarE.f296120b - 1;
        hVarE.f296120b = i16;
        if (i16 <= 0 && hVarE.f296121c) {
            z16 = true;
        }
        if (z16) {
            o oVar = this.f296115c;
            int iA = t0.e.a(oVar.f360077e, oVar.f360079g, iIdentityHashCode);
            if (iA >= 0) {
                Object[] objArr = oVar.f360078f;
                Object obj = objArr[iA];
                Object obj2 = o.f360075h;
                if (obj != obj2) {
                    objArr[iA] = obj2;
                    oVar.f360076d = true;
                }
            }
            this.f296113a.d(bitmap);
            f296112e.post(new Runnable() { // from class: l6.g$$a
                @Override // java.lang.Runnable
                public final void run() {
                    g this$0 = this.f296117d;
                    kotlin.jvm.internal.o.g(this$0, "this$0");
                    Bitmap bitmap2 = bitmap;
                    kotlin.jvm.internal.o.g(bitmap2, "$bitmap");
                    this$0.f296114b.b(bitmap2);
                }
            });
        }
        d();
        return z16;
    }

    @Override // l6.c
    public synchronized void c(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        int iIdentityHashCode = System.identityHashCode(bitmap);
        h hVarE = e(iIdentityHashCode, bitmap);
        if (hVarE == null) {
            hVarE = new h(new WeakReference(bitmap), 0, false);
            this.f296115c.g(iIdentityHashCode, hVarE);
        }
        hVarE.f296120b++;
        d();
    }

    public final void d() {
        int i16 = this.f296116d;
        this.f296116d = i16 + 1;
        if (i16 < 50) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        o oVar = this.f296115c;
        int iH = oVar.h();
        int i17 = 0;
        if (iH > 0) {
            int i18 = 0;
            while (true) {
                int i19 = i18 + 1;
                if (((h) oVar.i(i18)).f296119a.get() == null) {
                    arrayList.add(Integer.valueOf(i18));
                }
                if (i19 >= iH) {
                    break;
                } else {
                    i18 = i19;
                }
            }
        }
        int size = arrayList.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i26 = i17 + 1;
            int iIntValue = ((Number) arrayList.get(i17)).intValue();
            Object[] objArr = oVar.f360078f;
            Object obj = objArr[iIntValue];
            Object obj2 = o.f360075h;
            if (obj != obj2) {
                objArr[iIntValue] = obj2;
                oVar.f360076d = true;
            }
            if (i26 > size) {
                return;
            } else {
                i17 = i26;
            }
        }
    }

    public final h e(int i16, Bitmap bitmap) {
        h hVar = (h) this.f296115c.e(i16, null);
        if (hVar == null) {
            return null;
        }
        if (hVar.f296119a.get() == bitmap) {
            return hVar;
        }
        return null;
    }
}
