package eq3;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.plugin.shake.ui.ShakeReportUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.LinkedList;
import nt0.n8;
import wq4.cr5;

/* loaded from: classes9.dex */
public class q extends z implements u0 {

    /* renamed from: e, reason: collision with root package name */
    public float f223162e;

    /* renamed from: f, reason: collision with root package name */
    public float f223163f;

    /* renamed from: g, reason: collision with root package name */
    public int f223164g;

    /* renamed from: h, reason: collision with root package name */
    public int f223165h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f223166i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f223167m;

    /* renamed from: n, reason: collision with root package name */
    public ru0.e f223168n;

    /* renamed from: o, reason: collision with root package name */
    public n f223169o;

    /* renamed from: p, reason: collision with root package name */
    public m f223170p;

    /* renamed from: q, reason: collision with root package name */
    public final q3 f223171q;

    /* renamed from: r, reason: collision with root package name */
    public final Runnable f223172r;

    /* renamed from: s, reason: collision with root package name */
    public final ru0.c f223173s;

    public q(Context context, x xVar) {
        super(xVar);
        this.f223162e = -85.0f;
        this.f223163f = -1000.0f;
        this.f223164g = 1;
        this.f223165h = -1000;
        this.f223166i = false;
        this.f223167m = true;
        this.f223171q = new q3();
        this.f223172r = new o(this);
        this.f223173s = new p(this);
    }

    @Override // eq3.z
    public void a() {
        g();
        this.f223185d = null;
        n8.e().s(161, this);
        n8.e().s(162, this);
        n8.e().s(1251, this);
        ru0.e eVar = this.f223168n;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f223173s);
        }
    }

    @Override // eq3.z
    public void b() {
        n8.e().a(161, this);
        n8.e().a(162, this);
        n8.e().a(1251, this);
        f();
    }

    @Override // eq3.z
    public void c() {
        ru0.e eVar = this.f223168n;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f223173s);
        }
    }

    @Override // eq3.z
    public void d() {
        ru0.e eVar = this.f223168n;
        if (eVar != null) {
            ((ru0.p) eVar).j(this.f223173s, true, false, false);
            c1.e(22, 10);
        }
    }

    @Override // eq3.z
    public void e() {
        g();
        b();
        this.f223169o = new n(0, this.f223163f, this.f223162e, this.f223165h, this.f223164g, "", "");
        n8.e().g(this.f223169o);
        if (this.f223166i) {
            return;
        }
        if (this.f223168n == null) {
            f();
        }
        ((ru0.p) this.f223168n).h(this.f223173s, true);
        c1.e(22, 10);
    }

    public final void f() {
        ((n20.e) ((o20.g) n0.c(o20.g.class))).getClass();
        ru0.p pVarD = ru0.p.d();
        this.f223168n = pVarD;
        this.f223167m = true;
        pVarD.j(this.f223173s, true, false, false);
        c1.e(22, 10);
    }

    public void g() {
        Runnable runnable;
        if (this.f223169o != null) {
            n8.e().d(this.f223169o);
        }
        if (this.f223170p != null) {
            n8.e().d(this.f223170p);
        }
        q3 q3Var = this.f223171q;
        if (q3Var == null || (runnable = this.f223172r) == null) {
            return;
        }
        q3Var.removeCallbacks(runnable);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Throwable {
        if (this.f223185d == null) {
            return;
        }
        int type = n1Var.getType();
        if (type == 161) {
            n nVar = (n) n1Var;
            com.tencent.mm.protobuf.f fVar = nVar.f223157e.f66620a.f66594a;
            if (((cr5) fVar).f396719o == 3 || ((cr5) fVar).f396719o == 4) {
                return;
            }
            if (i17 == 0 && i16 == 0 && nVar.f223159g == 0) {
                this.f223171q.postDelayed(this.f223172r, 3000L);
                return;
            } else {
                m2.e("MicroMsg.ShakeFriendService", "onSceneEnd reprot failed", null);
                ((ShakeReportUI) this.f223185d).R6(null, 3L);
                return;
            }
        }
        if (type != 162) {
            if (type != 1251) {
                return;
            }
            s.e.a(n1Var);
            if (i17 == 0 && i16 == 0) {
                if (this.f223185d != null) {
                    throw null;
                }
                return;
            } else {
                x xVar = this.f223185d;
                if (xVar != null) {
                    ((ShakeReportUI) xVar).Q6(1251, null, 2L);
                    return;
                }
                return;
            }
        }
        m mVar = (m) n1Var;
        if (i17 != 0 || i16 != 0 || mVar.f223155h != 0) {
            ((ShakeReportUI) this.f223185d).R6(null, 3L);
            return;
        }
        LinkedList linkedList = (LinkedList) mVar.f223153f;
        if (linkedList.size() != 0) {
            ((ShakeReportUI) this.f223185d).R6(linkedList, 1L);
        } else {
            m2.j("MicroMsg.ShakeFriendService", "empty shake get list", null);
            ((ShakeReportUI) this.f223185d).R6(null, 3L);
        }
    }
}
