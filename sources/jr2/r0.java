package jr2;

import android.content.Context;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes14.dex */
public final class r0 extends y64.v {

    /* renamed from: h0, reason: collision with root package name */
    public static final Map f283210h0;

    /* renamed from: c0, reason: collision with root package name */
    public final String f283211c0;

    /* renamed from: d0, reason: collision with root package name */
    public final x0 f283212d0;

    /* renamed from: e0, reason: collision with root package name */
    public q2 f283213e0;

    /* renamed from: f0, reason: collision with root package name */
    public kr2.a f283214f0;

    /* renamed from: g0, reason: collision with root package name */
    public byte[] f283215g0;

    static {
        l0 l0Var = new l0(null);
        f283210h0 = new LinkedHashMap();
        l0Var.a(new kr2.c());
        l0Var.a(new kr2.h());
        l0Var.a(new kr2.j());
        l0Var.a(new kr2.k());
        l0Var.a(new kr2.f());
        l0Var.a(new kr2.e());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f283211c0 = "MicroMsg.Flutter.MMVoipStatusCdnTPPlayer@" + hashCode();
        this.f283212d0 = y0.a(p1.f293216c);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object T(jr2.r0 r7, kotlin.coroutines.Continuation r8) {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof jr2.n0
            if (r0 == 0) goto L16
            r0 = r8
            jr2.n0 r0 = (jr2.n0) r0
            int r1 = r0.f283198g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f283198g = r1
            goto L1b
        L16:
            jr2.n0 r0 = new jr2.n0
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.f283196e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283198g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r7 = r0.f283195d
            jr2.r0 r7 = (jr2.r0) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L60
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.throwOnFailure(r8)
            byte[] r8 = r7.f283215g0
            if (r8 == 0) goto L92
            java.lang.String r2 = r7.f283211c0
            java.lang.String r6 = "prepareLoader"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r6, r5)
            java.util.Map r2 = jr2.r0.f283210h0
            kr2.a r6 = r7.f283214f0
            java.util.LinkedHashMap r2 = (java.util.LinkedHashMap) r2
            java.lang.Object r2 = r2.get(r6)
            kr2.d r2 = (kr2.d) r2
            if (r2 == 0) goto L92
            r0.f283195d = r7
            r0.f283198g = r4
            java.lang.Object r8 = r2.a(r8, r0)
            if (r8 != r1) goto L60
            goto L93
        L60:
            dm.n r8 = (dm.n) r8
            if (r8 == 0) goto L92
            java.lang.String r0 = r7.f283211c0
            java.lang.String r1 = "prepareLoader parse finished"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            y64.h r0 = r7.f432463f
            if (r0 == 0) goto L71
            java.lang.String r5 = r0.f432426d
        L71:
            java.lang.String r0 = r8.field_mediaId
            boolean r0 = kotlin.jvm.internal.o.b(r5, r0)
            if (r0 != 0) goto L92
            y64.h r0 = new y64.h
            java.lang.String r1 = r8.field_mediaId
            java.lang.String r2 = "field_mediaId"
            kotlin.jvm.internal.o.f(r1, r2)
            java.lang.String r2 = r8.field_fullpath
            java.lang.String r4 = "field_fullpath"
            kotlin.jvm.internal.o.f(r2, r4)
            r0.<init>(r7, r1, r2)
            r7.f432463f = r0
            r8.T1 = r0
            r7.f432464g = r8
        L92:
            r1 = r3
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jr2.r0.T(jr2.r0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // y64.v
    public void L() {
        if (this.f283215g0 == null) {
            super.L();
            return;
        }
        boolean z16 = this.f432465h;
        String str = this.f283211c0;
        if (z16) {
            m2.j(str, "startCdnDownload() already start cdn " + w(), null);
            return;
        }
        y64.h hVar = this.f432463f;
        if (hVar != null) {
            if (hVar.f432429g) {
                m2.j(str, "local file or complete or fromExternResourceLoader", null);
                return;
            }
            m2.j(str, "startCdnDownload", null);
            s64.r rVarGa = ((na0.z) bv4.n0.c(na0.z.class)).ga();
            dm.n nVar = this.f432464g;
            String str2 = nVar != null ? nVar.field_mediaId : null;
            if (str2 == null) {
                str2 = "";
            }
            rVarGa.g(str2, new o0(this), new p0(this, hVar));
            this.f432465h = true;
        }
    }

    @Override // y64.v, y64.b
    public void a(di5.a finish) {
        kotlin.jvm.internal.o.g(finish, "finish");
        if (this.f283215g0 == null) {
            super.a(finish);
            return;
        }
        boolean z16 = this.f432465h;
        String str = this.f283211c0;
        if (!z16) {
            m2.j(str, "stopCdnDownload() not start cdn " + w(), null);
            finish.invoke();
            return;
        }
        m2.j(str, "stopCdnDownload", null);
        s64.r rVarGa = ((na0.z) bv4.n0.c(na0.z.class)).ga();
        dm.n nVar = this.f432464g;
        String str2 = nVar != null ? nVar.field_mediaId : null;
        if (str2 == null) {
            str2 = "";
        }
        rVarGa.j(str2, new q0(this, finish));
        this.f432465h = false;
        y64.h hVar = this.f432463f;
        if (hVar != null) {
            hVar.f432430h = false;
        }
    }

    @Override // y64.v, y64.b
    public void c(boolean z16, boolean z17) {
        b74.r rVar;
        y64.c cVar;
        if (this.f283215g0 == null) {
            super.c(z16, z17);
            return;
        }
        Q();
        if (u() && s()) {
            y64.c cVar2 = this.f432460c;
            if (cVar2 != null) {
                ((y64.f0) cVar2).pause();
            }
            if (z16 && (cVar = this.f432460c) != null) {
                ((y64.f0) cVar).pauseDownload();
            }
            dm.n nVar = this.f432464g;
            boolean z18 = nVar instanceof q64.b;
            if (z18) {
                b74.r rVar2 = this.f432471n;
                if (rVar2 != null) {
                    q64.b bVar = z18 ? (q64.b) nVar : null;
                    ((fn2.m0) rVar2).s(new b74.l(bVar != null ? bVar.U1 : 0L, SystemClock.uptimeMillis(), null));
                }
                if (z17 && (rVar = this.f432471n) != null) {
                    dm.n nVar2 = this.f432464g;
                    q64.b bVar2 = nVar2 instanceof q64.b ? (q64.b) nVar2 : null;
                    long j16 = bVar2 != null ? bVar2.U1 : 0L;
                    SystemClock.uptimeMillis();
                    fn2.d0 d0Var = (fn2.d0) ((fn2.m0) rVar).f232146d.get(Long.valueOf(j16));
                    if (d0Var != null) {
                        d0Var.f232022q0 = 1;
                    }
                }
            }
        }
        if (z16) {
            y64.b.i(this, null, 1, null);
        }
    }

    @Override // y64.v, y64.b
    public void d(String str) {
        m2.j(this.f283211c0, "prepare mediaProto:" + this.f283215g0 + ", prepareJob:" + this.f283213e0, null);
        if (this.f283215g0 == null) {
            super.d(str);
        } else if (this.f283213e0 == null) {
            this.f283213e0 = kotlinx.coroutines.l.d(this.f283212d0, null, null, new m0(this, null), 3, null);
        }
    }

    @Override // y64.v
    public dm.n n() {
        dm.n nVar = this.f432464g;
        return nVar == null ? super.n() : nVar;
    }

    @Override // y64.v, y64.b
    public void recycle() {
        y0.e(this.f283212d0, null, 1, null);
        super.recycle();
    }

    @Override // y64.v, y64.b
    public void stop() {
        q2 q2Var;
        q2 q2Var2 = this.f283213e0;
        boolean z16 = false;
        if (q2Var2 != null && q2Var2.a()) {
            z16 = true;
        }
        if (z16 && (q2Var = this.f283213e0) != null) {
            o2.a(q2Var, null, 1, null);
        }
        y64.b.i(this, null, 1, null);
        super.stop();
    }
}
