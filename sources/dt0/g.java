package dt0;

import a2.u;
import a2.z;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import i3.s;
import ji5.p;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class g extends d2.c {

    /* renamed from: i, reason: collision with root package name */
    public final Drawable f215943i;

    public g(Drawable drawable) {
        o.g(drawable, "drawable");
        this.f215943i = drawable;
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // d2.c
    public boolean b(float f16) {
        this.f215943i.setAlpha(p.f(fi5.d.b(f16 * 255), 0, 255));
        return true;
    }

    @Override // d2.c
    public boolean e(z zVar) {
        this.f215943i.setColorFilter(zVar != null ? zVar.f782a : null);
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
        return this.f215943i.setLayoutDirection(i16);
    }

    @Override // d2.c
    public long h() {
        Drawable drawable = this.f215943i;
        return z1.l.a(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        u uVarA = ((c2.b) iVar.u()).a();
        int iB = fi5.d.b(z1.k.d(iVar.a()));
        int iB2 = fi5.d.b(z1.k.b(iVar.a()));
        Drawable drawable = this.f215943i;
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
