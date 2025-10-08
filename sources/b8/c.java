package b8;

import a2.u;
import a2.z;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import c2.i;
import i3.s;
import j1.d4;
import j1.p4;
import j1.r4;
import j1.u2;
import ji5.p;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.j;
import oh5.n;
import z1.k;
import z1.l;

/* loaded from: classes12.dex */
public final class c extends d2.c implements d4 {

    /* renamed from: i */
    public final Drawable f13009i;

    /* renamed from: m */
    public final u2 f13010m;

    /* renamed from: n */
    public final g f13011n;

    public c(Drawable drawable) {
        o.g(drawable, "drawable");
        this.f13009i = drawable;
        this.f13010m = r4.c(0, null, 2, null);
        this.f13011n = h.a(new b(this));
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j1.d4
    public void a() {
        Drawable.Callback callback = (Drawable.Callback) ((n) this.f13011n).getValue();
        Drawable drawable = this.f13009i;
        drawable.setCallback(callback);
        drawable.setVisible(true, true);
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).start();
        }
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f13009i.setAlpha(p.f(fi5.d.b(f16 * 255), 0, 255));
        return true;
    }

    @Override // j1.d4
    public void c() {
        d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // j1.d4
    public void d() {
        Drawable drawable = this.f13009i;
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
        drawable.setVisible(false, false);
        drawable.setCallback(null);
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f13009i.setColorFilter(zVar == null ? null : zVar.f782a);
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
                throw new j();
            }
        } else {
            i16 = 0;
        }
        return this.f13009i.setLayoutDirection(i16);
    }

    @Override // d2.c
    public long h() {
        Drawable drawable = this.f13009i;
        return l.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // d2.c
    public void i(i iVar) {
        o.g(iVar, "<this>");
        u uVarA = ((c2.b) iVar.u()).a();
        ((Number) ((p4) this.f13010m).getValue()).intValue();
        int iB = fi5.d.b(k.d(iVar.a()));
        int iB2 = fi5.d.b(k.b(iVar.a()));
        Drawable drawable = this.f13009i;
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
