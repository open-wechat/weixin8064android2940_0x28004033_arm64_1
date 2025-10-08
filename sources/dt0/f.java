package dt0;

import a2.u;
import a2.z;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import i3.s;
import j1.d4;
import j1.p4;
import j1.r4;
import j1.u2;
import ji5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class f extends d2.c implements d4 {

    /* renamed from: i, reason: collision with root package name */
    public final Drawable f215941i;

    /* renamed from: m, reason: collision with root package name */
    public final u2 f215942m;

    public f(Drawable drawable) {
        o.g(drawable, "drawable");
        this.f215941i = drawable;
        this.f215942m = r4.c(0, null, 2, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // j1.d4
    public void a() {
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f215941i.setAlpha(p.f(fi5.d.b(f16 * 255), 0, 255));
        return true;
    }

    @Override // j1.d4
    public void c() {
    }

    @Override // j1.d4
    public void d() {
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f215941i.setColorFilter(zVar != null ? zVar.f782a : null);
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
        return this.f215941i.setLayoutDirection(i16);
    }

    @Override // d2.c
    public long h() {
        Drawable drawable = this.f215941i;
        return z1.l.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        u uVarA = ((c2.b) iVar.u()).a();
        ((Number) ((p4) this.f215942m).getValue()).intValue();
        int iB = fi5.d.b(z1.k.d(iVar.a()));
        int iB2 = fi5.d.b(z1.k.b(iVar.a()));
        Drawable drawable = this.f215941i;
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
