package com.tencent.mm.ui.chatting.component;

import android.text.TextUtils;
import android.view.View;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.autogen.events.ChattingUIStatusEvent;
import com.tencent.mm.autogen.mmdata.rpt.HideSessionExitStruct;
import java.util.ArrayList;
import java.util.HashSet;
import wq4.q47;

@ym.c(exportInterface = hx4.y.class)
/* loaded from: classes7.dex */
public class d6 extends a implements hx4.y {

    /* renamed from: f */
    public int f187227f;

    /* renamed from: y */
    public long f187243y;

    /* renamed from: z */
    public int f187244z;

    /* renamed from: e */
    public final HashSet f187226e = new HashSet();

    /* renamed from: g */
    public final HashSet f187228g = new HashSet();

    /* renamed from: h */
    public final HashSet f187229h = new HashSet();

    /* renamed from: i */
    public int f187230i = 0;

    /* renamed from: m */
    public boolean f187231m = false;

    /* renamed from: n */
    public final p53.i1 f187232n = new a6(this);

    /* renamed from: o */
    public long f187233o = 0;

    /* renamed from: p */
    public boolean f187234p = false;

    /* renamed from: q */
    public String f187235q = null;

    /* renamed from: r */
    public long f187236r = 0;

    /* renamed from: s */
    public long f187237s = 0;

    /* renamed from: t */
    public int f187238t = 0;

    /* renamed from: u */
    public int f187239u = 0;

    /* renamed from: v */
    public int f187240v = 0;

    /* renamed from: w */
    public String f187241w = "";

    /* renamed from: x */
    public boolean f187242x = false;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() throws IllegalAccessException, IllegalArgumentException {
        super.F();
        k0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() throws IllegalAccessException, IllegalArgumentException {
        k0();
        boolean zN = ((com.tencent.mm.storage.h2) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).aa()).n(this.f186947d.v());
        wy4.j jVar = wy4.j.f418170b;
        boolean zB = this.f186947d.B();
        int[] iArr = jVar.f418171a;
        int length = iArr.length;
        int[] iArr2 = new int[length];
        System.arraycopy(iArr, 0, iArr2, 0, length);
        ((rd5.t0) rd5.t0.f344539d).p(new wy4.i(jVar, zB, zN, iArr2));
        wy4.k kVar = wy4.k.f418172g;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetChatroomReporter", "[report] chatroomId:%s mCount:%s mDownCount:%s mUpCount:%s mErrCount:%s mSuccessCount:%s mFetchCount:%s", this.f186947d.v(), Integer.valueOf(kVar.f418173a), Integer.valueOf(kVar.f418176d), Integer.valueOf(kVar.f418177e), Integer.valueOf(kVar.f418174b), Integer.valueOf(kVar.f418175c), Integer.valueOf(kVar.f418178f));
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(403L, 60L, kVar.f418173a, true);
        fVar.idkeyStat(403L, 61L, kVar.f418176d, true);
        fVar.idkeyStat(403L, 62L, kVar.f418177e, true);
        fVar.idkeyStat(403L, 63L, kVar.f418174b, true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IDKey(403, 64, kVar.f418175c));
        arrayList.add(new IDKey(403, 65, kVar.f418178f));
        fVar.b(arrayList, true);
        com.tencent.mm.ui.chatting.wa.a().b(4);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        com.tencent.mm.storage.p3 p3VarP;
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f186947d.v())) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(110L, 0L, 1L, true);
        }
        String strV = this.f186947d.v();
        this.f187243y = 0L;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strV) || (p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(strV)) == null || !"hidden_conv_parent".equalsIgnoreCase(p3VarP.Z0())) {
            return;
        }
        this.f187243y = System.currentTimeMillis();
        this.f187244z = nt0.e2.b(strV);
    }

    @Override // ym.d
    public void g0(View view, int i16) {
    }

    public void i0(com.tencent.mm.storage.i8 i8Var) {
        if (this.f187226e.contains(Long.valueOf(i8Var.P0()))) {
            return;
        }
        this.f187226e.add(Long.valueOf(i8Var.P0()));
        ((rd5.t0) rd5.t0.f344539d).g(new v5(this, i8Var, false));
    }

    public void j0(com.tencent.mm.storage.i8 i8Var) {
        if (!this.f187231m) {
            this.f187231m = true;
            com.tencent.mm.storage.c cVarG0 = com.tencent.mm.model.newabtest.a0.da().G0("100134");
            if (cVarG0.isValid()) {
                String str = (String) cVarG0.y0().get("needUploadData");
                int i16 = yy0.t1.f440489a;
                int i17 = 0;
                if (str != null) {
                    try {
                        if (str.length() > 0) {
                            i17 = Integer.parseInt(str);
                        }
                    } catch (NumberFormatException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Util", e16, "", new Object[0]);
                    }
                }
                this.f187230i = i17;
            }
        }
        if (this.f187230i == 0 || this.f187229h.contains(Long.valueOf(i8Var.P0()))) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new x5(this, i8Var));
    }

    public final void k0() throws IllegalAccessException, IllegalArgumentException {
        ((rd5.t0) rd5.t0.f344539d).h(new y5(this, this.f186947d.v()), "MicroMsg.ChattingUI.ChattingReportComponent");
        ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).getClass();
        com.tencent.mm.modelstat.h.f67379f.d();
        ChattingUIStatusEvent chattingUIStatusEvent = new ChattingUIStatusEvent();
        chattingUIStatusEvent.f51392g.f213378a = false;
        chattingUIStatusEvent.e();
        p53.j1 j1Var = (p53.j1) bv4.n0.c(p53.j1.class);
        p53.i1 i1Var = this.f187232n;
        a63.e eVar = (a63.e) j1Var;
        eVar.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new a63.g(eVar, "tmpl_type_succeed_contact", i1Var));
        String strV = this.f186947d.v();
        if (this.f187243y != 0) {
            HideSessionExitStruct hideSessionExitStruct = new HideSessionExitStruct();
            if (this.f186947d.f315264l.getIntExtra("chat_from_scene", 0) == 5) {
                hideSessionExitStruct.f55611d = 1L;
            } else {
                hideSessionExitStruct.f55611d = 2L;
            }
            hideSessionExitStruct.f55612e = hideSessionExitStruct.b("ChatName", strV, true);
            hideSessionExitStruct.f55613f = this.f187243y;
            hideSessionExitStruct.f55614g = System.currentTimeMillis();
            hideSessionExitStruct.f55615h = this.f187244z;
            hideSessionExitStruct.f55616i = nt0.e2.b(strV);
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(strV);
            if (p3VarP != null) {
                if ("hidden_conv_parent".equalsIgnoreCase(p3VarP.Z0())) {
                    hideSessionExitStruct.f55617j = 1L;
                } else if (p3VarP.F0() > this.f187243y) {
                    hideSessionExitStruct.f55617j = com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.I0()) ? 2L : 3L;
                } else if (!com.tencent.mm.sdk.platformtools.x8.K0(p3VarP.J0()) || p3VarP.K0() != 0) {
                    hideSessionExitStruct.f55617j = 4L;
                }
            }
            hideSessionExitStruct.k();
            this.f187243y = 0L;
        }
    }

    public void l0(com.tencent.mm.storage.i8 i8Var) {
        if (this.f187228g.contains(Long.valueOf(i8Var.P0()))) {
            return;
        }
        this.f187228g.add(Long.valueOf(i8Var.P0()));
        ((rd5.t0) rd5.t0.f344539d).g(new w5(this, i8Var));
    }

    public final void m0() {
        this.f187235q = null;
        if (nt0.w1.s() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingReportComponent", "getUsernameFromUserInfo is null!", null);
            return;
        }
        int i16 = 0;
        if (!nt0.w1.s().equals(this.f186947d.v()) && this.f186947d.A()) {
            this.f187235q = this.f186947d.v();
            this.f187236r = (nt0.g9.p() / 1000) * 1000;
            this.f187238t = 0;
            rg0.j1.e().j(new b6(this, this.f187235q, this.f186947d.v(), this.f186947d.s()));
        }
        if (this.f187234p) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f187233o;
            this.f187233o = 0L;
            this.f187234p = false;
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            int i17 = 8;
            long[] jArr = {0, 200, 400, 600, 800, 1000, 1500, 2000};
            while (true) {
                if (i16 >= 8) {
                    i17 = -1;
                    break;
                } else if (jCurrentTimeMillis >= jArr[i16]) {
                    if (i16 == 7) {
                        break;
                    } else {
                        i16++;
                    }
                } else {
                    i17 = i16;
                    break;
                }
            }
            g0Var.idkeyStat(109L, i17, 1L, true);
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        com.tencent.mm.ui.chatting.wa.a().b(2);
        q47 q47Var = (q47) ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).aa(13, "report_".concat(this.f186947d.v()));
        if (q47Var != null) {
            this.f187240v = q47Var.f408038d;
            this.f187241w = q47Var.f408039e;
        }
        if (!this.f187242x) {
            m0();
        }
        this.f187242x = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.ui.chatting.wa.a().b(3);
        if (TextUtils.isEmpty(this.f187235q) || !this.f186947d.A()) {
            return;
        }
        this.f187237s = nt0.g9.p();
        String str = this.f187235q;
        this.f187235q = "";
        int i16 = ((cd) ((hx4.s0) this.f186947d.f315255c.a(hx4.s0.class))).f187177h;
        if (i16 == 2) {
            ((cd) ((hx4.s0) this.f186947d.f315255c.a(hx4.s0.class))).f187177h = 0;
        }
        int i17 = (this.f186947d.A() && this.f186947d.s().T == 0) ? 1 : 0;
        if (5 == this.f186947d.f315264l.getIntExtra("chat_from_scene", 0)) {
            this.f187239u = 2;
        } else {
            this.f187239u = this.f186947d.f315264l.getIntExtra("chat_from_scene_for_group_chats", 0);
        }
        int i18 = this.f187239u;
        this.f187239u = 0;
        rg0.j1.e().j(new c6(this, str, i16, i17, i18, i17));
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() throws IllegalAccessException, IllegalArgumentException {
        int i16;
        this.f187233o = System.currentTimeMillis();
        this.f187234p = true;
        if (this.f186947d.s() != null) {
            this.f186947d.v();
            if (nt0.w1.s() != null) {
                j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                String strV = this.f186947d.v();
                ((i50.a) vVar).getClass();
                com.tencent.mm.modelstat.h.f67379f.a(strV);
                if (!nt0.w1.s().equals(this.f186947d.v())) {
                    ChattingUIStatusEvent chattingUIStatusEvent = new ChattingUIStatusEvent();
                    chattingUIStatusEvent.f51392g.f213378a = true;
                    chattingUIStatusEvent.e();
                }
                com.tencent.mm.ui.chatting.wa.a().b(1);
                int i17 = 2;
                if (com.tencent.mm.storage.d3.E4(this.f186947d.v())) {
                    ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                    fk2.j0.f230371d.l(2);
                } else {
                    ((dz0.a8) ((pp2.i9) bv4.n0.c(pp2.i9.class))).getClass();
                    fk2.j0.f230371d.l(1);
                }
                boolean zN0 = ((vk) ((hx4.e2) this.f186947d.f315255c.a(hx4.e2.class))).n0();
                int i18 = 0;
                if ("notification_messages".equals(this.f186947d.v())) {
                    i17 = 8;
                    i16 = 1;
                } else if (nt0.b2.E(this.f186947d.v())) {
                    com.tencent.mm.ui.chatting.component.biz.a aVar = (com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class));
                    if (aVar.f187075r) {
                        i16 = !zN0 ? 1 : 0;
                        if (aVar.f187076s) {
                            aVar.f187066f.F0().size();
                            i17 = 5;
                        } else {
                            i17 = 4;
                        }
                    } else if (bu0.z.g(this.f186947d.v())) {
                        i16 = !zN0 ? 1 : 0;
                        i17 = 3;
                    } else {
                        yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
                        String strV2 = this.f186947d.v();
                        ((xt.o) u2Var).getClass();
                        if (bu0.z.i(strV2)) {
                            i16 = 1;
                            i17 = 0;
                        } else {
                            i17 = bu0.z.l(this.f186947d.v()) ? 6 : 7;
                            i16 = 0;
                        }
                    }
                } else {
                    boolean zA = this.f186947d.A();
                    i16 = !zN0 ? 1 : 0;
                    if (!zA) {
                        i17 = 1;
                    }
                }
                if (!this.f186947d.E()) {
                    for (String str : nt0.b2.f314110p) {
                        if (str.equals(this.f186947d.v())) {
                            i17 = 0;
                        }
                    }
                    i18 = i17;
                }
                if (i18 == 0) {
                    p53.j1 j1Var = (p53.j1) bv4.n0.c(p53.j1.class);
                    p53.i1 i1Var = this.f187232n;
                    a63.e eVar = (a63.e) j1Var;
                    eVar.getClass();
                    com.tencent.mm.sdk.platformtools.x3.h(new a63.f(eVar, "tmpl_type_succeed_contact", i1Var));
                } else if (!((w2) ((hx4.r) this.f186947d.f315255c.a(hx4.r.class))).t() && !((u3) ((hx4.v) this.f186947d.f315255c.a(hx4.v.class))).s() && !((r6) ((hx4.b0) this.f186947d.f315255c.a(hx4.b0.class))).E() && !((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).w0()) {
                    ((rd5.t0) rd5.t0.f344539d).h(new z5(this, i18, this.f186947d.v(), i16), "MicroMsg.ChattingUI.ChattingReportComponent");
                    p53.j1 j1Var2 = (p53.j1) bv4.n0.c(p53.j1.class);
                    p53.i1 i1Var2 = this.f187232n;
                    a63.e eVar2 = (a63.e) j1Var2;
                    eVar2.getClass();
                    com.tencent.mm.sdk.platformtools.x3.h(new a63.f(eVar2, "tmpl_type_succeed_contact", i1Var2));
                }
            }
        }
        this.f187242x = true;
        m0();
    }
}
