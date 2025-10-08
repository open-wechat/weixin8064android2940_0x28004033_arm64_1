package f74;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingDisableRedDotSyncFrequencyControl;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.ad0;
import gf5.jx;
import gf5.kb0;
import gf5.lc0;
import gf5.mb0;
import gf5.nb0;
import gf5.xc0;
import gf5.yc0;
import java.util.List;
import urgen.ur_0025.UR_1F2B;
import urgen.ur_0025.UR_29AB;
import urgen.ur_2BA9.UR_C8FE;
import urgen.ur_C563.UR_30EB;
import vj.e9;
import vj.h9;
import vj.i9;
import vj.ka;
import vj.q8;

@cv4.b(dependencies = {y20.i.class})
/* loaded from: classes9.dex */
public final class k8 extends bv4.w implements i9 {

    /* renamed from: p */
    public static boolean f226797p;

    /* renamed from: d */
    public u7 f226798d;

    /* renamed from: e */
    public final oh5.g f226799e = oh5.h.a(d8.f226658d);

    /* renamed from: f */
    public final oh5.g f226800f = oh5.h.a(g8.f226709d);

    /* renamed from: g */
    public final oh5.g f226801g = oh5.h.a(h8.f226748d);

    /* renamed from: h */
    public final oh5.g f226802h = oh5.h.a(v7.f227068d);

    /* renamed from: i */
    public final oh5.g f226803i = oh5.h.b(oh5.i.f319903d, i8.f226763d);

    /* renamed from: m */
    public final oh5.g f226804m = oh5.h.a(f8.f226691d);

    /* renamed from: n */
    public final oh5.g f226805n = oh5.h.a(e8.f226679d);

    /* renamed from: o */
    public final n3 f226806o = new n3();

    public ka Ba() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        return e2VarH0 != null ? v4.b(e2VarH0) : ka.f383151f;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject Ca(gf5.kb0 r7, float r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 407
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.k8.Ca(gf5.kb0, float):org.json.JSONObject");
    }

    public void Db(ad0 tingTaskSnapshot, x74.e ext) {
        kb0 kb0Var;
        yc0 yc0VarC;
        kotlin.jvm.internal.o.g(tingTaskSnapshot, "tingTaskSnapshot");
        kotlin.jvm.internal.o.g(ext, "ext");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingServicesImpl", "playWithTaskSnapShot", null);
        boolean[] zArr = tingTaskSnapshot.f238292n;
        kb0 kb0VarB = zArr[3] ? tingTaskSnapshot.b() : null;
        if (kb0VarB != null) {
            kb0Var = kb0VarB;
        } else {
            if (zArr[1]) {
                yc0 yc0VarC2 = tingTaskSnapshot.c();
                if ((yc0VarC2 != null && yc0VarC2.f246374m[2]) && (yc0VarC = tingTaskSnapshot.c()) != null) {
                    kb0VarB = yc0VarC.c();
                    kb0Var = kb0VarB;
                }
            }
            kb0Var = null;
        }
        x74.l.r(ext, false, null, kb0Var, 4, null);
        if (!zArr[1]) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingServicesImpl", "playWithTaskSnapShot tapeItem is null", null);
            return;
        }
        yc0 yc0VarC3 = tingTaskSnapshot.c();
        nb0 nb0Var = new nb0();
        kb0 kb0VarB2 = tingTaskSnapshot.b();
        if (kb0VarB2 != null) {
            nb0Var.f242720d.add(kb0VarB2);
        }
        nb0Var.f242728o = zArr[4] ? tingTaskSnapshot.f238288g : new mb0();
        boolean[] zArr2 = nb0Var.D;
        zArr2[9] = true;
        nb0Var.f242732s = yc0VarC3.b().b().S == 1 ? lc0.TingPresetListLoadModeKeepList : lc0.TingPresetListLoadModeDefault;
        zArr2[13] = true;
        ah0.v.V(new c8(yc0VarC3, nb0Var, ext, this));
    }

    public String Fa(int i16) {
        kb0 kb0VarHb;
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        boolean z16 = false;
        if (e2VarH0 != null && v4.b(e2VarH0).h()) {
            z16 = true;
        }
        if (!z16 || (kb0VarHb = Hb()) == null) {
            return null;
        }
        return kb0VarHb.b();
    }

    public kb0 Hb() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return v4.c(e2VarH0);
        }
        return null;
    }

    public final b94.l3 Ia() {
        return (b94.l3) ((oh5.n) this.f226799e).getValue();
    }

    public xc0 Jb() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return v4.a(e2VarH0);
        }
        return null;
    }

    public h9 Ka() {
        if (this.f226798d == null) {
            this.f226798d = new u7();
        }
        u7 u7Var = this.f226798d;
        kotlin.jvm.internal.o.d(u7Var);
        return u7Var;
    }

    public Context Ma() {
        Activity activityYa = ((com.tencent.mm.plugin.finder.service.l3) ((pp2.b8) bv4.n0.c(pp2.b8.class))).ya();
        if (activityYa != null) {
            return activityYa;
        }
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean Mb() {
        o74.r rVar = o74.r.f317237d;
        b94.e2 e2VarH0 = rVar.h0();
        if (e2VarH0 == 0 || !v4.b(e2VarH0).j()) {
            return false;
        }
        ((do5.n) e2VarH0).Z0();
        rVar.Z0(e2VarH0);
        return true;
    }

    public b94.r4 Na() {
        b94.r4 r4Var;
        synchronized (b94.r4.class) {
            int i16 = b94.t4.f13512d;
            r4Var = (b94.r4) UR_1F2B.UR_1332();
        }
        return r4Var;
    }

    public boolean Pa() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return v4.b(e2VarH0).h();
        }
        return false;
    }

    public boolean Qb(long j16) {
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 == null) {
            return false;
        }
        ((do5.n) baseObjectDefH0).c1(j16);
        return true;
    }

    public boolean Ra() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return v4.b(e2VarH0).i();
        }
        return true;
    }

    public void Rb(float f16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingServicesImpl", "setPlayRate " + f16, null);
        UR_C8FE.UR_A1B1(((do5.n) o74.r.f317237d.j0()).getCppPointer(), f16);
    }

    public boolean Sa() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return v4.b(e2VarH0).j();
        }
        return false;
    }

    public boolean Ta(String str) {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 == null || !v4.b(e2VarH0).j()) {
            return false;
        }
        kb0 kb0VarC = v4.c(e2VarH0);
        return kotlin.jvm.internal.o.b(kb0VarC != null ? kb0VarC.b() : null, str);
    }

    public boolean Zb() {
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 == null) {
            return false;
        }
        ((do5.n) baseObjectDefH0).stop();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void aa(b94.p2 p2Var, int i16) {
        o74.r rVar = o74.r.f317237d;
        b94.e2 e2VarJ0 = rVar.j0();
        b94.k2 k2Var = (b94.k2) e2VarJ0;
        urgen.ur_0025.UR_C8FE.UR_F7F6(k2Var.getCppPointer(), p2Var);
        urgen.ur_0025.UR_C8FE.UR_A407(k2Var.getCppPointer(), i16);
        ((bi1.a0) ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).fa()).m2();
        rVar.Z0(e2VarJ0);
        if (v4.b(e2VarJ0).j()) {
            ((do5.n) e2VarJ0).Z0();
            return;
        }
        do5.n nVar = (do5.n) e2VarJ0;
        int iUR_8716 = UR_C8FE.UR_8716(nVar.getCppPointer());
        if (iUR_8716 >= 0) {
            i16 = iUR_8716;
        }
        UR_C8FE.UR_709D(nVar.getCppPointer(), i16);
    }

    public void c() {
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        kb0 kb0VarHb = Hb();
        String strB = kb0VarHb != null ? kb0VarHb.b() : null;
        if (strB == null) {
            strB = "";
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingServicesImpl", "playCurrentTask clientId: ".concat(strB), null);
        if (baseObjectDefH0 != null) {
            UR_C8FE.UR_9146(((do5.n) baseObjectDefH0).getCppPointer(), strB);
        }
    }

    public boolean cb() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        return e2VarH0 != null && v4.b(e2VarH0) == ka.f383152g;
    }

    public int da() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return (int) ((b94.k2) e2VarH0).j();
        }
        return 0;
    }

    public int fa() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return (int) ((b94.k2) e2VarH0).g();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public gf5.n20 ga(gf5.fz r8) {
        /*
            r7 = this;
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            iw1.c0 r3 = iw1.c0.clicfg_ting_finder_music_tail
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r3, r2)
            if (r0 != r2) goto L18
            r0 = r2
            goto L19
        L18:
            r0 = r1
        L19:
            r3 = 0
            if (r0 != 0) goto L1d
            return r3
        L1d:
            if (r8 == 0) goto L8e
            int r0 = r8.f240146e
            if (r0 != r2) goto L8e
            gf5.d10 r0 = r8.j()
            gf5.n20 r0 = r0.o()
            int r0 = r0.f242603d
            java.lang.String r4 = "getFinderUsername(...)"
            r5 = 2
            if (r0 != r5) goto L55
            gf5.d10 r0 = r8.j()
            gf5.n20 r0 = r0.o()
            java.lang.String r0 = r0.getFinderUsername()
            kotlin.jvm.internal.o.f(r0, r4)
            int r0 = r0.length()
            if (r0 <= 0) goto L49
            r0 = r2
            goto L4a
        L49:
            r0 = r1
        L4a:
            if (r0 == 0) goto L55
            gf5.d10 r8 = r8.j()
            gf5.n20 r8 = r8.o()
            return r8
        L55:
            gf5.d10 r8 = r8.j()
            java.util.LinkedList r8 = r8.B
            java.util.Iterator r8 = r8.iterator()
        L5f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r8.next()
            gf5.o20 r0 = (gf5.o20) r0
            gf5.n20 r6 = r0.b()
            java.lang.String r6 = r6.getFinderUsername()
            kotlin.jvm.internal.o.f(r6, r4)
            int r6 = r6.length()
            if (r6 <= 0) goto L7e
            r6 = r2
            goto L7f
        L7e:
            r6 = r1
        L7f:
            if (r6 == 0) goto L5f
            gf5.n20 r6 = r0.b()
            int r6 = r6.f242603d
            if (r6 != r5) goto L5f
            gf5.n20 r8 = r0.b()
            return r8
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.k8.ga(gf5.fz):gf5.n20");
    }

    public void gc(kb0 tingItem, jx jxVar, x74.e ext) {
        kotlin.jvm.internal.o.g(tingItem, "tingItem");
        kotlin.jvm.internal.o.g(ext, "ext");
        ah0.v.V(new j8(tingItem, jxVar, ext, this));
    }

    public boolean hb(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 == null || !v4.b(e2VarH0).h()) {
            return false;
        }
        kb0 kb0VarC = v4.c(e2VarH0);
        return kotlin.jvm.internal.o.b(kb0VarC != null ? kb0VarC.b() : null, id6);
    }

    public boolean lb() {
        BaseObjectDef baseObjectDefH0 = o74.r.f317237d.h0();
        if (baseObjectDefH0 == null) {
            return true;
        }
        ((do5.n) baseObjectDefH0).o0();
        return true;
    }

    public int ma() {
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 != null) {
            return (int) ((b94.k2) e2VarH0).h();
        }
        return 0;
    }

    public void ob(String taskId, kb0 item, x74.e ext) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ext, "ext");
        List listC = ph5.b0.c(item);
        if (ext.f421297c == 0) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.TingServicesImpl", "play with fromScene 0", new Object[0]);
        }
        ah0.v.V(new z7(listC, ext, this));
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        ((rd5.t0) rd5.t0.f344539d).j(x7.f227102d, 15000L);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        u7 u7Var = this.f226798d;
        if (u7Var != null) {
            kotlinx.coroutines.l.d(u7Var, null, null, new k7(u7Var, null), 3, null);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        v4.g("TingServicesImpl init", null);
        ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
        v4.g("TingServicesImpl initIlink end", null);
        boolean z16 = v55.c1.f378898a.g(new RepairerConfigTingDisableRedDotSyncFrequencyControl()) == 1;
        UR_29AB.UR_33E8(z16);
        ((vl.b) ((qr.t0) bv4.n0.c(qr.t0.class))).requireAccountInitialized();
        v4.g("TingServicesImpl init end disableRedDotSyncFrequencyControl:" + z16, null);
        c94.q qVar = new c94.q();
        int i16 = u01.f0.f368712d;
        UR_30EB.UR_A00B("ting", qVar);
        synchronized (k8.class) {
            f226797p = true;
            v4.g("setInitialized", "MicroMsg.TingServicesImpl");
        }
    }

    public e9 sa() {
        if (!((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ba()) {
            return o74.r.f317237d.G0();
        }
        o74.r.f317237d.getClass();
        return (z74.j1) ((oh5.n) o74.r.f317242i).getValue();
    }

    public void sb(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e ext) {
        kotlin.jvm.internal.o.g(ext, "ext");
        if (ext.f421297c == 0) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.TingServicesImpl", "playWithCategory with fromScene 0", new Object[0]);
        }
        if (kb0Var == null && list == null && jxVar == null) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.TingServicesImpl", "playWithCategory with invalid params", new Object[0]);
        } else {
            ah0.v.V(new a8(list, kb0Var, jxVar, nb0Var, ext, this));
        }
    }

    public void vb(String listenId, x74.e ext) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(ext, "ext");
        ah0.v.V(new b8(listenId, ext, this));
    }

    public int ya() {
        b94.z1 z1VarV1;
        BaseObjectDef baseObjectDefG0;
        b94.e2 e2VarH0 = o74.r.f317237d.h0();
        if (e2VarH0 == null || (z1VarV1 = ((b94.k2) e2VarH0).v1()) == null || (baseObjectDefG0 = ((b94.a2) z1VarV1).g0()) == null) {
            return 0;
        }
        return ((do5.c) baseObjectDefG0).j0();
    }
}
