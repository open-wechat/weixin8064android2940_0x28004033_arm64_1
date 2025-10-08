package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class w extends uj5.p implements uj5.i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f312365e;

    /* renamed from: f, reason: collision with root package name */
    public x f312366f = x.RETURNS_CONSTANT;

    /* renamed from: g, reason: collision with root package name */
    public List f312367g = Collections.emptyList();

    /* renamed from: h, reason: collision with root package name */
    public g0 f312368h = g0.f312025r;

    /* renamed from: i, reason: collision with root package name */
    public y f312369i = y.AT_MOST_ONCE;

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        d((z) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        z zVarC = c();
        if (zVarC.isInitialized()) {
            return zVarC;
        }
        throw new uj5.x0(zVarC);
    }

    public z c() {
        z zVar = new z(this, null);
        int i16 = this.f312365e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        zVar.f312409f = this.f312366f;
        if ((i16 & 2) == 2) {
            this.f312367g = Collections.unmodifiableList(this.f312367g);
            this.f312365e &= -3;
        }
        zVar.f312410g = this.f312367g;
        if ((i16 & 4) == 4) {
            i17 |= 2;
        }
        zVar.f312411h = this.f312368h;
        if ((i16 & 8) == 8) {
            i17 |= 4;
        }
        zVar.f312412i = this.f312369i;
        zVar.f312408e = i17;
        return zVar;
    }

    public Object clone() {
        w wVar = new w();
        wVar.d(c());
        return wVar;
    }

    public w d(z zVar) {
        g0 g0Var;
        if (zVar == z.f312405o) {
            return this;
        }
        if ((zVar.f312408e & 1) == 1) {
            x xVar = zVar.f312409f;
            xVar.getClass();
            this.f312365e |= 1;
            this.f312366f = xVar;
        }
        if (!zVar.f312410g.isEmpty()) {
            if (this.f312367g.isEmpty()) {
                this.f312367g = zVar.f312410g;
                this.f312365e &= -3;
            } else {
                if ((this.f312365e & 2) != 2) {
                    this.f312367g = new ArrayList(this.f312367g);
                    this.f312365e |= 2;
                }
                this.f312367g.addAll(zVar.f312410g);
            }
        }
        if ((zVar.f312408e & 2) == 2) {
            g0 g0Var2 = zVar.f312411h;
            if ((this.f312365e & 4) != 4 || (g0Var = this.f312368h) == g0.f312025r) {
                this.f312368h = g0Var2;
            } else {
                e0 e0Var = new e0();
                e0Var.d(g0Var);
                e0Var.d(g0Var2);
                this.f312368h = e0Var.c();
            }
            this.f312365e |= 4;
        }
        if ((zVar.f312408e & 4) == 4) {
            y yVar = zVar.f312412i;
            yVar.getClass();
            this.f312365e |= 8;
            this.f312369i = yVar;
        }
        this.f373507d = this.f373507d.e(zVar.f312407d);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.z.f312406p     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.v r0 = (nj5.v) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.z r2 = (nj5.z) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.z r3 = (nj5.z) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.d(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.w.q(uj5.h, uj5.l):uj5.g0");
    }
}
