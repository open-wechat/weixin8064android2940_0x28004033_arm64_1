package qj5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import uj5.h0;
import uj5.i0;
import uj5.v;
import uj5.x0;

/* loaded from: classes14.dex */
public final class n extends uj5.p implements i0 {

    /* renamed from: e, reason: collision with root package name */
    public int f337653e;

    /* renamed from: g, reason: collision with root package name */
    public int f337655g;

    /* renamed from: f, reason: collision with root package name */
    public int f337654f = 1;

    /* renamed from: h, reason: collision with root package name */
    public Object f337656h = "";

    /* renamed from: i, reason: collision with root package name */
    public o f337657i = o.NONE;

    /* renamed from: m, reason: collision with root package name */
    public List f337658m = Collections.emptyList();

    /* renamed from: n, reason: collision with root package name */
    public List f337659n = Collections.emptyList();

    @Override // uj5.p
    public /* bridge */ /* synthetic */ uj5.p b(v vVar) {
        d((p) vVar);
        return this;
    }

    @Override // uj5.g0
    public h0 build() {
        p pVarC = c();
        if (pVarC.isInitialized()) {
            return pVarC;
        }
        throw new x0(pVarC);
    }

    public p c() {
        p pVar = new p(this, null);
        int i16 = this.f337653e;
        int i17 = (i16 & 1) != 1 ? 0 : 1;
        pVar.f337669f = this.f337654f;
        if ((i16 & 2) == 2) {
            i17 |= 2;
        }
        pVar.f337670g = this.f337655g;
        if ((i16 & 4) == 4) {
            i17 |= 4;
        }
        pVar.f337671h = this.f337656h;
        if ((i16 & 8) == 8) {
            i17 |= 8;
        }
        pVar.f337672i = this.f337657i;
        if ((i16 & 16) == 16) {
            this.f337658m = Collections.unmodifiableList(this.f337658m);
            this.f337653e &= -17;
        }
        pVar.f337673m = this.f337658m;
        if ((this.f337653e & 32) == 32) {
            this.f337659n = Collections.unmodifiableList(this.f337659n);
            this.f337653e &= -33;
        }
        pVar.f337675o = this.f337659n;
        pVar.f337668e = i17;
        return pVar;
    }

    public Object clone() {
        n nVar = new n();
        nVar.d(c());
        return nVar;
    }

    public n d(p pVar) {
        if (pVar == p.f337665s) {
            return this;
        }
        int i16 = pVar.f337668e;
        if ((i16 & 1) == 1) {
            int i17 = pVar.f337669f;
            this.f337653e |= 1;
            this.f337654f = i17;
        }
        if ((i16 & 2) == 2) {
            int i18 = pVar.f337670g;
            this.f337653e = 2 | this.f337653e;
            this.f337655g = i18;
        }
        if ((i16 & 4) == 4) {
            this.f337653e |= 4;
            this.f337656h = pVar.f337671h;
        }
        if ((i16 & 8) == 8) {
            o oVar = pVar.f337672i;
            oVar.getClass();
            this.f337653e = 8 | this.f337653e;
            this.f337657i = oVar;
        }
        if (!pVar.f337673m.isEmpty()) {
            if (this.f337658m.isEmpty()) {
                this.f337658m = pVar.f337673m;
                this.f337653e &= -17;
            } else {
                if ((this.f337653e & 16) != 16) {
                    this.f337658m = new ArrayList(this.f337658m);
                    this.f337653e |= 16;
                }
                this.f337658m.addAll(pVar.f337673m);
            }
        }
        if (!pVar.f337675o.isEmpty()) {
            if (this.f337659n.isEmpty()) {
                this.f337659n = pVar.f337675o;
                this.f337653e &= -33;
            } else {
                if ((this.f337653e & 32) != 32) {
                    this.f337659n = new ArrayList(this.f337659n);
                    this.f337653e |= 32;
                }
                this.f337659n.addAll(pVar.f337675o);
            }
        }
        this.f373507d = this.f373507d.e(pVar.f337667d);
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
            uj5.j0 r0 = qj5.p.f337666t     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.m r0 = (qj5.m) r0     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            java.lang.Object r2 = r0.a(r2, r3)     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            qj5.p r2 = (qj5.p) r2     // Catch: java.lang.Throwable -> Le uj5.z -> L10
            r1.d(r2)
            return r1
        Le:
            r2 = move-exception
            goto L18
        L10:
            r2 = move-exception
            uj5.h0 r3 = r2.f373541d     // Catch: java.lang.Throwable -> Le
            qj5.p r3 = (qj5.p) r3     // Catch: java.lang.Throwable -> Le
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
        throw new UnsupportedOperationException("Method not decompiled: qj5.n.q(uj5.h, uj5.l):uj5.g0");
    }
}
