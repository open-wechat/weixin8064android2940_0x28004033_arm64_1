package com.tencent.mm.plugin.setting.ui.setting;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import wq4.nq4;
import wq4.oq4;
import wq4.pw2;

/* loaded from: classes7.dex */
public final class z8 extends ob3.a implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public com.tencent.mm.ui.widget.dialog.c4 f152259d;

    /* renamed from: e */
    public long f152260e;

    /* renamed from: f */
    public boolean f152261f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void I3() {
        boolean z16 = this.f152261f;
        if (z16) {
            this.f152260e |= 18014398509481984L;
        } else {
            this.f152260e &= -18014398509481985L;
        }
        int i16 = z16 ? 1 : 2;
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 72;
        pw2Var.f407715e = i16;
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(23, pw2Var));
        rg0.j1.u().d().w(147457, Long.valueOf(this.f152260e));
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "switch ext change : open = " + this.f152261f + " item value = " + pw2Var.f407715e + " functionId = " + pw2Var.f407714d + "extStatus =" + this.f152260e, null);
        HashMap map = new HashMap();
        map.put(TPReportKeys.LiveExKeys.LIVE_EX_DEFINATION_SWICH, Integer.valueOf(this.f152261f ? 1 : 0));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("care_mode_switch", "view_clk", map, 29254);
        Activity context = getContext();
        int i17 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = getString(R.string.bs0);
        b4Var.f198357g = 2;
        this.f152259d = b4Var.c();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        this.f152261f = js4.d.b();
        this.f152260e = nt0.w1.k();
        rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        Integer num;
        float f16;
        int i18;
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.f152259d;
        if (c4Var == null) {
            return;
        }
        if (c4Var != null) {
            c4Var.dismiss();
        }
        this.f152259d = null;
        StringBuilder sb6 = new StringBuilder("onSceneEnd: errType = ");
        sb6.append(i16);
        sb6.append(" errCode = ");
        sb6.append(i17);
        sb6.append(" errMsg = ");
        sb6.append(str);
        sb6.append(' ');
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, sb6.toString(), null);
        if (n1Var == null || n1Var.getType() != 681) {
            return;
        }
        lv0.j jVar = (lv0.j) n1Var;
        List list = jVar.f300839f;
        lv0.i iVar = jVar.f300838e.f300834b;
        kotlin.jvm.internal.o.e(iVar, "null cannot be cast to non-null type com.tencent.mm.modeloplog.NetSceneOplog.Resp");
        nq4 nq4Var = iVar.f300836a;
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        for (int i19 = 0; i19 < size; i19++) {
            int iB = ((s53.i0) arrayList.get(i19)).b();
            com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onSceneEnd oplogsList cmdId:%s", Integer.valueOf(iB));
            if (iB == 23) {
                oq4 oq4Var = nq4Var.f405927e;
                if (oq4Var == null || (num = (Integer) oq4Var.f406740e.get(i19)) == null || num.intValue() != 0) {
                    tw4.u7.g(getContext(), getContext().getResources().getString(R.string.awc));
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "onSceneEnd update care mode succeed!, isOpenCare:%s", Boolean.valueOf(this.f152261f));
                    com.tencent.mm.sdk.platformtools.r4.H(com.tencent.mm.sdk.platformtools.a3.e()).putBoolean("caremode_setting_succeed", true);
                    rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_SETTING_CARE_MODE_STATE_BOOLEAN_SYNC, Boolean.valueOf(this.f152261f));
                    js4.d.n(false);
                    if (js4.d.g()) {
                        if (this.f152261f) {
                            ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).ma();
                        } else {
                            ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).da(true);
                            ((h90.t0) ((i90.q0) bv4.n0.c(i90.q0.class))).ya();
                        }
                    }
                    boolean z16 = !this.f152261f;
                    int iB2 = hp3.e.b(getContext());
                    float fN = is4.a.n(getContext());
                    if (js4.d.e()) {
                        f16 = 1.4f;
                        i18 = 5;
                    } else {
                        i18 = iB2;
                        f16 = fN;
                    }
                    if (z16) {
                        iB2 = js4.b.d(getContext());
                        fN = js4.b.c(getContext());
                        js4.d.j(0);
                    } else if (iB2 < i18) {
                        js4.d.j(5);
                        fN = f16;
                        iB2 = i18;
                    } else {
                        js4.d.j(0);
                    }
                    hp3.e.d(getContext(), fN, iB2);
                    js4.e.k(hp3.e.c(iB2));
                    rg0.j1.u().d().i(true);
                    rd5.u0 u0Var = rd5.t0.f344539d;
                    y8 y8Var = new y8(this);
                    rd5.t0 t0Var = (rd5.t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(y8Var, 200L, false);
                }
            }
        }
    }
}
