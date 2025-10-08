package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.finder.viewmodel.component.az;
import java.util.ArrayList;
import java.util.List;

@ym.c(exportInterface = hx4.t1.class)
/* loaded from: classes7.dex */
public class ch extends a implements hx4.t1, nt0.g8, com.tencent.mm.modelbase.u0 {

    /* renamed from: e */
    public com.tencent.mm.ui.chatting.q8 f187195e;

    /* renamed from: f */
    public int f187196f;

    /* renamed from: g */
    public boolean f187197g = false;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void C() {
        nt0.n8.e().a(522, this);
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        nt0.n8.e().s(522, this);
        j0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void H() {
        nt0.n8.e().s(522, this);
        j0();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        this.f187195e = new com.tencent.mm.ui.chatting.q8(this.f186947d);
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (i16 != 207) {
            return;
        }
        l0(intent.getStringExtra("art_smiley_slelct_data"), 4);
    }

    public void i0(String str) {
        j8 j8Var = (j8) ((hx4.h0) this.f186947d.f315255c.a(hx4.h0.class));
        j8Var.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
        i8Var.g1(str);
        i8Var.p1(1);
        v7 v7Var = new v7(j8Var, false, ph5.b0.c(i8Var));
        j8Var.f187586s = v7Var;
        ah0.v.W(v7Var);
    }

    public final void j0() {
        com.tencent.mm.ui.chatting.q8 q8Var = this.f187195e;
        List list = ed3.m.f220529d;
        synchronized (list) {
            ((ArrayList) list).remove(q8Var);
        }
        ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220518e = null;
        dw0.l.f216660t = null;
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcSendMsgEnable(), this.f187196f);
        this.f187196f = 0;
    }

    public boolean k0(final String str) {
        if (((w2) ((hx4.r) this.f186947d.f315255c.a(hx4.r.class))).t()) {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            az azVar = az.f125793a;
            if (azVar.b()) {
                azVar.c(this.f186947d.g(), this.f186947d.r(), 2, new di5.a() { // from class: com.tencent.mm.ui.chatting.component.ch$$a
                    @Override // di5.a
                    public final Object invoke() {
                        this.f187198d.l0(str, 0);
                        return null;
                    }
                });
                return false;
            }
        }
        return l0(str, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01b9 A[PHI: r13
  0x01b9: PHI (r13v1 boolean) = (r13v0 boolean), (r13v7 boolean) binds: [B:99:0x013a, B:121:0x01af] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l0(java.lang.String r29, int r30) {
        /*
            Method dump skipped, instructions count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.ch.l0(java.lang.String, int):boolean");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        nx4.c cVar = this.f186947d;
        if (cVar != null) {
            cVar.b();
        }
        if (522 == n1Var.getType()) {
            WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcSendMsgEnable(), this.f187196f);
            this.f187196f = 0;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        if (!this.f187197g) {
            com.tencent.mm.ui.chatting.q8 q8Var = this.f187195e;
            List list = ed3.m.f220529d;
            synchronized (list) {
                if (!((ArrayList) list).contains(q8Var)) {
                    ((ArrayList) list).add(q8Var);
                }
            }
            gd3.j jVar = (gd3.j) bv4.n0.c(gd3.j.class);
            com.tencent.mm.ui.chatting.q8 q8Var2 = this.f187195e;
            ((ed3.h) jVar).f220518e = q8Var2;
            dw0.l.f216660t = q8Var2;
        }
        this.f187197g = false;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        com.tencent.mm.ui.chatting.q8 q8Var = this.f187195e;
        List list = ed3.m.f220529d;
        synchronized (list) {
            ((ArrayList) list).remove(q8Var);
        }
        ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220518e = null;
        dw0.l.f216660t = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        com.tencent.mm.ui.chatting.q8 q8Var = this.f187195e;
        List list = ed3.m.f220529d;
        synchronized (list) {
            if (!((ArrayList) list).contains(q8Var)) {
                ((ArrayList) list).add(q8Var);
            }
        }
        gd3.j jVar = (gd3.j) bv4.n0.c(gd3.j.class);
        com.tencent.mm.ui.chatting.q8 q8Var2 = this.f187195e;
        ((ed3.h) jVar).f220518e = q8Var2;
        dw0.l.f216660t = q8Var2;
        this.f187197g = true;
    }
}
