package com.tencent.mapsdk.internal;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.SystemClock;
import com.tencent.map.lib.models.GeoPoint;
import com.tencent.mapsdk.core.utils.log.LogUtil;
import com.tencent.mapsdk.internal.aa;
import com.tencent.mapsdk.internal.tk.AnonymousClass3;
import com.tencent.mapsdk.internal.v;
import com.tencent.tencentmap.mapsdk.maps.MapParamConstants;
import com.tencent.tencentmap.mapsdk.maps.model.GeometryConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes11.dex */
public final class ad implements fq, it, jp, op, pa {
    private static final int P = 20;
    private static final int Q = 0;
    private static final int R = 1;
    private static final int S = 2;
    private static final int T = 3;
    private static final int U = 4;

    /* renamed from: a */
    public static final int f30238a = 12;

    /* renamed from: b */
    public static final int f30239b = 11;

    /* renamed from: c */
    public static final int f30240c = 10;

    /* renamed from: d */
    public static final int f30241d = 18;

    /* renamed from: e */
    public static final int f30242e = 13;

    /* renamed from: f */
    public static final int f30243f = 15;

    /* renamed from: g */
    public static final int f30244g = 15;

    /* renamed from: h */
    public static final int f30245h = 17;

    /* renamed from: i */
    public static final int f30246i = 18;

    /* renamed from: j */
    public static final int f30247j = 16;

    /* renamed from: k */
    public static final int f30248k = 18;

    /* renamed from: l */
    public static final int f30249l = 12;

    /* renamed from: m */
    public static int f30250m = 116307503;

    /* renamed from: n */
    public static int f30251n = 39984186;
    public v A;
    public ey B;
    public Rect C;
    public boolean N;
    private List<ph> V;
    private List<fm> W;
    private List<fq> X;
    private final List<fr> Y;
    private List<fo> Z;

    /* renamed from: ab */
    private Rect f30254ab;

    /* renamed from: ac */
    private Runnable f30255ac;

    /* renamed from: o */
    public aa f30256o;

    /* renamed from: p */
    public qj f30257p;

    /* renamed from: q */
    public List<fj> f30258q;

    /* renamed from: r */
    public List<fe> f30259r;

    /* renamed from: s */
    public List<fg> f30260s;

    /* renamed from: u */
    public List<fl> f30262u;

    /* renamed from: v */
    public List<ba> f30263v;

    /* renamed from: x */
    public List<fk> f30265x;

    /* renamed from: y */
    public az f30266y;

    /* renamed from: z */
    public bd f30267z;

    /* renamed from: t */
    public final byte[] f30261t = new byte[0];

    /* renamed from: w */
    public final byte[] f30264w = new byte[0];

    /* renamed from: aa */
    private Stack<v> f30253aa = new Stack<>();
    public a D = null;
    public float E = 0.5f;
    public float F = 0.5f;
    public boolean G = false;
    public int H = 0;
    public int I = 0;

    /* renamed from: J */
    public int f30252J = 0;
    public int K = 0;
    public boolean L = false;
    public boolean M = false;

    /* renamed from: com.tencent.mapsdk.internal.ad$1 */
    public class AnonymousClass1 implements ph {

        /* renamed from: a */
        final /* synthetic */ boolean f30268a;

        public AnonymousClass1(boolean z16) {
            this.f30268a = z16;
        }

        @Override // com.tencent.mapsdk.internal.ph
        public final void a() {
            PointF pointFA = ad.this.a();
            ad.this.a(pointFA.x, pointFA.y, this.f30268a);
            ad.this.b(this);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$2 */
    public class AnonymousClass2 extends jm {

        /* renamed from: a */
        final /* synthetic */ long f30270a;

        /* renamed from: b */
        final /* synthetic */ float f30271b;

        /* renamed from: c */
        final /* synthetic */ float f30272c;

        /* renamed from: d */
        final /* synthetic */ double f30273d;

        /* renamed from: e */
        final /* synthetic */ double f30274e;

        /* renamed from: f */
        final /* synthetic */ double f30275f;

        /* renamed from: g */
        final /* synthetic */ double f30276g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(double[] dArr, boolean z16, long j16, float f16, float f17, double d16, double d17, double d18, double d19) {
            super(102, dArr, z16);
            j = j16;
            f = f16;
            f = f17;
            d = d16;
            d = d17;
            d = d18;
            d = d19;
        }

        @Override // com.tencent.mapsdk.internal.jm
        public final boolean a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
            double dA = jj.a(jElapsedRealtime, f);
            double dA2 = jj.a(jElapsedRealtime, f);
            double[] dArr = this.A;
            dArr[2] = dArr[2] + Math.abs(dA);
            double[] dArr2 = this.A;
            dArr2[3] = dArr2[3] + Math.abs(dA2);
            boolean z16 = this.A[2] >= Math.abs(d);
            boolean z17 = this.A[3] >= Math.abs(d);
            if (z16) {
                this.A[0] = d - ad.this.h();
            } else {
                this.A[0] = dA;
            }
            if (z17) {
                this.A[1] = d - ad.this.i();
            } else {
                this.A[1] = dA2;
            }
            return z16 && z17;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$3 */
    public class AnonymousClass3 extends jm {

        /* renamed from: a */
        final /* synthetic */ long f30278a;

        /* renamed from: b */
        final /* synthetic */ float f30279b;

        /* renamed from: c */
        final /* synthetic */ float f30280c;

        /* renamed from: d */
        final /* synthetic */ double f30281d;

        /* renamed from: e */
        final /* synthetic */ double f30282e;

        /* renamed from: f */
        final /* synthetic */ double f30283f = 0.0d;

        /* renamed from: g */
        final /* synthetic */ double f30284g = 0.0d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(double[] dArr, boolean z16, long j16, float f16, float f17, double d16, double d17) {
            super(102, dArr, z16);
            this.f30278a = j16;
            this.f30279b = f16;
            this.f30280c = f17;
            this.f30281d = d16;
            this.f30282e = d17;
        }

        @Override // com.tencent.mapsdk.internal.jm
        public final boolean a() {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f30278a;
            double dA = jj.a(jElapsedRealtime, this.f30279b);
            double dA2 = jj.a(jElapsedRealtime, this.f30280c);
            double[] dArr = this.A;
            dArr[2] = dArr[2] + Math.abs(dA);
            double[] dArr2 = this.A;
            dArr2[3] = dArr2[3] + Math.abs(dA2);
            boolean z16 = this.A[2] >= Math.abs(this.f30281d);
            boolean z17 = this.A[3] >= Math.abs(this.f30282e);
            if (z16) {
                this.A[0] = this.f30283f - ad.this.h();
            } else {
                this.A[0] = dA;
            }
            if (z17) {
                this.A[1] = this.f30284g - ad.this.i();
            } else {
                this.A[1] = dA2;
            }
            return z16 && z17;
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ad.this.a(0.0d, 0.0d, false);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$5 */
    public class AnonymousClass5 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ double f30287a;

        public AnonymousClass5(double d16) {
            this.f30287a = d16;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ad.this.a((360.0d - this.f30287a) % 360.0d, MapParamConstants.MAX_SKEW_ANGLE, false);
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$6 */
    public class AnonymousClass6 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ iv f30289a;

        public AnonymousClass6(iv ivVar) {
            this.f30289a = ivVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
        }
    }

    /* renamed from: com.tencent.mapsdk.internal.ad$7 */
    public class AnonymousClass7 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ GeoPoint f30291a;

        /* renamed from: b */
        final /* synthetic */ float f30292b;

        /* renamed from: c */
        final /* synthetic */ Runnable f30293c;

        public AnonymousClass7(GeoPoint geoPoint, float f16, Runnable runnable) {
            this.f30291a = geoPoint;
            this.f30292b = f16;
            this.f30293c = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ad.this.b(this.f30291a, this.f30292b, this.f30293c);
        }
    }

    public interface a {
        void a(jm jmVar);
    }

    public ad(bd bdVar) {
        this.f30267z = bdVar;
        this.f30266y = (az) bdVar.d();
        this.A = bdVar.h();
        this.B = bdVar.f();
        this.C = bdVar.j();
        aa aaVar = new aa(this);
        this.f30256o = aaVar;
        aaVar.f30199i = this;
        a(aaVar);
        this.W = new CopyOnWriteArrayList();
        this.f30262u = new CopyOnWriteArrayList();
        this.f30258q = new CopyOnWriteArrayList();
        this.f30259r = new CopyOnWriteArrayList();
        this.V = new CopyOnWriteArrayList();
        this.Y = new CopyOnWriteArrayList();
        this.f30265x = new CopyOnWriteArrayList();
        this.Z = new CopyOnWriteArrayList();
        this.X = new CopyOnWriteArrayList();
        a(eq.f30815a);
    }

    private void A() {
        aa aaVar = this.f30256o;
        if (aaVar != null) {
            aaVar.a();
        }
    }

    private void B() {
        aa.a aVar;
        aa aaVar = this.f30256o;
        if (aaVar == null || (aVar = aaVar.f30194d) == null) {
            return;
        }
        aVar.destroy();
    }

    private aa C() {
        return this.f30256o;
    }

    private void D() {
        for (fk fkVar : this.f30265x) {
        }
    }

    private void E() {
        LogUtil.b("skew notifySkew");
        for (fo foVar : this.Z) {
        }
    }

    private void F() {
        GeoPoint geoPoint = new GeoPoint(f30251n, f30250m);
        v vVar = this.A;
        Rect rectJ = this.f30267z.j();
        int latitudeE6 = geoPoint.getLatitudeE6();
        int longitudeE6 = geoPoint.getLongitudeE6();
        vVar.f33837n = rectJ;
        vVar.f33826c = GeometryConstants.BOUNDARY_WORLD;
        vVar.c(13);
        vVar.a(0);
        vVar.a(latitudeE6, longitudeE6, false);
        this.f30267z.i().b(this.G);
    }

    private float G() {
        return this.A.f33825b.f33859l;
    }

    private int H() {
        return this.A.f33825b.f33860m;
    }

    private GeoPoint I() {
        return this.A.f33836m;
    }

    private float J() {
        return this.A.f33825b.a();
    }

    private void K() {
        this.A.a(0.0f);
        this.A.b(0.0f);
        D();
        E();
        c();
    }

    private void L() {
        o();
        a(h(), MapParamConstants.MAX_SKEW_ANGLE, true);
    }

    private void M() {
        o();
        a(h(), MapParamConstants.MAX_SKEW_ANGLE, true);
    }

    private boolean N() {
        qj qjVar = this.f30257p;
        if (qjVar == null) {
            return false;
        }
        boolean z16 = qjVar.f32393c;
        qjVar.f32393c = false;
        return z16;
    }

    private void O() {
        o();
        j();
    }

    private void P() {
        o();
        this.f30256o.e();
        a(0.0d, 0.0d);
    }

    private void Q() {
        o();
        this.f30256o.e();
        a(h(), MapParamConstants.MAX_SKEW_ANGLE);
    }

    private boolean R() {
        boolean z16;
        loop0: while (true) {
            for (v.a aVar : this.A.f33843t) {
                z16 = z16 && !aVar.b();
            }
        }
        if (z16) {
            v.b bVar = this.A.f33825b;
            if (bVar.f33860m > bVar.f33857j) {
                return true;
            }
        }
        return false;
    }

    private void S() {
        b(0);
    }

    private void T() {
        for (fj fjVar : this.f30258q) {
        }
        c();
    }

    private void U() {
        for (fe feVar : this.f30259r) {
        }
        T();
    }

    private void V() {
        for (fq fqVar : this.X) {
            if (fqVar != null) {
                try {
                    fqVar.u();
                } catch (Exception unused) {
                }
            }
        }
    }

    private Rect W() {
        GeoPoint geoPointS = s();
        GeoPoint geoPointT = t();
        return new Rect(geoPointS.getLongitudeE6(), geoPointS.getLatitudeE6(), geoPointT.getLongitudeE6(), geoPointT.getLatitudeE6());
    }

    private void X() {
        this.f30256o.e();
    }

    private boolean Y() {
        return this.f30256o.f();
    }

    private boolean Z() {
        return this.f30256o.g();
    }

    private v aa() {
        return this.A;
    }

    private void j(double d16) {
        a((360.0d - d16) % 360.0d, i(), true);
    }

    private void k(double d16) {
        this.f30256o.e();
        b(new jm(100, new double[]{d16}));
    }

    private void l(double d16) {
        a((360.0d - d16) % 360.0d, MapParamConstants.MAX_SKEW_ANGLE, true);
    }

    private static double m(double d16) {
        double d17 = d16 % 360.0d;
        return d17 > 180.0d ? d17 - 360.0d : d17 < -180.0d ? d17 + 360.0d : d17;
    }

    private void v() {
        this.N = true;
    }

    private boolean w() {
        return this.N;
    }

    private boolean x() {
        Rect rect = this.C;
        return rect != null && rect.width() > 0 && this.C.height() > 0;
    }

    private aa y() {
        aa aaVar = this.f30256o;
        aa.a aVar = aaVar.f30194d;
        if (aVar != null) {
            aVar.destroy();
        }
        aa.a aVar2 = new aa.a(aaVar);
        aaVar.f30194d = aVar2;
        aVar2.start();
        return this.f30256o;
    }

    private void z() {
        aa aaVar = this.f30256o;
        if (aaVar != null) {
            aaVar.b();
        }
    }

    public final Rect b() {
        return new Rect(this.H, this.I, this.f30252J, this.K);
    }

    public final void c() {
        List<ba> list = this.f30263v;
        if (list == null) {
            return;
        }
        for (ba baVar : list) {
            if (baVar != null) {
                try {
                    baVar.a(this.A);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // com.tencent.mapsdk.internal.op
    public final void d() {
    }

    public final void e() {
        try {
            v vVar = (v) this.A.clone();
            LogUtil.b("mapParam stack saveMapParam:" + vVar.toString());
            this.f30253aa.push(vVar);
        } catch (CloneNotSupportedException unused) {
        }
    }

    public final void f() {
        try {
            v vVarPop = this.f30253aa.pop();
            v.b bVar = vVarPop.f33825b;
            int i16 = bVar.f33860m;
            v.b bVar2 = this.A.f33825b;
            if (i16 != bVar2.f33860m) {
                c(gf.f31015c);
            } else if (bVar.f33859l != bVar2.f33859l) {
                c(gf.f31014b);
            }
            if (vVarPop.f33839p.s() != this.A.f33839p.s()) {
                vVarPop.f33839p.s();
                D();
            }
            if (vVarPop.f33839p.r() != this.A.f33839p.r()) {
                vVarPop.f33839p.r();
                E();
            }
            v vVar = this.A;
            vVar.f33824a = vVarPop.f33824a;
            v.b bVar3 = vVar.f33825b;
            v.b bVar4 = vVarPop.f33825b;
            bVar3.f33855h = bVar4.f33855h;
            bVar3.f33856i = bVar4.f33856i;
            bVar3.f33857j = bVar4.f33857j;
            bVar3.f33858k = bVar4.f33858k;
            bVar3.f33859l = bVar4.f33859l;
            bVar3.f33860m = bVar4.f33860m;
            vVar.f33826c.set(vVarPop.f33826c);
            vVar.f33827d = vVarPop.f33827d;
            vVar.f33828e = vVarPop.f33828e;
            vVar.f33829f = vVarPop.f33829f;
            vVar.f33830g = vVarPop.f33830g;
            vVar.f33831h = vVarPop.f33831h;
            vVar.f33832i = vVarPop.f33832i;
            vVar.f33833j = vVarPop.f33833j;
            vVar.f33834k = vVarPop.f33834k;
            vVar.f33835l = vVarPop.f33835l;
            vVar.f33836m.setGeoPoint(vVarPop.f33836m);
            fu fuVar = vVar.f33840q;
            fu fuVar2 = vVarPop.f33840q;
            fuVar.a(fuVar2.f30905a, fuVar2.f30906b);
            vVar.f33837n = vVarPop.f33837n;
            c();
        } catch (Exception unused) {
        }
    }

    public final v g() {
        try {
            return (v) this.A.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final float h() {
        return this.A.f33839p.s();
    }

    public final float i() {
        return this.A.f33839p.r();
    }

    public final void n() {
        b(this.f30254ab);
        for (ph phVar : this.V) {
            if (phVar != null) {
                try {
                    phVar.a();
                } catch (Exception unused) {
                }
            }
        }
    }

    public final void o() {
        if (this.f30260s == null) {
            return;
        }
        k();
        for (fg fgVar : this.f30260s) {
        }
    }

    public final void p() {
        for (fl flVar : this.f30262u) {
        }
    }

    public final Rect q() {
        fu fuVar = new fu(this.f30267z.j().width(), this.f30267z.j().height());
        GeoPoint geoPointA = this.B.a(fuVar);
        fuVar.a(0.0d, this.f30267z.j().height());
        GeoPoint geoPointA2 = this.B.a(fuVar);
        fuVar.a(this.f30267z.j().width(), 0.0d);
        GeoPoint geoPointA3 = this.B.a(fuVar);
        fuVar.a(0.0d, 0.0d);
        GeoPoint geoPointA4 = this.B.a(fuVar);
        return new Rect(Math.min(Math.min(Math.min(geoPointA4.getLongitudeE6(), geoPointA.getLongitudeE6()), geoPointA2.getLongitudeE6()), geoPointA3.getLongitudeE6()), Math.min(Math.min(Math.min(geoPointA4.getLatitudeE6(), geoPointA.getLatitudeE6()), geoPointA2.getLatitudeE6()), geoPointA3.getLatitudeE6()), Math.max(Math.max(Math.max(geoPointA4.getLongitudeE6(), geoPointA.getLongitudeE6()), geoPointA2.getLongitudeE6()), geoPointA3.getLongitudeE6()), Math.max(Math.max(Math.max(geoPointA4.getLatitudeE6(), geoPointA.getLatitudeE6()), geoPointA2.getLatitudeE6()), geoPointA3.getLatitudeE6()));
    }

    public final Rect r() {
        if (this.B == null) {
            return null;
        }
        fu fuVar = new fu(this.H, this.I);
        GeoPoint geoPointA = this.B.a(fuVar);
        fuVar.a(this.f30267z.j().width() - this.f30252J, this.f30267z.j().height() - this.K);
        GeoPoint geoPointA2 = this.B.a(fuVar);
        return new Rect(Math.min(geoPointA.getLongitudeE6(), geoPointA2.getLongitudeE6()), Math.min(geoPointA.getLatitudeE6(), geoPointA2.getLatitudeE6()), Math.max(geoPointA.getLongitudeE6(), geoPointA2.getLongitudeE6()), Math.max(geoPointA.getLatitudeE6(), geoPointA2.getLatitudeE6()));
    }

    public final GeoPoint s() {
        return this.B.a(new fu(0.0d, 0.0d));
    }

    public final GeoPoint t() {
        return this.B.a(new fu(this.f30267z.j().width(), this.f30267z.j().height()));
    }

    @Override // com.tencent.mapsdk.internal.fq
    public final void u() {
        for (fq fqVar : this.X) {
            if (fqVar != null) {
                try {
                    fqVar.u();
                } catch (Exception unused) {
                }
            }
        }
    }

    private void b(ba baVar) {
        if (this.f30263v == null) {
            return;
        }
        synchronized (this.f30264w) {
            this.f30263v.remove(baVar);
        }
    }

    private void d(double d16) {
        if (d16 == 0.0d) {
            return;
        }
        v vVar = this.A;
        vVar.b(vVar.f33839p.r() + ((float) d16));
        c();
        E();
    }

    private void g(double d16) {
        a((float) d16);
    }

    public final void j() {
        this.f30256o.e();
        a(0.0d, 0.0d, true);
    }

    public final boolean l() {
        boolean z16;
        loop0: while (true) {
            for (v.a aVar : this.A.f33843t) {
                z16 = z16 && !aVar.a();
            }
        }
        if (z16) {
            v.b bVar = this.A.f33825b;
            if (bVar.f33860m < bVar.f33858k) {
                return true;
            }
        }
        return false;
    }

    public final int m() {
        v vVar = this.A;
        tk tkVar = vVar.f33839p;
        return tkVar == null ? vVar.f33824a : tkVar.u();
    }

    private void h(double d16) {
        this.f30256o.e();
        b(new jm(102, new double[]{0.0d, d16}));
    }

    private void i(double d16) {
        this.f30256o.e();
        b(new jm(102, new double[]{d16, 0.0d}));
    }

    public final boolean k() {
        return ((double) Math.abs(i())) > 1.0E-6d || Math.abs(h()) > 1.0f;
    }

    private int a(int i16, int i17, int i18, int i19, boolean z16) {
        this.H = i16;
        this.I = i17;
        this.f30252J = i18;
        this.K = i19;
        Rect rect = this.C;
        if (rect != null && rect.width() > 0 && this.C.height() > 0) {
            if (i16 + i18 > this.C.width() || i17 + i19 > this.C.height()) {
                return -1;
            }
            PointF pointFA = a();
            a(pointFA.x, pointFA.y, z16);
            return 0;
        }
        a(new AnonymousClass1(z16));
        bd bdVar = this.f30267z;
        if (!(bdVar instanceof ne)) {
            return -2;
        }
        Context context = ((ne) bdVar).getContext();
        return (i16 + i18 > hs.b(context) || i17 + i19 > hs.c(context)) ? -1 : 0;
    }

    private void c(boolean z16) {
        this.G = z16;
        this.f30267z.i().b(this.G);
    }

    private void e(double d16) {
        if (d16 == 0.0d) {
            return;
        }
        v vVar = this.A;
        vVar.a(vVar.f33839p.s() + ((float) d16));
        c();
        D();
    }

    private void b(fk fkVar) {
        synchronized (this.f30265x) {
            this.f30265x.remove(fkVar);
        }
    }

    private void c(float f16) {
        a(f16);
    }

    private void c(double d16, double d17) {
        aa aaVar = this.f30256o;
        synchronized (aaVar.f30193c) {
            while (!aaVar.f30192b.isEmpty()) {
                ArrayList<jm> arrayList = aaVar.f30192b;
                if (arrayList.get(arrayList.size() - 1).f31478z != 3) {
                    break;
                }
                ArrayList<jm> arrayList2 = aaVar.f30192b;
                double[] dArr = arrayList2.remove(arrayList2.size() - 1).A;
                d16 += dArr[0];
                d17 += dArr[1];
            }
            aaVar.a(new jm(3, new double[]{d16, d17}));
        }
    }

    private void d(jm jmVar) {
        bu buVar;
        int i16 = jmVar.f31478z;
        if (i16 == 2) {
            az azVar = this.f30266y;
            if (azVar == null || azVar.getMapRenderView() == null || (buVar = this.f30266y.getMapRenderView().get()) == null) {
                return;
            }
            buVar.d();
            return;
        }
        if (i16 == 3) {
            double[] dArr = jmVar.A;
            b(dArr[0], dArr[1]);
            return;
        }
        if (i16 == 4) {
            double[] dArr2 = jmVar.A;
            a((int) dArr2[0], (int) dArr2[1], dArr2.length > 2 ? (int) dArr2[2] : 1);
            return;
        }
        if (i16 == 6) {
            Runnable runnable = jmVar.E;
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        if (i16 == 120) {
            a((float) jmVar.A[0]);
            double[] dArr3 = jmVar.A;
            a((int) dArr3[1], (int) dArr3[2], 1);
            return;
        }
        if (i16 != 10000) {
            switch (i16) {
                case 100:
                    f(jmVar.A[0]);
                    break;
                case 101:
                    double[] dArr4 = jmVar.A;
                    if (dArr4[5] == 1.0d) {
                        b(dArr4[3] - dArr4[1], dArr4[4] - dArr4[2]);
                        f(jmVar.A[0]);
                        break;
                    } else {
                        int iWidth = this.f30267z.j().width();
                        int iHeight = this.f30267z.j().height();
                        int i17 = iWidth / 2;
                        int i18 = iHeight / 2;
                        v.d dVar = this.A.f33841r;
                        if (dVar != null) {
                            i17 = (int) (i17 + (dVar.f33864a * iWidth));
                            i18 = (int) (i18 + (dVar.f33865b * iHeight));
                        }
                        double d16 = i17;
                        double[] dArr5 = jmVar.A;
                        double d17 = d16 - dArr5[1];
                        double d18 = i18;
                        double d19 = d18 - dArr5[2];
                        double d26 = dArr5[3] - d16;
                        double d27 = dArr5[4] - d18;
                        b(d17, d19);
                        f(jmVar.A[0]);
                        b(d26, d27);
                        break;
                    }
                case 102:
                    e(jmVar.A[0]);
                    d(jmVar.A[1]);
                    break;
                case 103:
                    double[] dArr6 = jmVar.A;
                    b(dArr6[3] - dArr6[1], dArr6[4] - dArr6[2]);
                    e(jmVar.A[0]);
                    break;
                case 104:
                    this.A.a(0.0f);
                    this.A.b(0.0f);
                    D();
                    E();
                    c();
                    break;
                default:
                    switch (i16) {
                        case 108:
                            a((float) jmVar.A[0]);
                            break;
                        case 109:
                            b(jmVar.A[0]);
                            break;
                        case 110:
                            a(jmVar.A[0]);
                            break;
                    }
            }
            return;
        }
        a aVar = this.D;
        if (aVar != null) {
            aVar.a(jmVar);
        }
    }

    private void e(int i16) {
        a(i16, (Runnable) new AnonymousClass4());
    }

    public final void b(fo foVar) {
        synchronized (this.Z) {
            LogUtil.b("skew addSkewListener");
            this.Z.remove(foVar);
        }
    }

    private void e(boolean z16) {
        this.L = z16;
    }

    private void b(int i16, int i17) {
        a(i16, i17, 1);
    }

    private void b(float f16) {
        b(f16);
    }

    private void b(double d16, double d17) {
        this.f30267z.i().b((float) d16, (float) d17);
        U();
        c();
    }

    public final PointF a() {
        int iWidth;
        int iHeight;
        Rect rect = this.C;
        if (rect != null) {
            iWidth = rect.width();
            iHeight = this.C.height();
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        int i16 = this.H;
        int i17 = i16 + (((iWidth - i16) - this.f30252J) / 2);
        int i18 = this.I;
        int i19 = i18 + (((iHeight - i18) - this.K) / 2);
        if (iWidth != 0 && iHeight != 0) {
            return new PointF((i17 * 1.0f) / iWidth, (i19 * 1.0f) / iHeight);
        }
        return new PointF(0.5f, 0.5f);
    }

    public final void c(double d16) {
        this.f30256o.e();
        b(new jm(108, new double[]{d16}));
    }

    private void c(Runnable runnable) {
        if (l()) {
            this.f30267z.i().c(this.f30267z.j().width() / 2.0f, this.f30267z.j().height() / 2.0f);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void b(double d16) {
        if (li.a(d16 - this.A.f33839p.s()) == 0.0d) {
            return;
        }
        this.A.a((float) d16);
        c();
        D();
    }

    public final void a(ba baVar) {
        if (baVar == null) {
            return;
        }
        if (this.f30263v == null) {
            this.f30263v = new CopyOnWriteArrayList();
        }
        synchronized (this.f30264w) {
            if (!this.f30263v.contains(baVar)) {
                this.f30263v.add(baVar);
            }
        }
    }

    public final void c(int i16) {
        if (i16 == gf.f31013a) {
            return;
        }
        for (fm fmVar : this.W) {
            if (fmVar != null) {
                fmVar.b(i16);
            }
        }
        c();
    }

    private void b(float f16, float f17, Runnable runnable) {
        if (l()) {
            Rect rect = this.A.f33837n;
            int iHeight = rect.height();
            float fT = this.f30267z.i().t();
            if (f17 >= rect.top && f17 < (r0 + iHeight) - fT) {
                f17 = (r0 + iHeight) - fT;
            }
            this.f30267z.i().c(f16, f17);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    private void c(GeoPoint geoPoint) {
        a(geoPoint, (Runnable) null);
    }

    public final void c(Rect rect, Rect rect2) {
        if (rect == null) {
            return;
        }
        if (rect.height() > 0 || rect.width() > 0) {
            a(rect, rect2, false);
        }
        U();
    }

    public final void a(Rect rect) {
        if (x()) {
            float fA = a(rect, this.C);
            this.A.a(rect);
            this.A.e(fA);
        }
    }

    @Override // com.tencent.mapsdk.internal.jp
    public final void c(jm jmVar) {
        if (jmVar != null) {
            d(jmVar);
        }
    }

    private void b(boolean z16, Runnable runnable) {
        double dM = m(0.0d - h());
        double dI = 0.0d - i();
        if (dM == 0.0d && dI == 0.0d) {
            if (runnable != null) {
                jm jmVar = new jm(runnable);
                jmVar.D = true;
                jmVar.B = 0L;
                b(jmVar);
                return;
            }
            return;
        }
        LogUtil.b("postRotateAndSkew distance:" + dM + "," + dI);
        b(new AnonymousClass3(new double[]{0.0d, 0.0d, 0.0d, 0.0d}, z16 ^ true, SystemClock.elapsedRealtime(), (float) (dM * 0.10000000149011612d), (float) (0.10000000149011612d * dI), dM, dI));
        if (runnable != null) {
            jm jmVar2 = new jm(runnable);
            jmVar2.D = true;
            jmVar2.B = 0L;
            b(jmVar2);
        }
    }

    private float c(GeoPoint geoPoint, GeoPoint geoPoint2) {
        int iWidth;
        int iHeight;
        Rect rect = this.C;
        if (rect != null) {
            iWidth = rect.width();
            iHeight = this.C.height();
        } else {
            iWidth = 0;
            iHeight = 0;
        }
        if (iWidth == 0 || iHeight == 0 || geoPoint == null || geoPoint2 == null) {
            return 1.0f;
        }
        fu fuVarA = a(geoPoint);
        fu fuVarA2 = a(geoPoint2);
        double dAbs = fuVarA2.f30905a - fuVarA.f30905a;
        if (dAbs < 0.0d) {
            dAbs = Math.abs(dAbs);
        }
        double dAbs2 = fuVarA2.f30906b - fuVarA.f30906b;
        if (dAbs2 < 0.0d) {
            dAbs2 = Math.abs(dAbs2);
        }
        double d16 = dAbs * 1.0d;
        double d17 = dAbs2 * 1.0d;
        int i16 = (iWidth - this.H) - this.f30252J;
        int i17 = (iHeight - this.I) - this.K;
        if (i16 <= 0) {
            i16 = 1;
        }
        if (i17 <= 0) {
            i17 = 1;
        }
        float fMax = (float) (20.0d - Math.max(Math.log(d16 / i16) / Math.log(2.0d), Math.log(d17 / i17) / Math.log(2.0d)));
        return this.A != null ? v.b.a((int) fMax) : fMax;
    }

    private void a(fk fkVar) {
        if (fkVar == null) {
            return;
        }
        synchronized (this.f30265x) {
            if (!this.f30265x.contains(fkVar)) {
                this.f30265x.add(fkVar);
            }
        }
    }

    public final void a(fo foVar) {
        if (foVar == null) {
            return;
        }
        synchronized (this.Z) {
            LogUtil.b("skew addSkewListener");
            if (!this.Z.contains(foVar)) {
                this.Z.add(foVar);
            }
        }
    }

    private void a(qm qmVar) {
        if (this.f30257p == null) {
            this.f30257p = this.f30266y.N();
        }
        qj qjVar = this.f30257p;
        qjVar.f32392b = qmVar;
        boolean zA = qmVar.a();
        az azVar = qjVar.f32394d;
        if (azVar != null) {
            if (zA) {
                azVar.b(qjVar);
            } else {
                azVar.a(qjVar);
            }
        }
    }

    private void f(double d16) {
        a(this.A.f33825b.f33859l * ((float) d16));
    }

    public final void b(int i16) {
        if (this.A.a(i16)) {
            for (fr frVar : this.Y) {
                if (frVar != null) {
                    try {
                        frVar.i(i16);
                    } catch (Exception unused) {
                    }
                }
            }
            c();
        }
    }

    private void c(GeoPoint geoPoint, float f16, Runnable runnable) {
        int i16;
        if (geoPoint == null) {
            return;
        }
        this.f30256o.e();
        double d16 = this.A.f33825b.f33859l;
        double d17 = f16;
        double d18 = d17 / d16;
        if (d18 > 1.0d) {
            i16 = (int) (d18 / 0.5d);
        } else {
            if (d18 >= 1.0d) {
                b(geoPoint, runnable);
                return;
            }
            i16 = d18 != 1.0d ? (int) (0.5d / d18) : 0;
        }
        int iMax = Math.max(60, Math.min(120, (i16 >> 1) << 1));
        double dLog10 = Math.log10(d16) / Math.log10(2.0d);
        double dLog102 = Math.log10(d17) / Math.log10(2.0d);
        GeoPoint geoPoint2 = this.A.f33836m;
        int i17 = 0;
        while (i17 < iMax) {
            long j16 = iMax;
            i17++;
            long j17 = i17;
            double d19 = dLog10;
            double dPow = Math.pow(2.0d, mo.a(dLog10, dLog102, j16, j17));
            double dA = mo.a(geoPoint2.getLatitudeE6(), geoPoint.getLatitudeE6(), j16, j17);
            double d26 = dLog102;
            double dA2 = mo.a(geoPoint2.getLongitudeE6(), geoPoint.getLongitudeE6(), j16, j17);
            LogUtil.b("debug location anim zoomOut:" + dA + "," + dA2);
            b(new jm(120, new double[]{dPow, dA, dA2}));
            dLog10 = d19;
            dLog102 = d26;
        }
        if (runnable != null) {
            b(new jm(runnable));
        }
    }

    private void f(boolean z16) {
        this.M = z16;
    }

    public final void b(float f16, float f17, boolean z16) {
        this.A.a(f16 - 0.5f, f17 - 0.5f, z16);
        c();
    }

    private void a(int i16, GeoPoint geoPoint) {
        a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), 1);
        a(i16);
    }

    private void b(float f16, float f17) {
        this.E = f16;
        this.F = f17;
    }

    private void a(GeoPoint geoPoint, float f16, float f17, float f18) {
        a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), 1);
        a(f16);
        b(f17);
        a(f18);
    }

    public final void b(Rect rect) {
        ne neVar;
        Rect rect2;
        if (this.C == null || rect == null) {
            return;
        }
        this.f30254ab = rect;
        bd bdVar = this.f30267z;
        if ((bdVar instanceof ne) && (rect2 = (neVar = (ne) bdVar).f31956r) != null) {
            neVar.F = rect;
            int iWidth = rect2.width();
            int iHeight = neVar.f31956r.height();
            int i16 = rect.left;
            int i17 = rect.bottom;
            neVar.a(i16, i17, (iWidth - rect.right) - i16, (iHeight - i17) - rect.top, true);
        }
        c();
    }

    private void d(boolean z16) {
        b(z16 ? 12 : 0);
    }

    public final void a(int i16) {
        if (this.A.c(i16)) {
            c(gf.f31015c);
        }
    }

    private void d(int i16) {
        for (fr frVar : this.Y) {
            if (frVar != null) {
                try {
                    frVar.i(i16);
                } catch (Exception unused) {
                }
            }
        }
        c();
    }

    public final void a(int i16, int i17, int i18) {
        this.A.a(i16, i17, false);
        if (i18 == 1) {
            U();
            c();
        }
    }

    private void d(Rect rect) {
        b(rect, (Rect) null);
    }

    private void a(float f16, float f17) {
        tk tkVarI;
        bd bdVar = this.f30267z;
        if (bdVar == null || (tkVarI = bdVar.i()) == null) {
            return;
        }
        tkVarI.b(f16, f17);
        c();
        a(true);
    }

    private float d(Rect rect, Rect rect2) {
        Rect rect3 = new Rect(this.f30267z.j());
        if (rect2 != null) {
            rect3.left += rect2.left;
            rect3.right -= rect2.right;
            rect3.top += rect2.top;
            rect3.bottom -= rect2.bottom;
        }
        return a(rect, rect3);
    }

    private void c(GeoPoint geoPoint, Runnable runnable) {
        if (geoPoint == null) {
            return;
        }
        a(geoPoint, this.A.f33825b.f33860m, runnable);
    }

    private void b(fg fgVar) {
        if (this.f30260s == null) {
            return;
        }
        synchronized (this.f30261t) {
            this.f30260s.remove(fgVar);
        }
    }

    public final void a(boolean z16) {
        this.f30256o.f30200j = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean d(com.tencent.map.lib.models.GeoPoint r11) {
        /*
            r10 = this;
            r0 = 1
            if (r11 != 0) goto L4
            return r0
        L4:
            android.graphics.Rect r1 = r10.r()
            r2 = 0
            if (r1 == 0) goto L18
            int r3 = r11.getLongitudeE6()
            int r4 = r11.getLatitudeE6()
            boolean r1 = r1.contains(r3, r4)
            goto L19
        L18:
            r1 = r2
        L19:
            com.tencent.mapsdk.internal.ey r3 = r10.B
            com.tencent.mapsdk.internal.v r4 = r10.A
            com.tencent.map.lib.models.GeoPoint r4 = r4.f33836m
            com.tencent.mapsdk.internal.fu r3 = r3.a(r4)
            com.tencent.mapsdk.internal.ey r4 = r10.B
            com.tencent.mapsdk.internal.fu r11 = r4.a(r11)
            android.graphics.Rect r4 = r10.C
            if (r4 == 0) goto L57
            double r4 = r3.f30905a
            double r6 = r11.f30905a
            double r4 = r4 - r6
            double r4 = java.lang.Math.abs(r4)
            double r6 = r3.f30906b
            double r8 = r11.f30906b
            double r6 = r6 - r8
            double r6 = java.lang.Math.abs(r6)
            android.graphics.Rect r11 = r10.C
            int r11 = r11.width()
            double r8 = (double) r11
            int r11 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r11 > 0) goto L55
            android.graphics.Rect r11 = r10.C
            int r11 = r11.height()
            double r3 = (double) r11
            int r11 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r11 <= 0) goto L57
        L55:
            r11 = r2
            goto L58
        L57:
            r11 = r0
        L58:
            if (r1 != 0) goto L5d
            if (r11 != 0) goto L5d
            return r0
        L5d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ad.d(com.tencent.map.lib.models.GeoPoint):boolean");
    }

    private void c(Rect rect) {
        b(rect, (Rect) null);
    }

    public final float a(Rect rect, Rect rect2) {
        GeoPoint geoPoint = new GeoPoint(rect.top, rect.left);
        GeoPoint geoPoint2 = new GeoPoint(rect.bottom, rect.right);
        Rect rect3 = new Rect();
        rect3.left = Math.min(geoPoint.getLongitudeE6(), geoPoint2.getLongitudeE6());
        rect3.right = Math.max(geoPoint.getLongitudeE6(), geoPoint2.getLongitudeE6());
        rect3.top = Math.min(geoPoint.getLatitudeE6(), geoPoint2.getLatitudeE6());
        rect3.bottom = Math.max(geoPoint.getLatitudeE6(), geoPoint2.getLatitudeE6());
        return (float) this.f30267z.i().a(rect3, rect2);
    }

    public final void b(fm fmVar) {
        synchronized (this.W) {
            this.W.remove(fmVar);
        }
    }

    private void b(fl flVar) {
        synchronized (this.f30262u) {
            this.f30262u.remove(flVar);
        }
    }

    public final void b(fq fqVar) {
        synchronized (this.X) {
            this.X.remove(fqVar);
        }
    }

    private void a(Rect rect, Rect rect2, boolean z16) {
        if (x()) {
            Rect rect3 = new Rect(this.C);
            if (rect2 != null) {
                rect3.left += rect2.left;
                rect3.right -= rect2.right;
                rect3.top += rect2.top;
                rect3.bottom -= rect2.bottom;
            }
            GeoPoint geoPoint = new GeoPoint(rect.top, rect.left);
            GeoPoint geoPoint2 = new GeoPoint(rect.bottom, rect.right);
            Rect rect4 = new Rect();
            rect4.left = Math.min(geoPoint.getLongitudeE6(), geoPoint2.getLongitudeE6());
            rect4.right = Math.max(geoPoint.getLongitudeE6(), geoPoint2.getLongitudeE6());
            rect4.top = Math.min(geoPoint.getLatitudeE6(), geoPoint2.getLatitudeE6());
            rect4.bottom = Math.max(geoPoint.getLatitudeE6(), geoPoint2.getLatitudeE6());
            this.f30267z.i().a(rect4, rect3, z16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(java.lang.Runnable r6) {
        /*
            r5 = this;
            com.tencent.mapsdk.internal.v r0 = r5.A
            java.util.List<com.tencent.mapsdk.internal.v$a> r0 = r0.f33843t
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L9:
            r2 = r1
        La:
            boolean r3 = r0.hasNext()
            r4 = 0
            if (r3 == 0) goto L22
            java.lang.Object r3 = r0.next()
            com.tencent.mapsdk.internal.v$a r3 = (com.tencent.mapsdk.internal.v.a) r3
            if (r2 == 0) goto L20
            boolean r2 = r3.b()
            if (r2 != 0) goto L20
            goto L9
        L20:
            r2 = r4
            goto La
        L22:
            if (r2 == 0) goto L2f
            com.tencent.mapsdk.internal.v r0 = r5.A
            com.tencent.mapsdk.internal.v$b r0 = r0.f33825b
            int r2 = r0.f33860m
            int r0 = r0.f33857j
            if (r2 <= r0) goto L2f
            goto L30
        L2f:
            r1 = r4
        L30:
            if (r1 != 0) goto L33
            return
        L33:
            com.tencent.mapsdk.internal.bd r0 = r5.f30267z
            com.tencent.mapsdk.internal.tk r0 = r0.i()
            long r1 = r0.f33082e
            r3 = 0
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L4e
            com.tencent.mapsdk.internal.ne r1 = r0.f33087j
            if (r1 != 0) goto L46
            goto L4e
        L46:
            com.tencent.mapsdk.internal.tk$5 r2 = new com.tencent.mapsdk.internal.tk$5
            r2.<init>()
            r1.a(r2)
        L4e:
            if (r6 == 0) goto L53
            r6.run()
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ad.d(java.lang.Runnable):void");
    }

    private void b(fj fjVar) {
        synchronized (this.f30258q) {
            this.f30258q.remove(fjVar);
        }
    }

    private void b(fe feVar) {
        synchronized (this.f30259r) {
            this.f30259r.remove(feVar);
        }
    }

    public final void b(ph phVar) {
        synchronized (this.V) {
            this.V.remove(phVar);
        }
    }

    public final void b(fr frVar) {
        synchronized (this.Y) {
            this.Y.remove(frVar);
        }
    }

    private void d(GeoPoint geoPoint, Runnable runnable) {
        a(geoPoint, 18, runnable);
    }

    private void b(GeoPoint geoPoint, Rect rect) {
        ey eyVar = this.B;
        fu fuVarA = eyVar.a(geoPoint);
        double dCenterX = rect.centerX() - fuVarA.f30905a;
        double dCenterY = rect.centerY() - fuVarA.f30906b;
        fu fuVarA2 = eyVar.a(this.A.f33836m);
        fuVarA2.f30905a -= dCenterX;
        fuVarA2.f30906b -= dCenterY;
        a(eyVar.a(fuVarA2), (Runnable) null);
    }

    public final void a(float f16) {
        c(this.A.c(f16));
    }

    private double a(GeoPoint geoPoint, GeoPoint geoPoint2) {
        fu fuVarA = this.B.a(geoPoint);
        fu fuVarA2 = this.B.a(geoPoint2);
        double d16 = fuVarA2.f30905a - fuVarA.f30905a;
        double d17 = fuVarA2.f30906b - fuVarA.f30906b;
        return Math.sqrt((d16 * d16) + (d17 * d17));
    }

    public final void a(double d16) {
        if (d16 == this.A.f33839p.r()) {
            return;
        }
        this.A.b((float) d16);
        c();
        E();
    }

    private void b(GeoPoint geoPoint, int i16, Runnable runnable) {
        a(geoPoint, i16, runnable);
    }

    private float b(GeoPoint geoPoint, GeoPoint geoPoint2) {
        if (!x()) {
            return this.A.f33825b.f33859l;
        }
        int latitudeE6 = geoPoint.getLatitudeE6();
        int longitudeE6 = geoPoint.getLongitudeE6();
        int latitudeE62 = geoPoint2.getLatitudeE6();
        int longitudeE62 = geoPoint2.getLongitudeE6();
        return a(new Rect(Math.min(longitudeE62, longitudeE6), Math.min(latitudeE62, latitudeE6), Math.max(longitudeE62, longitudeE6), Math.max(latitudeE62, latitudeE6)), this.C);
    }

    public final void a(jm jmVar) {
        this.f30256o.e();
        b(jmVar);
    }

    private void a(double d16, double d17, double d18, double d19, double d26) {
        this.f30256o.e();
        float fWidth = this.f30267z.j().width() / 2.0f;
        float fHeight = this.f30267z.j().height() / 2.0f;
        v.d dVar = this.A.f33841r;
        if (this.M) {
            if (dVar != null) {
                d17 = fWidth + (dVar.f33864a * fWidth * 2.0f);
                fHeight += dVar.f33865b * fHeight * 2.0f;
            } else {
                d17 = fWidth;
            }
            d18 = fHeight;
            d19 = d17;
            d26 = d18;
        }
        c(new jm(103, new double[]{d16, d17, d18, d19, d26}));
    }

    public final void a(double d16, double d17, double d18, double d19, double d26, boolean z16, Runnable runnable) {
        double d27;
        double d28;
        double d29;
        double d36;
        this.f30256o.e();
        float fWidth = this.f30267z.j().width() / 2.0f;
        float fHeight = this.f30267z.j().height() / 2.0f;
        v.d dVar = this.A.f33841r;
        if (this.L) {
            if (dVar != null) {
                d27 = fWidth + (dVar.f33864a * fWidth * 2.0f);
                d28 = fHeight + (dVar.f33865b * fHeight * 2.0f);
            } else {
                d28 = fHeight;
                d27 = fWidth;
            }
            d36 = d28;
            d29 = d27;
        } else {
            d27 = d17;
            d28 = d18;
            d29 = d19;
            d36 = d26;
        }
        double[] dArr = new double[6];
        dArr[0] = d16;
        dArr[1] = d27;
        dArr[2] = d28;
        dArr[3] = d29;
        dArr[4] = d36;
        dArr[5] = z16 ? 1.0d : 0.0d;
        b(new jm(101, dArr));
        jm jmVar = new jm(runnable);
        jmVar.D = false;
        jmVar.B = 0L;
        b(jmVar);
    }

    public final void b(Rect rect, Rect rect2) {
        if (x()) {
            Rect rect3 = new Rect(this.C);
            if (rect2 != null) {
                rect3.left += rect2.left;
                rect3.right -= rect2.right;
                rect3.top += rect2.top;
                rect3.bottom -= rect2.bottom;
            }
            a(rect, rect2, true);
            U();
        }
    }

    public final void b(jm jmVar) {
        this.f30256o.a(jmVar);
    }

    public final void b(GeoPoint geoPoint, float f16, Runnable runnable) {
        int i16;
        boolean z16;
        if (geoPoint == null) {
            return;
        }
        this.f30256o.e();
        double d16 = this.A.f33825b.f33859l;
        double d17 = f16;
        double d18 = d17 / d16;
        if (d18 > 1.0d) {
            i16 = (int) (d18 / 0.5d);
            z16 = true;
        } else if (d18 >= 1.0d) {
            b(geoPoint, runnable);
            return;
        } else {
            i16 = d18 != 1.0d ? (int) (0.5d / d18) : 0;
            z16 = false;
        }
        int iMax = Math.max(60, Math.min(120, (i16 >> 1) << 1));
        double dLog10 = Math.log10(d16) / Math.log10(2.0d);
        double dLog102 = Math.log10(d17) / Math.log10(2.0d);
        GeoPoint geoPoint2 = this.A.f33836m;
        if (z16) {
            int i17 = 0;
            while (i17 < iMax) {
                long j16 = iMax;
                i17++;
                long j17 = i17;
                double d19 = dLog102;
                double dPow = Math.pow(2.0d, mo.c(dLog10, dLog102, j16, j17));
                double d26 = dLog10;
                double dE = mo.e(geoPoint2.getLatitudeE6(), geoPoint.getLatitudeE6(), j16, j17);
                double dE2 = mo.e(geoPoint2.getLongitudeE6(), geoPoint.getLongitudeE6(), j16, j17);
                LogUtil.b("debug location anim zoomOut:" + dE + "," + dE2);
                b(new jm(120, new double[]{dPow, dE, dE2}));
                dLog102 = d19;
                dLog10 = d26;
                geoPoint2 = geoPoint2;
            }
        } else {
            int i18 = 0;
            while (i18 < iMax) {
                long j18 = iMax;
                i18++;
                long j19 = i18;
                double dPow2 = Math.pow(2.0d, mo.b(dLog10, dLog102, j18, j19));
                double d27 = mo.d(geoPoint2.getLatitudeE6(), geoPoint.getLatitudeE6(), j18, j19);
                double d28 = mo.d(geoPoint2.getLongitudeE6(), geoPoint.getLongitudeE6(), j18, j19);
                LogUtil.b("debug location anim zoomin:" + d27 + "," + d28);
                b(new jm(120, new double[]{dPow2, d27, d28}));
            }
        }
        if (runnable != null) {
            b(new jm(runnable));
        }
    }

    private void a(float f16, float f17, Runnable runnable) {
        if (this.L) {
            v.d dVar = this.A.f33841r;
            if (dVar != null) {
                float fWidth = this.f30267z.j().width() * (dVar.f33864a + 0.5f);
                f17 = (dVar.f33865b + 0.5f) * this.f30267z.j().height();
                f16 = fWidth;
            } else {
                a(runnable);
                return;
            }
        }
        if (l()) {
            Rect rect = this.A.f33837n;
            int iHeight = rect.height();
            float fT = this.f30267z.i().t();
            if (f17 >= rect.top && f17 < (r0 + iHeight) - fT) {
                f17 = (r0 + iHeight) - fT;
            }
            this.f30267z.i().c(f16, f17);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    private void a(boolean z16, Runnable runnable) {
        this.f30256o.e();
        double dM = m(0.0d - h());
        double dI = 0.0d - i();
        if (dM == 0.0d && dI == 0.0d) {
            if (runnable != null) {
                jm jmVar = new jm(runnable);
                jmVar.D = true;
                jmVar.B = 0L;
                b(jmVar);
                return;
            }
            return;
        }
        LogUtil.b("postRotateAndSkew distance:" + dM + "," + dI);
        b(new AnonymousClass3(new double[]{0.0d, 0.0d, 0.0d, 0.0d}, z16 ^ true, SystemClock.elapsedRealtime(), (float) (dM * 0.10000000149011612d), (float) (0.10000000149011612d * dI), dM, dI));
        if (runnable != null) {
            jm jmVar2 = new jm(runnable);
            jmVar2.D = true;
            jmVar2.B = 0L;
            b(jmVar2);
        }
    }

    public final void b(GeoPoint geoPoint, Runnable runnable) {
        if (geoPoint == null) {
            return;
        }
        this.f30256o.e();
        GeoPoint geoPoint2 = this.A.f33836m;
        double[] dArrA = iu.a(geoPoint2.getLatitudeE6(), geoPoint.getLatitudeE6() - geoPoint2.getLatitudeE6());
        double[] dArrA2 = iu.a(geoPoint2.getLongitudeE6(), geoPoint.getLongitudeE6() - geoPoint2.getLongitudeE6());
        for (int i16 = 0; i16 < 20; i16++) {
            b(new jm(4, new double[]{dArrA[i16], dArrA2[i16]}));
        }
        if (runnable != null) {
            b(new jm(runnable));
        }
    }

    public final void a(double d16, double d17) {
        double dM = m(d16 - h());
        double dI = d17 - i();
        if (dM == 0.0d && dI == 0.0d) {
            return;
        }
        LogUtil.b("rotateAndSkew distance:" + dM + "," + dI);
        b(new jm(102, new double[]{dM, dI, 0.0d, 0.0d}, true));
    }

    public final void a(double d16, double d17, boolean z16) {
        double dM = m(d16 - h());
        double dI = d17 - i();
        if (dM == 0.0d && dI == 0.0d) {
            return;
        }
        LogUtil.b("postRotateAndSkew distance:" + dM + "," + dI);
        b(new jm(new double[]{d16, d17, 0.0d, 0.0d}, z16 ^ true) { // from class: com.tencent.mapsdk.internal.ad.2

            /* renamed from: a */
            final /* synthetic */ long f30270a;

            /* renamed from: b */
            final /* synthetic */ float f30271b;

            /* renamed from: c */
            final /* synthetic */ float f30272c;

            /* renamed from: d */
            final /* synthetic */ double f30273d;

            /* renamed from: e */
            final /* synthetic */ double f30274e;

            /* renamed from: f */
            final /* synthetic */ double f30275f;

            /* renamed from: g */
            final /* synthetic */ double f30276g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(double[] dArr, boolean z162, long j16, float f16, float f17, double dM2, double dI2, double d162, double d172) {
                super(102, dArr, z162);
                j = j16;
                f = f16;
                f = f17;
                d = dM2;
                d = dI2;
                d = d162;
                d = d172;
            }

            @Override // com.tencent.mapsdk.internal.jm
            public final boolean a() {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                double dA = jj.a(jElapsedRealtime, f);
                double dA2 = jj.a(jElapsedRealtime, f);
                double[] dArr = this.A;
                dArr[2] = dArr[2] + Math.abs(dA);
                double[] dArr2 = this.A;
                dArr2[3] = dArr2[3] + Math.abs(dA2);
                boolean z162 = this.A[2] >= Math.abs(d);
                boolean z17 = this.A[3] >= Math.abs(d);
                if (z162) {
                    this.A[0] = d - ad.this.h();
                } else {
                    this.A[0] = dA;
                }
                if (z17) {
                    this.A[1] = d - ad.this.i();
                } else {
                    this.A[1] = dA2;
                }
                return z162 && z17;
            }
        });
    }

    @Override // com.tencent.mapsdk.internal.pa
    public final void b(boolean z16) {
        if (z16) {
            Runnable runnable = this.f30255ac;
            if (runnable != null) {
                runnable.run();
                this.f30255ac = null;
            }
            c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.Runnable r6) {
        /*
            r5 = this;
            com.tencent.mapsdk.internal.v r0 = r5.A
            java.util.List<com.tencent.mapsdk.internal.v$a> r0 = r0.f33843t
            java.util.Iterator r0 = r0.iterator()
            r1 = 1
        L9:
            r2 = r1
        La:
            boolean r3 = r0.hasNext()
            r4 = 0
            if (r3 == 0) goto L22
            java.lang.Object r3 = r0.next()
            com.tencent.mapsdk.internal.v$a r3 = (com.tencent.mapsdk.internal.v.a) r3
            if (r2 == 0) goto L20
            boolean r2 = r3.b()
            if (r2 != 0) goto L20
            goto L9
        L20:
            r2 = r4
            goto La
        L22:
            if (r2 == 0) goto L2f
            com.tencent.mapsdk.internal.v r0 = r5.A
            com.tencent.mapsdk.internal.v$b r0 = r0.f33825b
            int r2 = r0.f33860m
            int r0 = r0.f33857j
            if (r2 <= r0) goto L2f
            goto L30
        L2f:
            r1 = r4
        L30:
            if (r1 == 0) goto L52
            com.tencent.mapsdk.internal.bd r0 = r5.f30267z
            com.tencent.mapsdk.internal.tk r0 = r0.i()
            long r1 = r0.f33082e
            r3 = 0
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 == 0) goto L4d
            com.tencent.mapsdk.internal.ne r1 = r0.f33087j
            if (r1 != 0) goto L45
            goto L4d
        L45:
            com.tencent.mapsdk.internal.tk$5 r2 = new com.tencent.mapsdk.internal.tk$5
            r2.<init>()
            r1.a(r2)
        L4d:
            if (r6 == 0) goto L52
            r6.run()
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ad.b(java.lang.Runnable):void");
    }

    public final void a(float f16, float f17, boolean z16) {
        this.A.a(f16 - 0.5f, f17 - 0.5f, z16);
        if (z16) {
            c();
        }
    }

    private void a(fg fgVar) {
        if (fgVar == null) {
            return;
        }
        if (this.f30260s == null) {
            this.f30260s = new ArrayList();
        }
        synchronized (this.f30261t) {
            if (!this.f30260s.contains(fgVar)) {
                this.f30260s.add(fgVar);
            }
        }
    }

    public final void a(fm fmVar) {
        if (fmVar == null) {
            return;
        }
        synchronized (this.W) {
            if (!this.W.contains(fmVar)) {
                this.W.add(fmVar);
            }
        }
    }

    private void b(GeoPoint geoPoint) {
        a(geoPoint, (Runnable) null);
    }

    private void a(fl flVar) {
        if (flVar == null) {
            return;
        }
        synchronized (this.f30262u) {
            if (!this.f30262u.contains(flVar)) {
                this.f30262u.add(flVar);
            }
        }
    }

    public final void a(fq fqVar) {
        if (fqVar == null) {
            return;
        }
        synchronized (this.X) {
            if (!this.X.contains(fqVar)) {
                this.X.add(fqVar);
            }
        }
    }

    private void a(fj fjVar) {
        if (fjVar == null) {
            return;
        }
        synchronized (this.f30258q) {
            if (!this.f30258q.contains(fjVar)) {
                this.f30258q.add(fjVar);
            }
        }
    }

    private void a(fe feVar) {
        if (feVar == null) {
            return;
        }
        synchronized (this.f30259r) {
            if (!this.f30259r.contains(feVar)) {
                this.f30259r.add(feVar);
            }
        }
    }

    public final void a(ph phVar) {
        if (phVar == null || this.V.contains(phVar)) {
            return;
        }
        this.V.add(phVar);
    }

    public final void a(fr frVar) {
        if (frVar == null) {
            return;
        }
        synchronized (this.Y) {
            if (!this.Y.contains(frVar)) {
                this.Y.add(frVar);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x001e A[PHI: r3
  0x001e: PHI (r3v4 int) = (r3v0 int), (r3v1 int) binds: [B:26:0x001c, B:29:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0033 A[PHI: r10
  0x0033: PHI (r10v8 int) = (r10v2 int), (r10v3 int) binds: [B:33:0x0031, B:36:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.map.lib.models.GeoPoint r10, android.graphics.Rect r11) {
        /*
            r9 = this;
            com.tencent.mapsdk.internal.ey r0 = r9.B
            com.tencent.mapsdk.internal.fu r10 = r0.a(r10)
            double r1 = r10.f30905a
            int r1 = (int) r1
            double r2 = r10.f30906b
            int r2 = (int) r2
            boolean r1 = r11.contains(r1, r2)
            if (r1 == 0) goto L13
            return
        L13:
            double r1 = r10.f30905a
            int r3 = r11.left
            double r4 = (double) r3
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            r5 = 0
            if (r4 >= 0) goto L21
        L1e:
            double r3 = (double) r3
            double r3 = r3 - r1
            goto L2a
        L21:
            int r3 = r11.right
            double r7 = (double) r3
            int r4 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r4 <= 0) goto L29
            goto L1e
        L29:
            r3 = r5
        L2a:
            double r1 = r10.f30906b
            int r10 = r11.top
            double r7 = (double) r10
            int r7 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r7 >= 0) goto L37
        L33:
            double r10 = (double) r10
            double r5 = r10 - r1
            goto L3f
        L37:
            int r10 = r11.bottom
            double r7 = (double) r10
            int r11 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r11 <= 0) goto L3f
            goto L33
        L3f:
            com.tencent.mapsdk.internal.v r10 = r9.A
            com.tencent.map.lib.models.GeoPoint r10 = r10.f33836m
            com.tencent.mapsdk.internal.fu r10 = r0.a(r10)
            double r1 = r10.f30905a
            double r1 = r1 - r3
            r10.f30905a = r1
            double r1 = r10.f30906b
            double r1 = r1 - r5
            r10.f30906b = r1
            com.tencent.map.lib.models.GeoPoint r10 = r0.a(r10)
            r11 = 0
            r9.a(r10, r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ad.a(com.tencent.map.lib.models.GeoPoint, android.graphics.Rect):void");
    }

    public final void a(GeoPoint geoPoint, int i16, Runnable runnable) {
        a(geoPoint, i16, runnable);
    }

    public final void a(GeoPoint geoPoint, float f16, Runnable runnable) {
        if (geoPoint == null) {
            return;
        }
        int iMax = this.f30266y.d().getMinScaleLevel() != -1 ? Math.max(this.f30266y.d().getMinScaleLevel(), 3) : 3;
        int iMin = this.f30266y.d().getMaxScaleLevel() == -1 ? 20 : Math.min(this.f30266y.d().getMaxScaleLevel(), 22);
        if (f16 >= iMax && f16 <= iMin) {
            this.f30267z.i().a(geoPoint, (int) f16);
        }
        this.f30255ac = runnable;
    }

    public final void a(int i16, Runnable runnable) {
        ne neVar;
        tk tkVarI = this.f30267z.i();
        if (0 != tkVarI.f33082e && (neVar = tkVarI.f33087j) != null) {
            neVar.a(tkVarI.new AnonymousClass3(i16));
        }
        runnable.run();
    }

    private void a(int i16, double d16) {
        a(i16, (Runnable) new AnonymousClass5(d16));
    }

    private iw a(int i16, Object obj, Object obj2) {
        if (i16 == 0) {
            return jg.a((it) this, 0, 1);
        }
        if (i16 == 1) {
            return jg.a((it) this, (jk) new ik(), new Object[]{obj, obj2});
        }
        if (i16 == 2) {
            return jg.a(this, 3, Math.log10(((Number) obj).doubleValue()) / Math.log10(2.0d), Math.log10(((Number) obj2).doubleValue()) / Math.log10(2.0d));
        }
        if (i16 == 3) {
            return jg.a(this, 2, h(), (((Number) obj2).doubleValue() - ((Number) obj).doubleValue()) + h());
        }
        if (i16 != 4) {
            return null;
        }
        return jg.a(this, 4, i(), (((Number) obj2).doubleValue() - ((Number) obj).doubleValue()) + i());
    }

    @Override // com.tencent.mapsdk.internal.it
    public final void a(int i16, Object obj) {
        if (i16 == 1) {
            GeoPoint geoPoint = (GeoPoint) obj;
            a(geoPoint.getLatitudeE6(), geoPoint.getLongitudeE6(), 2);
        } else if (i16 == 2) {
            e(((Number) obj).doubleValue() - h());
        } else if (i16 == 3) {
            a((float) Math.pow(2.0d, ((Number) obj).doubleValue()));
        } else {
            if (i16 != 4) {
                return;
            }
            d(((Number) obj).doubleValue() - i());
        }
    }

    public final void a(int i16, int i17) {
        b(i16, i17);
    }

    private void a(a aVar) {
        this.D = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.tencent.map.lib.models.GeoPoint r14, com.tencent.mapsdk.internal.iv r15) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ad.a(com.tencent.map.lib.models.GeoPoint, com.tencent.mapsdk.internal.iv):void");
    }

    public static fu a(GeoPoint geoPoint) {
        double dMin = Math.min(Math.max(Math.sin((geoPoint.getLatitudeE6() / 1000000.0d) * 0.017453292519943295d), -0.9999d), 0.9999d);
        double longitudeE6 = ((geoPoint.getLongitudeE6() / 1000000.0d) * 745654.0444444445d) + 1.34217728E8d;
        double dLog = (Math.log((dMin + 1.0d) / (1.0d - dMin)) * 4.272282972352698E7d * 0.5d) + 1.34217728E8d;
        fu fuVar = new fu();
        fuVar.a(longitudeE6, dLog);
        return fuVar;
    }

    public final void a(Runnable runnable) {
        if (l()) {
            this.f30267z.i().c(this.f30267z.j().width() / 2.0f, this.f30267z.j().height() / 2.0f);
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public final void a(GeoPoint geoPoint, Runnable runnable) {
        if (geoPoint == null) {
            return;
        }
        a(geoPoint, this.A.f33825b.f33860m, runnable);
    }
}
