package dt0;

import a2.z;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.tencent.mm.plugin.gif.u;
import i3.s;
import j1.d4;
import j1.p4;
import j1.r4;
import j1.u2;
import ji5.p;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes12.dex */
public final class c extends d2.c implements d4 {

    /* renamed from: i */
    public final Drawable f215934i;

    /* renamed from: m */
    public final u2 f215935m;

    /* renamed from: n */
    public final u2 f215936n;

    /* renamed from: o */
    public boolean f215937o;

    /* renamed from: p */
    public final oh5.g f215938p;

    public c(String key, Drawable drawable) {
        o.g(key, "key");
        o.g(drawable, "drawable");
        this.f215934i = drawable;
        this.f215935m = r4.c(0, null, 2, null);
        this.f215936n = r4.c(new z1.k(e.a(drawable)), null, 2, null);
        this.f215938p = oh5.h.a(new b(this));
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // j1.d4
    public void a() {
        Drawable.Callback callback = (Drawable.Callback) ((n) this.f215938p).getValue();
        Drawable drawable = this.f215934i;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (this.f215937o) {
            return;
        }
        if (drawable instanceof u) {
            ((u) drawable).d();
        }
        if (drawable instanceof com.tencent.mm.plugin.gif.k) {
            ((com.tencent.mm.plugin.gif.k) drawable).d();
        }
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f215934i.setAlpha(p.f(fi5.d.b(f16 * 255), 0, 255));
        return true;
    }

    @Override // j1.d4
    public void c() {
        Drawable drawable = this.f215934i;
        if (drawable instanceof u) {
            ((u) drawable).b();
        }
        if (drawable instanceof com.tencent.mm.plugin.gif.k) {
            ((com.tencent.mm.plugin.gif.k) drawable).b();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // j1.d4
    public void d() {
        Drawable drawable = this.f215934i;
        if (drawable instanceof u) {
            ((u) drawable).b();
        }
        if (drawable instanceof com.tencent.mm.plugin.gif.k) {
            ((com.tencent.mm.plugin.gif.k) drawable).b();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f215934i.setColorFilter(zVar != null ? zVar.f782a : null);
        return true;
    }

    @Override // d2.c
    public boolean f(s layoutDirection) {
        int i16;
        o.g(layoutDirection, "layoutDirection");
        int iOrdinal = layoutDirection.ordinal();
        if (iOrdinal != 0) {
            i16 = 1;
            if (iOrdinal != 1) {
                throw new oh5.j();
            }
        } else {
            i16 = 0;
        }
        return this.f215934i.setLayoutDirection(i16);
    }

    @Override // d2.c
    public long h() {
        return ((z1.k) ((p4) this.f215936n).getValue()).f441028a;
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        a2.u uVarA = ((c2.b) iVar.u()).a();
        ((Number) ((p4) this.f215935m).getValue()).intValue();
        int iB = fi5.d.b(z1.k.d(iVar.a()));
        int iB2 = fi5.d.b(z1.k.b(iVar.a()));
        Drawable drawable = this.f215934i;
        drawable.setBounds(0, 0, iB, iB2);
        try {
            uVarA.c();
            Canvas canvas = a2.c.f688a;
            drawable.draw(((a2.b) uVarA).f684a);
        } finally {
            uVarA.b();
        }
    }
}
