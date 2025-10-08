package com.tencent.mm.ui.chatting.gallery;

import android.graphics.Bitmap;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.ui.base.WxImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes3.dex */
public class n2 implements ViewPager.OnPageChangeListener {
    public static long A;

    /* renamed from: y, reason: collision with root package name */
    public static int f189171y;

    /* renamed from: z, reason: collision with root package name */
    public static int f189172z;

    /* renamed from: m, reason: collision with root package name */
    public j0 f189179m;

    /* renamed from: v, reason: collision with root package name */
    public Bitmap f189188v;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.m6 f189173d = new com.tencent.mm.sdk.platformtools.m6(1, "chatting-image-gallery-lazy-loader", 1);

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray f189174e = new SparseArray();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f189175f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public final SparseArray f189176g = new SparseArray();

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f189177h = new SparseArray();

    /* renamed from: i, reason: collision with root package name */
    public final SparseArray f189178i = new SparseArray();

    /* renamed from: n, reason: collision with root package name */
    public int f189180n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f189181o = -1;

    /* renamed from: p, reason: collision with root package name */
    public final rj.j f189182p = new mn0.h(400, new f2(this), n2.class);

    /* renamed from: q, reason: collision with root package name */
    public final rj.j f189183q = new mn0.h(5, new g2(this), n2.class);

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f189184r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final SparseIntArray f189185s = new SparseIntArray();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f189186t = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f189187u = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f189189w = new com.tencent.mm.sdk.platformtools.q3();

    /* renamed from: x, reason: collision with root package name */
    public boolean f189190x = false;

    public n2(j0 j0Var) {
        this.f189179m = j0Var;
    }

    public final void a(int i16, Bitmap bitmap) {
        SparseArray sparseArray = this.f189174e;
        if (sparseArray.get(i16) == null) {
            return;
        }
        ((w1) this.f189179m).D(0L, "", (View) ((WeakReference) sparseArray.get(i16)).get(), (String) this.f189176g.get(i16), bitmap);
        e(i16);
    }

    public void b(ImageView imageView, String str, int i16) {
        LinkedList linkedList = this.f189186t;
        if (linkedList.contains(str)) {
            return;
        }
        int iHashCode = imageView.hashCode();
        e(iHashCode);
        this.f189175f.put(str, Integer.valueOf(iHashCode));
        this.f189176g.put(iHashCode, str);
        this.f189174e.put(iHashCode, new WeakReference(imageView));
        linkedList.add(str);
        this.f189187u.add(Integer.valueOf(i16));
        f();
    }

    public void c(int i16, Bitmap bitmap) {
        int i17 = this.f189181o;
        if (i16 == i17 || i17 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryLazyLoader", "notifyBitmapLoaded cache bitmap, position: %d", Integer.valueOf(i16));
            this.f189188v = bitmap;
        }
    }

    public final void d(int i16) {
        if (((on0.f) this.f189182p).k(i16 + "")) {
            return;
        }
        rg0.j1.e().k(new k2(this, i16), 300L);
    }

    public final void e(int i16) {
        SparseArray sparseArray = this.f189176g;
        if (sparseArray.get(i16) != null) {
            String str = (String) sparseArray.get(i16);
            this.f189174e.remove(i16);
            sparseArray.remove(i16);
            this.f189175f.remove(str);
            this.f189177h.remove(i16);
        }
    }

    public final void f() {
        if (this.f189190x) {
            return;
        }
        LinkedList linkedList = this.f189186t;
        if (linkedList.size() == 0) {
            return;
        }
        String str = (String) linkedList.removeLast();
        int iIntValue = ((Integer) this.f189187u.removeLast()).intValue();
        if (this.f189175f.containsKey(str)) {
            this.f189190x = true;
            this.f189173d.a(new m2(this, str, iIntValue));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0003  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(java.lang.String r8, android.graphics.Bitmap r9) {
        /*
            r7 = this;
            r0 = 0
            if (r9 != 0) goto L5
        L3:
            r1 = r0
            goto L46
        L5:
            int r1 = r9.getWidth()
            long r1 = (long) r1
            int r3 = r9.getHeight()
            long r3 = (long) r3
            long r1 = r1 * r3
            int r3 = com.tencent.mm.ui.chatting.gallery.n2.f189172z
            if (r3 == 0) goto L18
            int r3 = com.tencent.mm.ui.chatting.gallery.n2.f189171y
            if (r3 != 0) goto L3c
        L18:
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.widthPixels
            com.tencent.mm.ui.chatting.gallery.n2.f189171y = r3
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            int r3 = r3.heightPixels
            com.tencent.mm.ui.chatting.gallery.n2.f189172z = r3
            int r3 = com.tencent.mm.ui.chatting.gallery.n2.f189171y
            long r3 = (long) r3
            long r5 = com.tencent.mm.ui.chatting.gallery.n2.A
            long r3 = r3 * r5
            com.tencent.mm.ui.chatting.gallery.n2.A = r3
        L3c:
            long r3 = com.tencent.mm.ui.chatting.gallery.n2.A
            r5 = 2
            long r3 = r3 * r5
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L3
            r1 = 1
        L46:
            r2 = 0
            java.lang.String r3 = "MicroMsg.ImageGalleryLazyLoader"
            if (r1 == 0) goto L51
            java.lang.String r8 = "file %s too big to cache"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r8, r2)
            return
        L51:
            rj.j r1 = r7.f189183q
            mn0.h r1 = (mn0.h) r1
            r1.j(r8, r9)
            com.tencent.mm.ui.chatting.gallery.l3 r1 = com.tencent.mm.ui.chatting.gallery.k3.f189066a
            rj.j r4 = r1.f189092a
            on0.f r4 = (on0.f) r4
            boolean r4 = r4.k(r8)
            if (r4 == 0) goto L79
            java.lang.String r4 = "update origCache and preload cache"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            rj.j r1 = r1.f189092a     // Catch: java.lang.Exception -> L71
            mn0.h r1 = (mn0.h) r1     // Catch: java.lang.Exception -> L71
            r1.j(r8, r9)     // Catch: java.lang.Exception -> L71
            goto L79
        L71:
            r8 = move-exception
            java.lang.String r9 = "update preload cache failed"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r8, r9, r0)
        L79:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.n2.g(java.lang.String, android.graphics.Bitmap):void");
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i16) {
        this.f189180n = i16;
        boolean z16 = true;
        if (this.f189179m == null && i16 != 0) {
            z16 = false;
        }
        if (z16) {
            SparseArray sparseArray = this.f189177h;
            int size = sparseArray.size();
            int[] iArr = new int[size];
            for (int i17 = 0; i17 < size; i17++) {
                iArr[i17] = sparseArray.keyAt(i17);
            }
            for (int i18 = 0; i18 < size; i18++) {
                int i19 = iArr[i18];
                a(i19, (Bitmap) sparseArray.get(i19));
            }
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i16, float f16, int i17) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int i16) {
        if (((w1) this.f189179m).f188867d.f189143h.f188934f) {
            int i17 = this.f189181o;
            if (i17 == -1) {
                int i18 = 0;
                while (true) {
                    if (i18 != 0) {
                        int i19 = i16 + i18;
                        int i26 = i16 + 3;
                        if (i19 > i26 && i16 - i18 < Math.max(i16 - 3, 0)) {
                            break;
                        }
                        if (i19 <= i26) {
                            d(i19);
                        }
                        int i27 = i16 - i18;
                        if (i27 >= Math.max(i16 - 3, 0)) {
                            d(i27);
                        }
                    } else {
                        d(i16);
                    }
                    i18++;
                }
            } else if (i17 > i16) {
                d(Math.max(i16 - 3, 0));
            } else if (i17 < i16) {
                d(i16 + 3);
            }
            this.f189181o = i16;
            w1 w1Var = (w1) this.f189179m;
            if (w1Var != null) {
                if (w1Var.f188867d.c(i16, true) != null) {
                    this.f189188v = null;
                    return;
                }
                WxImageView wxImageViewF = w1Var.f188867d.f(this.f189181o, true);
                if (wxImageViewF != null) {
                    this.f189188v = wxImageViewF.getFullImageBitmap();
                }
            }
        }
    }
}
