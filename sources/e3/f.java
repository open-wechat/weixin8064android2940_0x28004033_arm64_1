package e3;

import a2.a0;
import a2.e1;
import a2.r;
import a2.y;
import a2.y0;
import a2.z0;
import android.text.TextPaint;
import kotlin.jvm.internal.o;
import z1.k;

/* loaded from: classes12.dex */
public final class f extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public h3.g f218093a;

    /* renamed from: b, reason: collision with root package name */
    public z0 f218094b;

    /* renamed from: c, reason: collision with root package name */
    public r f218095c;

    /* renamed from: d, reason: collision with root package name */
    public k f218096d;

    public f(int i16, float f16) {
        super(i16);
        ((TextPaint) this).density = f16;
        this.f218093a = h3.g.f258617b;
        z0 z0Var = z0.f783d;
        this.f218094b = z0.f783d;
    }

    public final void a(r rVar, long j16) {
        if (rVar == null) {
            setShader(null);
            return;
        }
        if (o.b(this.f218095c, rVar)) {
            k kVar = this.f218096d;
            if (kVar == null ? false : k.a(kVar.f441028a, j16)) {
                return;
            }
        }
        this.f218095c = rVar;
        this.f218096d = new k(j16);
        if (rVar instanceof e1) {
            setShader(null);
            b(((e1) rVar).f710b);
        } else if (rVar instanceof y0) {
            int i16 = k.f441027d;
            if (j16 != k.f441026c) {
                setShader(((y0) rVar).b(j16));
            }
        }
    }

    public final void b(long j16) {
        int iH;
        int i16 = y.f778k;
        if (!(j16 != y.f777j) || getColor() == (iH = a0.h(j16))) {
            return;
        }
        setColor(iH);
    }

    public final void c(z0 z0Var) {
        if (z0Var == null) {
            z0 z0Var2 = z0.f783d;
            z0Var = z0.f783d;
        }
        if (o.b(this.f218094b, z0Var)) {
            return;
        }
        this.f218094b = z0Var;
        z0 z0Var3 = z0.f783d;
        if (o.b(z0Var, z0.f783d)) {
            clearShadowLayer();
        } else {
            z0 z0Var4 = this.f218094b;
            setShadowLayer(z0Var4.f786c, z1.e.c(z0Var4.f785b), z1.e.d(this.f218094b.f785b), a0.h(this.f218094b.f784a));
        }
    }

    public final void d(h3.g gVar) {
        if (gVar == null) {
            gVar = h3.g.f258617b;
        }
        if (o.b(this.f218093a, gVar)) {
            return;
        }
        this.f218093a = gVar;
        setUnderlineText(gVar.a(h3.g.f258618c));
        setStrikeThruText(this.f218093a.a(h3.g.f258619d));
    }
}
