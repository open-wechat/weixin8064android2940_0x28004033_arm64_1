package com.tencent.mm.ui.chatting.component;

import android.os.Looper;
import com.tencent.mm.repairer.config.chatting.RepairerConfigTypingSend;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@ym.c(exportInterface = hx4.q1.class)
/* loaded from: classes7.dex */
public class kh extends a implements hx4.q1, com.tencent.mm.modelbase.u0, s53.z {

    /* renamed from: n, reason: collision with root package name */
    public static boolean f187664n;

    /* renamed from: e, reason: collision with root package name */
    public int f187665e;

    /* renamed from: h, reason: collision with root package name */
    public String f187668h;

    /* renamed from: m, reason: collision with root package name */
    public long f187670m;

    /* renamed from: f, reason: collision with root package name */
    public int f187666f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f187667g = 0;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f187669i = new gh(this);

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).s0(this, Looper.getMainLooper());
        nt0.n8.e().a(100017, this);
        nt0.n8.e().a(10, this);
        this.f187667g = 0;
        this.f187668h = "";
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "[onComponentUnInstall] hash:%s", this);
        this.f187669i.removeCallbacksAndMessages(null);
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this);
        nt0.n8.e().s(100017, this);
        nt0.n8.e().s(10, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).cb(this);
        nt0.n8.e().s(100017, this);
        nt0.n8.e().s(10, this);
        int i16 = this.f187667g;
        boolean z16 = true;
        if (i16 != 1 && i16 != 3) {
            z16 = false;
        }
        if (z16) {
            j0(2);
        }
        this.f187667g = 0;
        this.f187668h = "";
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "[onComponentInstall] hash:%s", this);
        nt0.n8.e().g(new nt0.z9(new hh(this), null));
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        nx4.c cVar = this.f186947d;
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SignallingComponent", "[onNotifyChange] mChattingContext is null!", null);
            return;
        }
        if (cVar.v().equals(d0Var.f351944a) && "insert".equals(d0Var.f351945b)) {
            ArrayList arrayList = d0Var.f351946c;
            if (arrayList.size() <= 0 || ((com.tencent.mm.storage.i8) arrayList.get(0)).J0() != 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "summerbadcr oreh onNotifyChange receive a new msg flag[%d], msgSeq[%d]", Integer.valueOf(((com.tencent.mm.storage.i8) arrayList.get(0)).F0()), Long.valueOf(((com.tencent.mm.storage.i8) arrayList.get(0)).L0()));
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            this.f187670m = System.currentTimeMillis();
        }
    }

    public final void i0() {
        tb tbVar = (tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class));
        String string = (tbVar.f188114p.f195791i.getVisibility() != 0 || tbVar.f188114p.f195791i.getText() == null) ? "" : tbVar.f188114p.f195791i.getText().toString();
        this.f187668h = string;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "clearSubTitle!", null);
        ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).v0("");
    }

    public void j0(int i16) {
        Boolean boolValueOf;
        List list;
        nx4.c cVar = this.f186947d;
        if (cVar == null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SignallingComponent", "[doDirectSend] mChattingContext is null!", com.tencent.mm.sdk.platformtools.c4.b(true));
            return;
        }
        if (this.f187667g == i16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SignallingComponent", "doDirectSend same chatStatus :%s, return!", Integer.valueOf(i16));
            return;
        }
        String strV = cVar.v();
        if (this.f186947d == null) {
            boolValueOf = Boolean.FALSE;
        } else {
            boolValueOf = Boolean.valueOf((!com.tencent.mm.storage.d3.B4(strV) || com.tencent.mm.storage.d3.E4(strV) || this.f186947d.s().o2()) ? false : true);
        }
        if (!boolValueOf.booleanValue() || cVar.v().equals(nt0.w1.s())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "doDirectSend typing  not support", null);
            return;
        }
        boolean z17 = cVar.A() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s;
        int iIntValue = ((Integer) nt0.n8.g().b(35, 10)).intValue();
        LinkedList linkedList = new LinkedList();
        linkedList.add(cVar.v());
        if (iIntValue == -2) {
            if (z17 && (i16 == 1 || i16 == 2)) {
                return;
            }
            if (qy1.d.g().c(new RepairerConfigTypingSend()) != 1) {
                nt0.n8.e().g(new com.tencent.mm.modelsimple.f0(111, linkedList, rj.u.d(i16)));
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "sendTyping lastChatStatus:%s , chatStatus:%s", Integer.valueOf(this.f187667g), Integer.valueOf(i16));
            this.f187667g = i16;
            nt0.n8.e().g(new com.tencent.mm.modelsimple.l1(cVar.v(), i16));
            return;
        }
        if (this.f187670m == 0 && (list = ((ud) ((hx4.w0) this.f186947d.f315255c.a(hx4.w0.class))).f188199e) != null && list.size() > 0) {
            this.f187670m = ((com.tencent.mm.storage.i8) list.get(0)).getCreateTime();
        }
        long j16 = this.f187670m;
        boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis() - j16;
        if ((iIntValue == -1 || jCurrentTimeMillis > iIntValue * 1000) && (i16 == 1 || i16 == 3)) {
            long j17 = jCurrentTimeMillis / 1000;
            return;
        }
        if ((iIntValue == -1 || jCurrentTimeMillis > iIntValue * 1500) && (i16 == 2 || i16 == 4)) {
            long j18 = jCurrentTimeMillis / 1000;
            return;
        }
        long j19 = jCurrentTimeMillis / 1000;
        if (qy1.d.g().c(new RepairerConfigTypingSend()) != 1) {
            nt0.n8.e().g(new com.tencent.mm.modelsimple.f0(111, linkedList, rj.u.d(i16)));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "sendTyping lastChatStatus:%s , chatStatus:%s", Integer.valueOf(this.f187667g), Integer.valueOf(i16));
        this.f187667g = i16;
        nt0.n8.e().g(new com.tencent.mm.modelsimple.l1(cVar.v(), i16));
    }

    public void k0() {
        if (this.f187665e == -2) {
            nt0.n8.e().g(new nt0.z9(new ih(this), null));
        }
    }

    public final void l0() {
        String str = this.f187668h;
        if (str == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SignallingComponent", "recoverSubTitle!", null);
        ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).v0(this.f187668h);
        this.f187668h = "";
    }

    public void m0() {
        nt0.n8.e().g(new nt0.z9(new jh(this), null));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00b4  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r8, int r9, java.lang.String r10, com.tencent.mm.modelbase.n1 r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.kh.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        l0();
    }
}
