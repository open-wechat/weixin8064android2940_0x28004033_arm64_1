package r44;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.repairer.config.textstatus.multiple.RepairerConfigTextStatusMultipleCountLimit;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import java.util.Map;
import p64.f1;
import r53.i3;
import rg0.j1;
import v55.c1;

/* loaded from: classes10.dex */
public final class f0 implements b {

    /* renamed from: a */
    public static final f0 f341985a = new f0();

    /* renamed from: b */
    public static b f341986b;

    static {
        ((u1) ((i3) j1.s(i3.class))).fa().a(d0.f341980d);
    }

    @Override // r44.b
    public b64.g A(String hashUserName, String statusId) {
        kotlin.jvm.internal.o.g(hashUserName, "hashUserName");
        kotlin.jvm.internal.o.g(statusId, "statusId");
        return O().A(hashUserName, statusId);
    }

    @Override // r44.b
    public void B(Map values) {
        kotlin.jvm.internal.o.g(values, "values");
        O().B(values);
    }

    @Override // r44.b
    public List C() {
        return O().C();
    }

    @Override // r44.b
    public List D() {
        return O().D();
    }

    @Override // r44.b
    public b64.f E() {
        return O().E();
    }

    @Override // r44.b
    public void F(int i16) {
        O().F(i16);
    }

    @Override // r44.b
    public boolean G(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        return O().G(item);
    }

    @Override // r44.b
    public j54.a H() {
        return O().H();
    }

    @Override // r44.b
    public boolean I(int i16, String str, int i17) {
        return O().I(i16, str, i17);
    }

    @Override // r44.b
    public void J(String str) {
        O().J(str);
    }

    @Override // r44.b
    public void K(h54.b bVar, h54.b bVar2) {
        O().K(bVar, bVar2);
    }

    @Override // r44.b
    public List L() {
        return O().L();
    }

    @Override // r44.b
    public b64.f M(String str) {
        return O().M(str);
    }

    @Override // r44.b
    public List N() {
        return O().N();
    }

    public final b O() {
        b l0Var;
        if (f341986b == null) {
            u uVar = u.f342021a;
            if (u.f342024d) {
                l0Var = new b0(new l0(null));
            } else {
                l0Var = new l0(u.f342023c ? new b0(null) : null);
            }
            f341986b = l0Var;
        }
        b bVar = f341986b;
        kotlin.jvm.internal.o.d(bVar);
        return bVar;
    }

    public final boolean P() throws NumberFormatException {
        if (u44.c.f369894a.b()) {
            int iO = H().o(f1.a());
            int iD1 = Integer.parseInt(c1.f378898a.k(new RepairerConfigTextStatusMultipleCountLimit()));
            if (iD1 <= 0) {
                iD1 = x8.D1(((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Db(new RepairerConfigTextStatusMultipleCountLimit()), 0);
            }
            if (iD1 <= 0) {
                iD1 = 100;
            }
            if (iO >= iD1) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_text_status_fix_privacy
            oy1.e r0 = (oy1.e) r0
            r2 = 0
            int r0 = r0.sa(r1, r2)
            r1 = 1
            if (r0 != r1) goto L16
            r0 = r1
            goto L17
        L16:
            r0 = r2
        L17:
            if (r0 != 0) goto L1a
            return
        L1a:
            if (r8 != 0) goto L1d
            return
        L1d:
            java.lang.Class<r53.i3> r0 = r53.i3.class
            wg0.a r0 = rg0.j1.s(r0)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            com.tencent.mm.storage.o3 r0 = r0.fa()
            com.tencent.mm.storage.d3 r0 = r0.n(r8, r1)
            if (r0 == 0) goto L59
            boolean r3 = r0.u2()
            if (r3 == 0) goto L59
            boolean r3 = r0.r2()
            if (r3 != 0) goto L59
            boolean r0 = r0.B2()
            if (r0 != 0) goto L59
            cw3.m0 r0 = cw3.q0.f()
            if (r0 == 0) goto L56
            cw3.m0 r0 = cw3.q0.f()
            r3 = 5
            com.tencent.mm.plugin.sns.storage.m2 r0 = (com.tencent.mm.plugin.sns.storage.m2) r0
            boolean r0 = r0.d1(r8, r3)
            goto L57
        L56:
            r0 = r2
        L57:
            if (r0 == 0) goto L5a
        L59:
            r2 = r1
        L5a:
            if (r2 == 0) goto L6e
            j54.a r0 = r7.H()
            r0.l(r8)
            t54.c0 r1 = t54.c0.f361611a
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r2 = r8
            t54.c0.c(r1, r2, r3, r4, r5, r6)
            goto L90
        L6e:
            nt0.z7 r0 = nt0.x7.a()
            nt0.w6 r0 = (nt0.w6) r0
            r0.d(r8)
            java.lang.Class<vr.z1> r0 = vr.z1.class
            bv4.m r0 = bv4.n0.c(r0)
            vr.z1 r0 = (vr.z1) r0
            su0.p r0 = (su0.p) r0
            nt0.z7 r0 = r0.aa()
            r44.e0 r1 = new r44.e0
            r1.<init>(r8)
            nt0.w6 r0 = (nt0.w6) r0
            r2 = 0
            r0.a(r8, r2, r1)
        L90:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r44.f0.Q(java.lang.String):void");
    }

    @Override // r44.b
    public xu4.a0 a() {
        return O().a();
    }

    @Override // r44.b
    public void b() {
        O().b();
    }

    @Override // r44.b
    public int c() {
        return O().c();
    }

    @Override // r44.b
    public boolean d(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        return O().d(item);
    }

    @Override // r44.b
    public List e() {
        return O().e();
    }

    @Override // r44.b
    public long f(String userName, String id6, e64.b0 info, int i16, String str, long j16, float f16, e64.s sVar, e64.r rVar, boolean z16) {
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(info, "info");
        return O().f(userName, id6, info, i16, str, j16, f16, sVar, rVar, z16);
    }

    @Override // r44.b
    public boolean g(b64.g item) {
        kotlin.jvm.internal.o.g(item, "item");
        return O().g(item);
    }

    @Override // r44.b
    public void h() {
        O().h();
    }

    @Override // r44.b
    public void i() {
        O().i();
    }

    @Override // r44.b
    public int j(int i16) {
        return O().j(i16);
    }

    @Override // r44.b
    public w54.b k() {
        return O().k();
    }

    @Override // r44.b
    public int l() {
        return O().l();
    }

    @Override // r44.b
    public List m() {
        return O().m();
    }

    @Override // r44.b
    public List n() {
        return O().n();
    }

    @Override // r44.b
    public void q(boolean z16) {
        O().q(z16);
    }

    @Override // r44.b
    public void r(h54.b bVar, h54.b bVar2) {
        O().r(bVar, bVar2);
    }

    @Override // r44.b
    public boolean s(b64.d dVar) {
        return O().s(dVar);
    }

    @Override // r44.b
    public void t() {
        O().t();
    }

    @Override // r44.b
    public boolean u(String str) {
        return O().u(str);
    }

    @Override // r44.b
    public boolean v() {
        return O().v();
    }

    @Override // r44.b
    public boolean w(b64.d dVar) {
        return O().w(dVar);
    }

    @Override // r44.b
    public boolean x(String str, boolean z16) {
        return O().x(str, z16);
    }

    @Override // r44.b
    public List y() {
        return O().y();
    }

    @Override // r44.b
    public boolean z() {
        return O().z();
    }
}
