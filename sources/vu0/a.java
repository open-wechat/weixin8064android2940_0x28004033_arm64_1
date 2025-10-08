package vu0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.modelimage.loader.impr.i;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wu0.d;
import wu0.g;
import xu0.h;
import xu0.k;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: d */
    public static a f386182d;

    /* renamed from: a */
    public b f386183a;

    /* renamed from: b */
    public d f386184b;

    /* renamed from: c */
    public final k f386185c = new i();

    public a(Context context) {
        int i16 = d.f417265o;
        f(new wu0.c(context).a());
    }

    public static synchronized a b() {
        if (f386182d == null) {
            f386182d = new a(a3.f181960a);
        }
        return f386182d;
    }

    public void a(String str, ImageView imageView) {
        this.f386183a.b(new c(imageView, str));
    }

    public void c() {
        d dVar;
        b bVar = this.f386183a;
        if (bVar == null || (dVar = bVar.f386186a) == null) {
            return;
        }
        dVar.f417271f.clear();
        ((com.tencent.mm.modelimage.loader.impr.a) dVar.f417272g).getClass();
        bv0.b.a();
    }

    public void d(String str, g gVar, xu0.d dVar) {
        this.f386183a.f386187b.execute(new av0.a(str, gVar, this.f386183a, dVar));
    }

    public Bitmap e(String str) {
        d dVar;
        b bVar = this.f386183a;
        if (bVar == null || (dVar = bVar.f386186a) == null) {
            return null;
        }
        return dVar.f417271f.get(str);
    }

    public final synchronized void f(d dVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("[cpan] image loader configuration is null.");
        }
        if (this.f386184b == null) {
            this.f386183a = new b(dVar);
            this.f386184b = dVar;
        } else {
            m2.s("MicroMsg.imageloader.ImageLoader", "[cpan] image loader had init.", null);
        }
    }

    public void g(String str, ImageView imageView) {
        l(str, imageView, null, null, null, null, null, null, null);
    }

    public void h(String str, ImageView imageView, g gVar) {
        l(str, imageView, gVar, null, null, null, null, null, null);
    }

    public void i(String str, ImageView imageView, g gVar, h hVar) {
        l(str, imageView, gVar, null, null, hVar, null, null, null);
    }

    public void j(String str, ImageView imageView, g gVar, k kVar) {
        l(str, imageView, gVar, kVar, null, null, null, null, null);
    }

    public void k(String str, ImageView imageView, g gVar, k kVar, h hVar) throws Throwable {
        l(str, imageView, gVar, kVar, null, hVar, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:162:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(java.lang.String r20, android.widget.ImageView r21, wu0.g r22, xu0.k r23, xu0.l r24, xu0.h r25, xu0.f r26, xu0.e r27, xu0.n r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vu0.a.l(java.lang.String, android.widget.ImageView, wu0.g, xu0.k, xu0.l, xu0.h, xu0.f, xu0.e, xu0.n):void");
    }

    public void m(String str, ImageView imageView, h hVar) {
        l(str, imageView, null, null, null, hVar, null, null, null);
    }

    public void n(int i16) {
        if (i16 == 0 || i16 == 1) {
            this.f386183a.f386187b.resume();
        } else {
            this.f386183a.f386187b.pause();
        }
    }

    public void o(String str, Bitmap bitmap) {
        d dVar;
        b bVar = this.f386183a;
        if (bVar == null || (dVar = bVar.f386186a) == null) {
            return;
        }
        dVar.f417271f.a(str, bitmap);
    }

    public void p(String str) {
        d dVar;
        b bVar = this.f386183a;
        if (bVar == null || (dVar = bVar.f386186a) == null) {
            return;
        }
        dVar.f417271f.remove(str);
    }

    public final void q(ImageView imageView, g gVar) throws Resources.NotFoundException {
        if (imageView == null || gVar == null) {
            m2.s("MicroMsg.imageloader.ImageLoader", "[cpan] should show default image view or options is null.", null);
            return;
        }
        Drawable drawable = gVar.f417322q;
        int i16 = gVar.f417321p;
        if (!(i16 > 0 || drawable != null)) {
            if (gVar.f417326u) {
                imageView.setImageDrawable(null);
            }
        } else {
            if (i16 != 0) {
                imageView.setImageResource(i16);
                return;
            }
            Resources resources = this.f386184b.f417267b;
            if (i16 != 0) {
                drawable = resources.getDrawable(i16);
            }
            imageView.setImageDrawable(drawable);
        }
    }

    public a(d dVar) {
        f(dVar);
    }
}
