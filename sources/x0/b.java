package x0;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.widget.EdgeEffect;
import j1.p4;
import j1.r4;
import java.util.List;

/* loaded from: classes12.dex */
public final class b implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final z1 f418646a;

    /* renamed from: b, reason: collision with root package name */
    public final EdgeEffect f418647b;

    /* renamed from: c, reason: collision with root package name */
    public final EdgeEffect f418648c;

    /* renamed from: d, reason: collision with root package name */
    public final EdgeEffect f418649d;

    /* renamed from: e, reason: collision with root package name */
    public final EdgeEffect f418650e;

    /* renamed from: f, reason: collision with root package name */
    public final List f418651f;

    /* renamed from: g, reason: collision with root package name */
    public final EdgeEffect f418652g;

    /* renamed from: h, reason: collision with root package name */
    public final EdgeEffect f418653h;

    /* renamed from: i, reason: collision with root package name */
    public final EdgeEffect f418654i;

    /* renamed from: j, reason: collision with root package name */
    public final EdgeEffect f418655j;

    /* renamed from: k, reason: collision with root package name */
    public final j1.u2 f418656k;

    /* renamed from: l, reason: collision with root package name */
    public long f418657l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f418658m;

    public b(Context context, z1 overScrollConfig) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(overScrollConfig, "overScrollConfig");
        this.f418646a = overScrollConfig;
        p1 p1Var = p1.f418906a;
        EdgeEffect edgeEffectA = p1Var.a(context, null);
        this.f418647b = edgeEffectA;
        EdgeEffect edgeEffectA2 = p1Var.a(context, null);
        this.f418648c = edgeEffectA2;
        EdgeEffect edgeEffectA3 = p1Var.a(context, null);
        this.f418649d = edgeEffectA3;
        EdgeEffect edgeEffectA4 = p1Var.a(context, null);
        this.f418650e = edgeEffectA4;
        List listI = ph5.c0.i(edgeEffectA3, edgeEffectA, edgeEffectA4, edgeEffectA2);
        this.f418651f = listI;
        this.f418652g = p1Var.a(context, null);
        this.f418653h = p1Var.a(context, null);
        this.f418654i = p1Var.a(context, null);
        this.f418655j = p1Var.a(context, null);
        int size = listI.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((EdgeEffect) listI.get(i16)).setColor(a2.a0.h(this.f418646a.f419053a));
        }
        this.f418656k = r4.b(oh5.f0.f319900a, j1.v2.f275822a);
        int i17 = z1.k.f441027d;
        this.f418657l = z1.k.f441025b;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    @Override // x0.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long a(long r8, z1.e r10, int r11) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.b.a(long, z1.e, int):long");
    }

    @Override // x0.c2
    public boolean b() {
        boolean z16;
        long jB = z1.l.b(this.f418657l);
        p1 p1Var = p1.f418906a;
        if (p1Var.b(this.f418649d) == 0.0f) {
            z16 = false;
        } else {
            int i16 = z1.e.f441010e;
            n(z1.e.f441007b, jB);
            z16 = true;
        }
        if (!(p1Var.b(this.f418650e) == 0.0f)) {
            int i17 = z1.e.f441010e;
            o(z1.e.f441007b, jB);
            z16 = true;
        }
        if (!(p1Var.b(this.f418647b) == 0.0f)) {
            int i18 = z1.e.f441010e;
            p(z1.e.f441007b, jB);
            z16 = true;
        }
        if (p1Var.b(this.f418648c) == 0.0f) {
            return z16;
        }
        int i19 = z1.e.f441010e;
        m(z1.e.f441007b, jB);
        return true;
    }

    @Override // x0.c2
    public void c(c2.i iVar) {
        boolean zI;
        kotlin.jvm.internal.o.g(iVar, "<this>");
        a2.u uVarA = ((c2.b) iVar.u()).a();
        ((p4) this.f418656k).getValue();
        if (k()) {
            return;
        }
        Canvas canvas = a2.c.f688a;
        kotlin.jvm.internal.o.g(uVarA, "<this>");
        Canvas canvas2 = ((a2.b) uVarA).f684a;
        p1 p1Var = p1.f418906a;
        EdgeEffect edgeEffect = this.f418654i;
        boolean z16 = true;
        if (!(p1Var.b(edgeEffect) == 0.0f)) {
            j(iVar, edgeEffect, canvas2);
            edgeEffect.finish();
        }
        EdgeEffect edgeEffect2 = this.f418649d;
        if (edgeEffect2.isFinished()) {
            zI = false;
        } else {
            zI = i(iVar, edgeEffect2, canvas2);
            p1Var.c(edgeEffect, p1Var.b(edgeEffect2), 0.0f);
        }
        EdgeEffect edgeEffect3 = this.f418652g;
        if (!(p1Var.b(edgeEffect3) == 0.0f)) {
            h(iVar, edgeEffect3, canvas2);
            edgeEffect3.finish();
        }
        EdgeEffect edgeEffect4 = this.f418647b;
        boolean zIsFinished = edgeEffect4.isFinished();
        z1 z1Var = this.f418646a;
        if (!zIsFinished) {
            int iSave = canvas2.save();
            canvas2.translate(0.0f, iVar.Q(((z0.e2) z1Var.f419055c).f440772b));
            boolean zDraw = edgeEffect4.draw(canvas2);
            canvas2.restoreToCount(iSave);
            zI = zDraw || zI;
            p1Var.c(edgeEffect3, p1Var.b(edgeEffect4), 0.0f);
        }
        EdgeEffect edgeEffect5 = this.f418655j;
        if (!(p1Var.b(edgeEffect5) == 0.0f)) {
            i(iVar, edgeEffect5, canvas2);
            edgeEffect5.finish();
        }
        EdgeEffect edgeEffect6 = this.f418650e;
        if (!edgeEffect6.isFinished()) {
            zI = j(iVar, edgeEffect6, canvas2) || zI;
            p1Var.c(edgeEffect5, p1Var.b(edgeEffect6), 0.0f);
        }
        EdgeEffect edgeEffect7 = this.f418653h;
        if (!(p1Var.b(edgeEffect7) == 0.0f)) {
            int iSave2 = canvas2.save();
            canvas2.translate(0.0f, iVar.Q(((z0.e2) z1Var.f419055c).f440772b));
            edgeEffect7.draw(canvas2);
            canvas2.restoreToCount(iSave2);
            edgeEffect7.finish();
        }
        EdgeEffect edgeEffect8 = this.f418648c;
        if (!edgeEffect8.isFinished()) {
            if (!h(iVar, edgeEffect8, canvas2) && !zI) {
                z16 = false;
            }
            p1Var.c(edgeEffect7, p1Var.b(edgeEffect8), 0.0f);
            zI = z16;
        }
        if (zI) {
            l();
        }
    }

    @Override // x0.c2
    public void d(long j16, long j17, z1.e eVar, int i16) {
        boolean z16;
        boolean zIsFinished;
        if (k()) {
            return;
        }
        if (i16 == 1) {
            long jB = eVar != null ? eVar.f441011a : z1.l.b(this.f418657l);
            if (z1.e.c(j17) > 0.0f) {
                n(j17, jB);
            } else if (z1.e.c(j17) < 0.0f) {
                o(j17, jB);
            }
            if (z1.e.d(j17) > 0.0f) {
                p(j17, jB);
            } else if (z1.e.d(j17) < 0.0f) {
                m(j17, jB);
            }
            int i17 = z1.e.f441010e;
            z16 = !z1.e.a(j17, z1.e.f441007b);
        } else {
            z16 = false;
        }
        EdgeEffect edgeEffect = this.f418649d;
        if (edgeEffect.isFinished() || z1.e.c(j16) >= 0.0f) {
            zIsFinished = false;
        } else {
            edgeEffect.onRelease();
            zIsFinished = edgeEffect.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f418650e;
        if (!edgeEffect2.isFinished() && z1.e.c(j16) > 0.0f) {
            edgeEffect2.onRelease();
            zIsFinished = zIsFinished || edgeEffect2.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f418647b;
        if (!edgeEffect3.isFinished() && z1.e.d(j16) < 0.0f) {
            edgeEffect3.onRelease();
            zIsFinished = zIsFinished || edgeEffect3.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f418648c;
        if (!edgeEffect4.isFinished() && z1.e.d(j16) > 0.0f) {
            edgeEffect4.onRelease();
            zIsFinished = zIsFinished || edgeEffect4.isFinished();
        }
        if (zIsFinished || z16) {
            l();
        }
    }

    @Override // x0.c2
    public void e(long j16) {
        if (k()) {
            return;
        }
        if (i3.w.b(j16) > 0.0f) {
            int iB = fi5.d.b(i3.w.b(j16));
            EdgeEffect edgeEffect = this.f418649d;
            kotlin.jvm.internal.o.g(edgeEffect, "<this>");
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect.isFinished()) {
                edgeEffect.onAbsorb(iB);
            }
        } else if (i3.w.b(j16) < 0.0f) {
            int i16 = -fi5.d.b(i3.w.b(j16));
            EdgeEffect edgeEffect2 = this.f418650e;
            kotlin.jvm.internal.o.g(edgeEffect2, "<this>");
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect2.isFinished()) {
                edgeEffect2.onAbsorb(i16);
            }
        }
        if (i3.w.c(j16) > 0.0f) {
            int iB2 = fi5.d.b(i3.w.c(j16));
            EdgeEffect edgeEffect3 = this.f418647b;
            kotlin.jvm.internal.o.g(edgeEffect3, "<this>");
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect3.isFinished()) {
                edgeEffect3.onAbsorb(iB2);
            }
        } else if (i3.w.c(j16) < 0.0f) {
            int i17 = -fi5.d.b(i3.w.c(j16));
            EdgeEffect edgeEffect4 = this.f418648c;
            kotlin.jvm.internal.o.g(edgeEffect4, "<this>");
            if (Build.VERSION.SDK_INT >= 31 || edgeEffect4.isFinished()) {
                edgeEffect4.onAbsorb(i17);
            }
        }
        if (j16 == i3.w.f266520b) {
            return;
        }
        l();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c8  */
    @Override // x0.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long f(long r11) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.b.f(long):long");
    }

    @Override // x0.c2
    public void g(long j16, boolean z16) {
        boolean z17 = !z1.k.a(j16, this.f418657l);
        boolean z18 = this.f418658m != z16;
        this.f418657l = j16;
        this.f418658m = z16;
        if (z17) {
            this.f418647b.setSize(fi5.d.b(z1.k.d(j16)), fi5.d.b(z1.k.b(j16)));
            this.f418648c.setSize(fi5.d.b(z1.k.d(j16)), fi5.d.b(z1.k.b(j16)));
            this.f418649d.setSize(fi5.d.b(z1.k.b(j16)), fi5.d.b(z1.k.d(j16)));
            this.f418650e.setSize(fi5.d.b(z1.k.b(j16)), fi5.d.b(z1.k.d(j16)));
            this.f418652g.setSize(fi5.d.b(z1.k.d(j16)), fi5.d.b(z1.k.b(j16)));
            this.f418653h.setSize(fi5.d.b(z1.k.d(j16)), fi5.d.b(z1.k.b(j16)));
            this.f418654i.setSize(fi5.d.b(z1.k.b(j16)), fi5.d.b(z1.k.d(j16)));
            this.f418655j.setSize(fi5.d.b(z1.k.b(j16)), fi5.d.b(z1.k.d(j16)));
        }
        if (z18 || z17) {
            l();
            release();
        }
    }

    public final boolean h(c2.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-z1.k.d(this.f418657l), (-z1.k.b(this.f418657l)) + iVar.Q(((z0.e2) this.f418646a.f419055c).f440774d));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean i(c2.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-z1.k.b(this.f418657l), iVar.Q(((z0.e2) this.f418646a.f419055c).a(iVar.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean j(c2.i iVar, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iB = fi5.d.b(z1.k.d(this.f418657l));
        float fB = ((z0.e2) this.f418646a.f419055c).b(iVar.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iB) + iVar.Q(fB));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean k() {
        return (this.f418646a.f419054b || this.f418658m) ? false : true;
    }

    public final void l() {
        ((p4) this.f418656k).setValue(oh5.f0.f319900a);
    }

    public final float m(long j16, long j17) {
        float fC = z1.e.c(j17) / z1.k.d(this.f418657l);
        float fC2 = -(z1.e.d(j16) / z1.k.b(this.f418657l));
        float f16 = 1 - fC;
        EdgeEffect edgeEffect = this.f418648c;
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            fC2 = e.f418703a.c(edgeEffect, fC2, f16);
        } else {
            edgeEffect.onPull(fC2, f16);
        }
        return (-fC2) * z1.k.b(this.f418657l);
    }

    public final float n(long j16, long j17) {
        float fD = z1.e.d(j17) / z1.k.b(this.f418657l);
        float fC = z1.e.c(j16) / z1.k.d(this.f418657l);
        float f16 = 1 - fD;
        EdgeEffect edgeEffect = this.f418649d;
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            fC = e.f418703a.c(edgeEffect, fC, f16);
        } else {
            edgeEffect.onPull(fC, f16);
        }
        return fC * z1.k.d(this.f418657l);
    }

    public final float o(long j16, long j17) {
        float fD = z1.e.d(j17) / z1.k.b(this.f418657l);
        float fC = -(z1.e.c(j16) / z1.k.d(this.f418657l));
        EdgeEffect edgeEffect = this.f418650e;
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            fC = e.f418703a.c(edgeEffect, fC, fD);
        } else {
            edgeEffect.onPull(fC, fD);
        }
        return (-fC) * z1.k.d(this.f418657l);
    }

    public final float p(long j16, long j17) {
        float fC = z1.e.c(j17) / z1.k.d(this.f418657l);
        float fD = z1.e.d(j16) / z1.k.b(this.f418657l);
        EdgeEffect edgeEffect = this.f418647b;
        kotlin.jvm.internal.o.g(edgeEffect, "<this>");
        if (Build.VERSION.SDK_INT >= 31) {
            fD = e.f418703a.c(edgeEffect, fD, fC);
        } else {
            edgeEffect.onPull(fD, fC);
        }
        return fD * z1.k.b(this.f418657l);
    }

    @Override // x0.c2
    public void release() {
        if (k()) {
            return;
        }
        List list = this.f418651f;
        int size = list.size();
        boolean z16 = false;
        for (int i16 = 0; i16 < size; i16++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i16);
            edgeEffect.onRelease();
            z16 = edgeEffect.isFinished() || z16;
        }
        if (z16) {
            l();
        }
    }
}
