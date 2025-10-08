package g1;

import androidx.compose.ui.platform.c4;
import androidx.compose.ui.platform.e4;
import f1.c5;
import f1.d5;
import f1.l3;
import j1.p4;
import j1.u2;

/* loaded from: classes12.dex */
public final class x0 implements l3 {

    /* renamed from: a */
    public final /* synthetic */ y0 f234891a;

    public x0(y0 y0Var) {
        this.f234891a = y0Var;
    }

    @Override // f1.l3
    public void a(long j16) {
    }

    @Override // f1.l3
    public void b(long j16) {
        d5 d5Var;
        y0 y0Var = this.f234891a;
        if (y0Var.j().f19282a.f388478d.length() == 0) {
            return;
        }
        long jF = z1.e.f(y0Var.f234907m, j16);
        y0Var.f234907m = jF;
        c5 c5Var = y0Var.f234898d;
        if (c5Var != null && (d5Var = c5Var.f224979g) != null) {
            z1.e eVar = new z1.e(z1.e.f(y0Var.f234905k, jF));
            u2 u2Var = y0Var.f234909o;
            ((p4) u2Var).setValue(eVar);
            Integer num = y0Var.f234906l;
            int iIntValue = num != null ? num.intValue() : d5Var.b(y0Var.f234905k, false);
            z1.e eVar2 = (z1.e) ((p4) u2Var).getValue();
            kotlin.jvm.internal.o.d(eVar2);
            y0.c(y0Var, y0Var.j(), iIntValue, d5Var.b(eVar2.f441011a, false), false, u.f234884c);
        }
        c5 c5Var2 = y0Var.f234898d;
        if (c5Var2 == null) {
            return;
        }
        c5Var2.f224981i = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0053  */
    @Override // f1.l3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(long r10) {
        /*
            r9 = this;
            g1.y0 r6 = r9.f234891a
            j1.u2 r0 = r6.f234908n
            j1.p4 r0 = (j1.p4) r0
            java.lang.Object r0 = r0.getValue()
            f1.u1 r0 = (f1.u1) r0
            if (r0 == 0) goto Lf
            return
        Lf:
            f1.u1 r0 = f1.u1.SelectionEnd
            j1.u2 r1 = r6.f234908n
            j1.p4 r1 = (j1.p4) r1
            r1.setValue(r0)
            f1.c5 r0 = r6.f234898d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L53
            f1.d5 r0 = r0.f224979g
            if (r0 == 0) goto L53
            long r3 = r0.a(r10)
            long r3 = r0.c(r3)
            float r5 = z1.e.d(r3)
            w2.k1 r0 = r0.f225005a
            int r5 = r0.g(r5)
            float r7 = z1.e.c(r3)
            float r8 = r0.h(r5)
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 < 0) goto L4e
            float r3 = z1.e.c(r3)
            float r0 = r0.i(r5)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L4e
            r0 = r1
            goto L4f
        L4e:
            r0 = r2
        L4f:
            if (r0 != r1) goto L53
            r0 = r1
            goto L54
        L53:
            r0 = r2
        L54:
            if (r0 != 0) goto La6
            f1.c5 r0 = r6.f234898d
            if (r0 == 0) goto La6
            f1.d5 r0 = r0.f224979g
            if (r0 == 0) goto La6
            c3.v r1 = r6.f234896b
            float r10 = z1.e.d(r10)
            r11 = 0
            long r10 = z1.f.a(r11, r10)
            long r10 = r0.a(r10)
            long r10 = r0.c(r10)
            float r10 = z1.e.d(r10)
            w2.k1 r11 = r0.f225005a
            int r10 = r11.g(r10)
            int r10 = r11.e(r10, r2)
            c3.t r1 = (c3.t) r1
            r1.getClass()
            g2.a r11 = r6.f234902h
            if (r11 == 0) goto L8f
            r0 = 9
            g2.b r11 = (g2.b) r11
            r11.a(r0)
        L8f:
            c3.e0 r11 = r6.j()
            w2.d r11 = r11.f19282a
            long r0 = w2.n1.a(r10, r10)
            c3.e0 r10 = r6.e(r11, r0)
            r6.h()
            di5.l r11 = r6.f234897c
            r11.invoke(r10)
            return
        La6:
            c3.e0 r0 = r6.j()
            w2.d r0 = r0.f19282a
            java.lang.String r0 = r0.f388478d
            int r0 = r0.length()
            if (r0 != 0) goto Lb5
            r2 = r1
        Lb5:
            if (r2 == 0) goto Lb8
            return
        Lb8:
            r6.h()
            f1.c5 r0 = r6.f234898d
            if (r0 == 0) goto Lda
            f1.d5 r0 = r0.f224979g
            if (r0 == 0) goto Lda
            int r7 = r0.b(r10, r1)
            c3.e0 r1 = r6.j()
            r4 = 0
            g1.v r5 = g1.u.f234884c
            r0 = r6
            r2 = r7
            r3 = r7
            g1.y0.c(r0, r1, r2, r3, r4, r5)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r6.f234906l = r0
        Lda:
            r6.f234905k = r10
            z1.e r0 = new z1.e
            r0.<init>(r10)
            j1.u2 r10 = r6.f234909o
            j1.p4 r10 = (j1.p4) r10
            r10.setValue(r0)
            long r10 = z1.e.f441007b
            r6.f234907m = r10
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.x0.c(long):void");
    }

    @Override // f1.l3
    public void d() {
    }

    @Override // f1.l3
    public void onCancel() {
    }

    @Override // f1.l3
    public void onStop() {
        y0 y0Var = this.f234891a;
        y0.b(y0Var, null);
        y0.a(y0Var, null);
        c5 c5Var = y0Var.f234898d;
        if (c5Var != null) {
            c5Var.f224981i = true;
        }
        c4 c4Var = y0Var.f234901g;
        if ((c4Var != null ? ((androidx.compose.ui.platform.c1) c4Var).f6212d : null) == e4.Hidden) {
            y0Var.n();
        }
        y0Var.f234906l = null;
    }
}
