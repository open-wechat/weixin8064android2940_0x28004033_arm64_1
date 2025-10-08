package l2;

import androidx.compose.ui.platform.q4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.h2;

/* loaded from: classes12.dex */
public final class q0 extends y implements z, a0, i3.f {

    /* renamed from: f */
    public final q4 f295224f;

    /* renamed from: g */
    public final /* synthetic */ i3.f f295225g;

    /* renamed from: h */
    public l f295226h;

    /* renamed from: i */
    public final k1.i f295227i;

    /* renamed from: m */
    public final k1.i f295228m;

    /* renamed from: n */
    public l f295229n;

    /* renamed from: o */
    public long f295230o;

    /* renamed from: p */
    public kotlinx.coroutines.x0 f295231p;

    public q0(q4 viewConfiguration, i3.f density) {
        kotlin.jvm.internal.o.g(viewConfiguration, "viewConfiguration");
        kotlin.jvm.internal.o.g(density, "density");
        this.f295224f = viewConfiguration;
        this.f295225g = density;
        this.f295226h = x0.f295282a;
        this.f295227i = new k1.i(new o0[16], 0);
        this.f295228m = new k1.i(new o0[16], 0);
        this.f295230o = 0L;
        this.f295231p = h2.f293122d;
    }

    @Override // i3.f
    public long A(long j16) {
        return this.f295225g.A(j16);
    }

    @Override // i3.f
    public long D(float f16) {
        return this.f295225g.D(f16);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x002f A[Catch: all -> 0x0049, TryCatch #1 {all -> 0x0049, blocks: (B:46:0x000d, B:53:0x001a, B:55:0x0020, B:56:0x0023, B:59:0x002f, B:61:0x0035, B:62:0x0038), top: B:75:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(l2.l r5, l2.n r6) {
        /*
            r4 = this;
            k1.i r0 = r4.f295227i
            monitor-enter(r0)
            k1.i r1 = r4.f295228m     // Catch: java.lang.Throwable -> L50
            k1.i r2 = r4.f295227i     // Catch: java.lang.Throwable -> L50
            int r3 = r1.f285542f     // Catch: java.lang.Throwable -> L50
            r1.d(r3, r2)     // Catch: java.lang.Throwable -> L50
            monitor-exit(r0)
            int r0 = r6.ordinal()     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L2f
            r1 = 1
            if (r0 == r1) goto L1a
            r1 = 2
            if (r0 == r1) goto L2f
            goto L43
        L1a:
            k1.i r0 = r4.f295228m     // Catch: java.lang.Throwable -> L49
            int r2 = r0.f285542f     // Catch: java.lang.Throwable -> L49
            if (r2 <= 0) goto L43
            int r2 = r2 - r1
            java.lang.Object[] r0 = r0.f285540d     // Catch: java.lang.Throwable -> L49
        L23:
            r1 = r0[r2]     // Catch: java.lang.Throwable -> L49
            l2.o0 r1 = (l2.o0) r1     // Catch: java.lang.Throwable -> L49
            r1.e(r5, r6)     // Catch: java.lang.Throwable -> L49
            int r2 = r2 + (-1)
            if (r2 >= 0) goto L23
            goto L43
        L2f:
            k1.i r0 = r4.f295228m     // Catch: java.lang.Throwable -> L49
            int r1 = r0.f285542f     // Catch: java.lang.Throwable -> L49
            if (r1 <= 0) goto L43
            java.lang.Object[] r0 = r0.f285540d     // Catch: java.lang.Throwable -> L49
            r2 = 0
        L38:
            r3 = r0[r2]     // Catch: java.lang.Throwable -> L49
            l2.o0 r3 = (l2.o0) r3     // Catch: java.lang.Throwable -> L49
            r3.e(r5, r6)     // Catch: java.lang.Throwable -> L49
            int r2 = r2 + 1
            if (r2 < r1) goto L38
        L43:
            k1.i r5 = r4.f295228m
            r5.e()
            return
        L49:
            r5 = move-exception
            k1.i r6 = r4.f295228m
            r6.e()
            throw r5
        L50:
            r5 = move-exception
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: l2.q0.E(l2.l, l2.n):void");
    }

    @Override // i3.f
    public int J(float f16) {
        return this.f295225g.J(f16);
    }

    @Override // i3.f
    public float M(long j16) {
        return this.f295225g.M(j16);
    }

    @Override // l2.z
    public y O() {
        return this;
    }

    @Override // i3.f
    public float Q(float f16) {
        return this.f295225g.Q(f16);
    }

    @Override // l2.y
    public void b() {
        boolean z16;
        l lVar = this.f295229n;
        if (lVar == null) {
            return;
        }
        List list = lVar.f295200a;
        int size = list.size();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            z16 = true;
            if (i17 >= size) {
                break;
            }
            if (!(true ^ ((s) list.get(i17)).f295240d)) {
                z16 = false;
                break;
            }
            i17++;
        }
        if (z16) {
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        while (i16 < size2) {
            s sVar = (s) list.get(i16);
            long j16 = sVar.f295237a;
            long j17 = sVar.f295239c;
            long j18 = sVar.f295238b;
            boolean z17 = sVar.f295240d;
            arrayList.add(new s(j16, j18, j17, false, j18, j17, z17, z17, 1, z1.e.f441007b, null));
            i16++;
            list = list;
        }
        l lVar2 = new l(arrayList);
        this.f295226h = lVar2;
        E(lVar2, n.Initial);
        E(lVar2, n.Main);
        E(lVar2, n.Final);
        this.f295229n = null;
    }

    @Override // l2.y
    public void c(l pointerEvent, n pass, long j16) {
        kotlin.jvm.internal.o.g(pointerEvent, "pointerEvent");
        kotlin.jvm.internal.o.g(pass, "pass");
        this.f295230o = j16;
        if (pass == n.Initial) {
            this.f295226h = pointerEvent;
        }
        E(pointerEvent, pass);
        List list = pointerEvent.f295200a;
        int size = list.size();
        boolean z16 = false;
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = true;
                break;
            } else if (!m.b((s) list.get(i16))) {
                break;
            } else {
                i16++;
            }
        }
        if (!(!z16)) {
            pointerEvent = null;
        }
        this.f295229n = pointerEvent;
    }

    @Override // i3.f
    public long d(long j16) {
        return this.f295225g.d(j16);
    }

    @Override // i3.f
    public float getDensity() {
        return this.f295225g.getDensity();
    }

    @Override // i3.f
    public float getFontScale() {
        return this.f295225g.getFontScale();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // i3.f
    public float r(int i16) {
        return this.f295225g.r(i16);
    }

    @Override // i3.f
    public float s(float f16) {
        return this.f295225g.s(f16);
    }

    public Object v(di5.p pVar, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        o0 o0Var = new o0(this, rVar);
        synchronized (this.f295227i) {
            this.f295227i.b(o0Var);
            kotlin.jvm.internal.o.g(pVar, "<this>");
            th5.n nVar = new th5.n(uh5.f.b(uh5.f.a(pVar, o0Var, o0Var)), uh5.a.f373049d);
            Result.Companion companion = Result.INSTANCE;
            nVar.resumeWith(Result.m311constructorimpl(oh5.f0.f319900a));
        }
        rVar.l(new p0(o0Var));
        return rVar.i();
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }
}
