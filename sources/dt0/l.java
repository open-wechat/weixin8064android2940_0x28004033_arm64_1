package dt0;

import a2.z;
import com.tencent.mm.sdk.platformtools.m2;
import j1.d4;
import j1.p4;
import j1.r4;
import j1.u2;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes12.dex */
public final class l extends d2.c implements d4 {

    /* renamed from: i, reason: collision with root package name */
    public final String f215950i;

    /* renamed from: m, reason: collision with root package name */
    public final u2 f215951m;

    /* renamed from: n, reason: collision with root package name */
    public final u2 f215952n;

    /* renamed from: o, reason: collision with root package name */
    public final u2 f215953o;

    /* renamed from: p, reason: collision with root package name */
    public final u2 f215954p;

    /* renamed from: q, reason: collision with root package name */
    public final x0 f215955q;

    /* renamed from: r, reason: collision with root package name */
    public q2 f215956r;

    public l(String url) {
        o.g(url, "url");
        this.f215950i = url;
        this.f215951m = r4.c(null, null, 2, null);
        this.f215952n = r4.c(Boolean.FALSE, null, 2, null);
        this.f215953o = r4.c(Float.valueOf(1.0f), null, 2, null);
        this.f215954p = r4.c(null, null, 2, null);
        this.f215955q = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    @Override // j1.d4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r14 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "onRemembered: "
            r0.<init>(r1)
            java.lang.String r1 = r14.f215950i
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "MicroMsg.ImageLoaderPainter"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            kotlinx.coroutines.q2 r0 = r14.f215956r
            r4 = 1
            if (r0 == 0) goto L1e
            kotlinx.coroutines.o2.a(r0, r3, r4, r3)
        L1e:
            fj0.a r0 = fj0.e.f229622b
            gj0.c r0 = r0.a(r1)
            ij0.f r5 = new ij0.f
            r5.<init>()
            r5.f270468b = r4
            ij0.i r5 = r5.a()
            r0.f247284c = r5
            java.lang.Object r5 = r0.e()
            android.graphics.Bitmap r5 = (android.graphics.Bitmap) r5
            if (r5 == 0) goto L70
            boolean r6 = r5.isRecycled()
            r4 = r4 ^ r6
            if (r4 == 0) goto L41
            goto L42
        L41:
            r5 = r3
        L42:
            if (r5 == 0) goto L70
            d2.a r4 = new d2.a
            a2.g0 r7 = a2.e.b(r5)
            r8 = 0
            r10 = 0
            r12 = 6
            r13 = 0
            r6 = r4
            r6.<init>(r7, r8, r10, r12, r13)
            j1.u2 r5 = r14.f215951m
            j1.p4 r5 = (j1.p4) r5
            r5.setValue(r4)
            j1.u2 r4 = r14.f215952n
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            j1.p4 r4 = (j1.p4) r4
            r4.setValue(r5)
            java.lang.String r4 = "get img from cache "
            java.lang.String r1 = r4.concat(r1)
            com.tencent.mm.sdk.platformtools.m2.j(r2, r1, r3)
            oh5.f0 r1 = oh5.f0.f319900a
            goto L71
        L70:
            r1 = r3
        L71:
            if (r1 != 0) goto L84
            kotlinx.coroutines.x0 r4 = r14.f215955q
            r5 = 0
            r6 = 0
            dt0.k r7 = new dt0.k
            r7.<init>(r0, r14, r3)
            r8 = 3
            r9 = 0
            kotlinx.coroutines.q2 r0 = kotlinx.coroutines.l.d(r4, r5, r6, r7, r8, r9)
            r14.f215956r = r0
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dt0.l.a():void");
    }

    @Override // d2.c
    public boolean b(float f16) {
        ((p4) this.f215953o).setValue(Float.valueOf(f16));
        return true;
    }

    @Override // j1.d4
    public void c() {
        d();
    }

    @Override // j1.d4
    public void d() {
        m2.j("MicroMsg.ImageLoaderPainter", "onForgotten: " + this.f215950i, null);
        q2 q2Var = this.f215956r;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f215956r = null;
        y0.e(this.f215955q, null, 1, null);
    }

    @Override // d2.c
    public boolean e(z zVar) {
        ((p4) this.f215954p).setValue(zVar);
        return true;
    }

    @Override // d2.c
    public long h() {
        d2.c cVar = (d2.c) ((p4) this.f215951m).getValue();
        return cVar != null ? cVar.h() : z1.k.f441026c;
    }

    @Override // d2.c
    public void i(c2.i iVar) {
        o.g(iVar, "<this>");
        d2.c cVar = (d2.c) ((p4) this.f215951m).getValue();
        if (cVar != null) {
            cVar.g(iVar, iVar.a(), ((Number) ((p4) this.f215953o).getValue()).floatValue(), (z) ((p4) this.f215954p).getValue());
        }
    }
}
