package aw2;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import cs.q0;
import ds.i0;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class y {

    /* renamed from: e */
    public static final String f10156e = com.tencent.mm.plugin.game.commlib.util.m.b(com.tencent.mm.plugin.game.commlib.util.l.ONE_MONTH) + "image/";

    /* renamed from: f */
    public static y f10157f;

    /* renamed from: b */
    public Bitmap f10159b;

    /* renamed from: c */
    public final rj.j f10160c = new mn0.h(6, y.class);

    /* renamed from: d */
    public final rj.j f10161d = new mn0.h(15, y.class);

    /* renamed from: a */
    public final ColorDrawable f10158a = new ColorDrawable(Color.parseColor("#EFEFF4"));

    public y() {
        try {
            Bitmap bitmapC = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
            this.f10159b = bitmapC;
            if (bitmapC != null && !bitmapC.isRecycled()) {
                com.tencent.mm.sdk.platformtools.x.o0(this.f10159b, false, r1.getWidth() * 0.5f);
            }
        } catch (Exception e16) {
            m2.j("MicroMsg.GameImageUtil", e16.getMessage(), null);
        }
        ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
        qd3.p.sa().add(new o(this));
    }

    public static y a() {
        if (f10157f == null) {
            synchronized (y.class) {
                if (f10157f == null) {
                    f10157f = new y();
                }
            }
        }
        return f10157f;
    }

    public void b(ImageView imageView, String str, float f16) {
        Bitmap bitmap;
        if (imageView == null || x8.K0(str)) {
            return;
        }
        rj.j jVar = this.f10160c;
        if (((on0.f) jVar).k(str) && (bitmap = (Bitmap) ((mn0.h) jVar).i(str)) != null && !bitmap.isRecycled()) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        Bitmap bitmapGa = ((cs.c) ((i0) n0.c(i0.class))).ga(str, 1, f16);
        if (bitmapGa != null && !bitmapGa.isRecycled()) {
            imageView.setImageBitmap(bitmapGa);
            ((mn0.h) jVar).put(str, bitmapGa);
        } else {
            WeakReference weakReference = new WeakReference(imageView);
            ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
            qd3.p.sa().add(new u(this, str, f16, weakReference));
        }
    }

    public Bitmap c(ImageView imageView, String str) {
        ((com.tencent.mm.feature.avatar.w) ((rt.c0) n0.c(rt.c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(str);
        if (bitmapA != null && !bitmapA.isRecycled()) {
            if (imageView != null) {
                imageView.setImageBitmap(bitmapA);
            }
            return bitmapA;
        }
        Bitmap bitmap = this.f10159b;
        if (bitmap == null || bitmap.isRecycled()) {
            try {
                this.f10159b = com.tencent.mm.sdk.platformtools.j.c(a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null));
            } catch (Exception unused) {
            }
        }
        Bitmap bitmap2 = this.f10159b;
        if (bitmap2 != null && !bitmap2.isRecycled() && imageView != null) {
            imageView.setImageBitmap(this.f10159b);
        }
        return this.f10159b;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.widget.ImageView r10, java.lang.String r11, aw2.w r12, aw2.x r13) {
        /*
            r9 = this;
            wu0.f r0 = new wu0.f
            r0.<init>()
            r12.getClass()
            r1 = 1
            r0.f417280a = r1
            com.tencent.mm.vfs.r6 r1 = new com.tencent.mm.vfs.r6
            java.lang.String r2 = aw2.y.f10156e
            com.tencent.mm.vfs.z7 r3 = com.tencent.mm.vfs.z7.a(r2)
            r1.<init>(r3)
            boolean r3 = r1.m()
            if (r3 != 0) goto L77
            com.tencent.mm.vfs.r6 r3 = r1.r()
            boolean r3 = r3.m()
            java.lang.String r4 = "MicroMsg.GameImageUtil"
            if (r3 != 0) goto L61
            com.tencent.mm.vfs.r6 r3 = r1.r()
            com.tencent.mm.vfs.r6 r5 = new com.tencent.mm.vfs.r6
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = r3.o()
            r6.append(r7)
            long r7 = java.lang.System.currentTimeMillis()
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            boolean r6 = r5.H()
            if (r6 == 0) goto L52
            r5.I(r3)
            goto L61
        L52:
            java.lang.String r1 = r3.o()
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r3 = "mkdir error, %s"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r3, r1)
            goto L77
        L61:
            boolean r3 = r1.H()
            if (r3 == 0) goto L6d
            boolean r1 = r1.w()
            if (r1 != 0) goto L77
        L6d:
            java.lang.String r1 = "mkdir error. %s"
            java.lang.Object[] r3 = new java.lang.Object[]{r2}
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r3)
        L77:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            byte[] r2 = r11.getBytes()
            java.lang.String r2 = rj.k.g(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r2 = r12.f10150b
            r0.f417281b = r2
            r0.f417285f = r1
            boolean r1 = r12.f10151c
            r0.f417299t = r1
            r1 = 0
            r0.f417298s = r1
            if (r10 == 0) goto Lae
            boolean r1 = r12.f10153e
            if (r1 == 0) goto Lae
            int r1 = r12.f10154f
            if (r1 != 0) goto Lab
            android.graphics.drawable.ColorDrawable r1 = r9.f10158a
            r10.setImageDrawable(r1)
            goto Lae
        Lab:
            r10.setImageResource(r1)
        Lae:
            wu0.g r0 = r0.a()
            vu0.a r1 = vu0.a.b()
            aw2.q r2 = new aw2.q
            r2.<init>(r9, r13, r12, r10)
            r10 = 0
            r1.i(r11, r10, r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.y.d(android.widget.ImageView, java.lang.String, aw2.w, aw2.x):void");
    }

    public void e(ImageView imageView, String str, w wVar, x xVar) {
        Bitmap bitmap;
        if (x8.K0(str)) {
            return;
        }
        if (wVar == null) {
            wVar = new v().a();
        }
        boolean z16 = false;
        if (wVar.f10149a) {
            rj.j jVar = this.f10161d;
            if (((on0.f) jVar).k(str) && (bitmap = (Bitmap) ((mn0.h) jVar).i(str)) != null && !bitmap.isRecycled()) {
                if (imageView != null) {
                    imageView.setImageBitmap(bitmap);
                }
                if (xVar != null) {
                    xVar.a(imageView, bitmap);
                }
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        d(imageView, str, wVar, xVar);
    }

    public void f(ImageView imageView, String str, int i16, int i17, int i18) {
        s sVar = new s(this, imageView, i17, i16, i18);
        Bitmap bitmap = (Bitmap) ((mn0.h) this.f10161d).i(str);
        if (bitmap == null || bitmap.isRecycled()) {
            d(null, str, new v().a(), new t(this, sVar, i16, i17, 0, str));
        } else {
            sVar.a(null, bitmap);
        }
    }
}
