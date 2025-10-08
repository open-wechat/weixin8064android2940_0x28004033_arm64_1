package com.tencent.mm.pluginsdk.ui.tools;

import android.graphics.Bitmap;
import android.os.Looper;
import android.util.SparseArray;
import android.widget.ImageView;
import com.tencent.mm.plugin.fav.ui.ga;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class i4 implements s20.h {

    /* renamed from: a */
    public volatile boolean f181251a;

    /* renamed from: b */
    public final byte[] f181252b;

    /* renamed from: c */
    public final com.tencent.mm.sdk.platformtools.q3 f181253c;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.q3 f181254d;

    /* renamed from: e */
    public HashMap f181255e;

    /* renamed from: f */
    public HashMap f181256f;

    /* renamed from: g */
    public mn0.h f181257g;

    /* renamed from: h */
    public SparseArray f181258h;

    /* renamed from: i */
    public final e4 f181259i;

    /* renamed from: j */
    public final e4 f181260j;

    /* renamed from: k */
    public final boolean f181261k;

    /* renamed from: l */
    public final s20.g f181262l;

    /* renamed from: m */
    public final yy0.r0 f181263m;

    public i4(int i16, s20.g gVar) {
        this(i16);
        this.f181262l = gVar;
    }

    public static String c(String str, String str2, int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "null";
        }
        sb6.append(str);
        sb6.append("_");
        if (str2 == null) {
            str2 = "null";
        }
        sb6.append(str2);
        sb6.append("_");
        sb6.append(i16);
        sb6.append("_");
        sb6.append(i17);
        return sb6.toString();
    }

    public void a(ImageView imageView, String[] strArr, String str, int i16, int i17, int i18) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "attach thumb image %s url %s", Integer.valueOf(imageView.hashCode()), str);
        if (this.f181261k) {
            String str2 = null;
            if (this.f181251a) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageEngine", "on attach, isQuit, return", null);
                return;
            }
            if ((strArr == null || strArr.length <= 0) && com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageEngine", "attach from file path fail, path and url are null or empty", null);
                e(imageView, i16);
                return;
            }
            boolean z16 = false;
            if (strArr != null && strArr.length > 0) {
                str2 = strArr[0];
            }
            String strC = c(str2, str, i17, i18);
            synchronized (this.f181252b) {
                String str3 = (String) this.f181256f.get(imageView);
                if (str3 != null) {
                    this.f181255e.remove(str3);
                }
                this.f181256f.put(imageView, strC);
            }
            Bitmap bitmap = (Bitmap) this.f181257g.get(strC);
            if (bitmap != null && !bitmap.isRecycled()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageEngine", "doRender from cache %s key %s", Integer.valueOf(imageView.hashCode()), strC);
                g4.a(imageView, bitmap);
                return;
            }
            if (strArr != null && strArr.length > 1) {
                int i19 = 1;
                while (true) {
                    if (i19 >= strArr.length) {
                        break;
                    }
                    Bitmap bitmap2 = (Bitmap) this.f181257g.get(c(strArr[i19], str, i17, i18));
                    if (bitmap2 != null) {
                        g4.a(imageView, bitmap2);
                        z16 = true;
                        break;
                    }
                    i19++;
                }
            }
            if (!z16) {
                e(imageView, i16);
            }
            synchronized (this.f181252b) {
                this.f181255e.put(strC, imageView);
            }
            e4 e4Var = this.f181260j;
            LinkedList linkedList = e4Var.f181146b;
            f4 f4Var = (f4) (linkedList.isEmpty() ? e4Var.a() : linkedList.removeFirst());
            f4Var.f181171d = strArr;
            f4Var.f181172e = str;
            f4Var.f181173f = strC;
            f4Var.f181174g = i17;
            f4Var.f181175h = i18;
            this.f181253c.postAtFrontOfQueue(f4Var);
        }
    }

    public void b() {
        this.f181251a = true;
        this.f181253c.getSerial().f220771b.g();
        yy0.w0.e(this.f181263m);
        SparseArray sparseArray = this.f181258h;
        mn0.h hVar = this.f181257g;
        this.f181258h = new SparseArray();
        this.f181257g = new mn0.h(1, getClass());
        ot4.d.b(new a4(this, sparseArray, hVar), "ImageEngine_destroy_" + System.currentTimeMillis());
    }

    public yy0.o0 d(String str, String str2, int i16, int i17) {
        s20.g gVar = this.f181262l;
        if (gVar == null) {
            return null;
        }
        ((ga) gVar).getClass();
        return new com.tencent.mm.plugin.fav.ui.d3(str, str2, i16, i17);
    }

    public final void e(ImageView imageView, int i16) throws Throwable {
        if (i16 == 0) {
            g4.a(imageView, null);
            return;
        }
        Bitmap bitmapDecodeResource = (Bitmap) this.f181258h.get(i16);
        if (bitmapDecodeResource == null) {
            bitmapDecodeResource = ao.b.decodeResource(imageView.getResources(), i16, null);
            this.f181258h.put(i16, bitmapDecodeResource);
        }
        g4.a(imageView, bitmapDecodeResource);
    }

    public i4(int i16) {
        this.f181251a = false;
        this.f181252b = new byte[0];
        this.f181261k = true;
        this.f181262l = null;
        c4 c4Var = new c4(this);
        this.f181263m = c4Var;
        this.f181255e = new HashMap();
        this.f181256f = new HashMap();
        ee5.b bVarA = ee5.b.a("ImageEngine");
        this.f181253c = new com.tencent.mm.sdk.platformtools.q3(bVarA);
        this.f181254d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f181259i = new x3(this, 16, bVarA);
        this.f181260j = new y3(this, 16, ee5.b.b());
        this.f181258h = new SparseArray();
        this.f181257g = new mn0.h(i16, new z3(this), getClass());
        yy0.w0.a(c4Var);
    }
}
