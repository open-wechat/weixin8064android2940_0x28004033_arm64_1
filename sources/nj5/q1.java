package nj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public final class q1 extends uj5.q {

    /* renamed from: g */
    public int f312268g;

    /* renamed from: h */
    public int f312269h;

    /* renamed from: i */
    public int f312270i;

    /* renamed from: m */
    public boolean f312271m;

    /* renamed from: n */
    public r1 f312272n = r1.INV;

    /* renamed from: o */
    public List f312273o = Collections.emptyList();

    /* renamed from: p */
    public List f312274p = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(uj5.v vVar) {
        e((s1) vVar);
        return this;
    }

    @Override // uj5.g0
    public uj5.h0 build() {
        s1 s1VarD = d();
        if (s1VarD.isInitialized()) {
            return s1VarD;
        }
        throw new uj5.x0(s1VarD);
    }

    public Object clone() {
        q1 q1Var = new q1();
        q1Var.e(d());
        return q1Var;
    }

    public s1 d() {
        s1 s1Var = new s1(this, null);
        int i16 = this.f312268g;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        s1Var.f312303g = this.f312269h;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        s1Var.f312304h = this.f312270i;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        s1Var.f312305i = this.f312271m;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        s1Var.f312306m = this.f312272n;
        if ((i16 & 16) == 16) {
            this.f312273o = Collections.unmodifiableList(this.f312273o);
            this.f312268g &= -17;
        }
        s1Var.f312307n = this.f312273o;
        if ((this.f312268g & 32) == 32) {
            this.f312274p = Collections.unmodifiableList(this.f312274p);
            this.f312268g &= -33;
        }
        s1Var.f312308o = this.f312274p;
        s1Var.f312302f = i17;
        return s1Var;
    }

    public q1 e(s1 s1Var) {
        if (s1Var == s1.f312299s) {
            return this;
        }
        int i16 = s1Var.f312302f;
        if ((i16 & 1) == 1) {
            int i17 = s1Var.f312303g;
            this.f312268g |= 1;
            this.f312269h = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = s1Var.f312304h;
            this.f312268g = 2 | this.f312268g;
            this.f312270i = i18;
        }
        if ((i16 & 4) == 4) {
            boolean z16 = s1Var.f312305i;
            this.f312268g = 4 | this.f312268g;
            this.f312271m = z16;
        }
        if ((i16 & 8) == 8) {
            r1 r1Var = s1Var.f312306m;
            r1Var.getClass();
            this.f312268g = 8 | this.f312268g;
            this.f312272n = r1Var;
        }
        if (!s1Var.f312307n.isEmpty()) {
            if (this.f312273o.isEmpty()) {
                this.f312273o = s1Var.f312307n;
                this.f312268g &= -17;
            } else {
                if ((this.f312268g & 16) != 16) {
                    this.f312273o = new ArrayList(this.f312273o);
                    this.f312268g |= 16;
                }
                this.f312273o.addAll(s1Var.f312307n);
            }
        }
        if (!s1Var.f312308o.isEmpty()) {
            if (this.f312274p.isEmpty()) {
                this.f312274p = s1Var.f312308o;
                this.f312268g &= -33;
            } else {
                if ((this.f312268g & 32) != 32) {
                    this.f312274p = new ArrayList(this.f312274p);
                    this.f312268g |= 32;
                }
                this.f312274p.addAll(s1Var.f312308o);
            }
        }
        c(s1Var);
        this.f373507d = this.f373507d.e(s1Var.f312301e);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x001b  */
    @Override // uj5.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public uj5.g0 q(uj5.h r2, uj5.l r3) throws java.lang.Throwable {
        /*
            r1 = this;
            uj5.j0 r0 = nj5.s1.f312300t     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.p1 r0 = (nj5.p1) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            nj5.s1 r2 = (nj5.s1) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.e(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            nj5.s1 r3 = (nj5.s1) r3     // Catch: java.lang.Throwable -> Le
            throw r2     // Catch: java.lang.Throwable -> L16
        L16:
            r2 = move-exception
            goto L19
        L18:
            r3 = 0
        L19:
            if (r3 == 0) goto L1e
            r1.e(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: nj5.q1.q(uj5.h, uj5.l):uj5.g0");
    }
}
