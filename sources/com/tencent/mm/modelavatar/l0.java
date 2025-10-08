package com.tencent.mm.modelavatar;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import r53.i3;
import rg0.j1;

/* loaded from: classes8.dex */
public class l0 implements com.tencent.mm.modelbase.u0, rt.h0 {

    /* renamed from: d */
    public q0 f66367d = null;

    /* renamed from: e */
    public rt.g0 f66368e = null;

    /* renamed from: f */
    public t0 f66369f = null;

    /* renamed from: g */
    public boolean f66370g = true;

    /* renamed from: h */
    public boolean f66371h = true;

    /* renamed from: i */
    public Handler f66372i = null;

    public l0() {
        j1.d().a(158, this);
    }

    public int a(String str, rt.g0 g0Var) {
        return b(str, g0Var, "");
    }

    public int b(String str, rt.g0 g0Var, String str2) {
        nh5.a.g("GetHDHeadImg must set callback", g0Var != null);
        if (x8.K0(str)) {
            g0Var.a(3, -101);
            return -101;
        }
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN.v2() || d3VarN.r2()) {
            g0Var.a(3, -104);
            return -104;
        }
        this.f66368e = g0Var;
        String strK4 = d3.E3(str) ? d3.K4(str) : str;
        q0 q0VarQ0 = b1.ma().q0(strK4);
        this.f66367d = q0VarQ0;
        if (q0VarQ0 == null || !q0VarQ0.e().equals(strK4)) {
            q0 q0Var = new q0();
            this.f66367d = q0Var;
            q0Var.f66410a = strK4;
            if (!TextUtils.isEmpty(str2)) {
                this.f66367d.f66414e = str2;
            }
        }
        if (!x8.K0(this.f66367d.c())) {
            q0 q0Var2 = this.f66367d;
            if (this.f66372i == null) {
                this.f66372i = new Handler(Looper.myLooper());
            }
            ((rd5.t0) rd5.t0.f344539d).q(new k0(this, q0Var2), "get-hd-headimg");
            return 0;
        }
        m2.s("MicroMsg.GetHDHeadImgHelper", "dkhurl [%s] has NO URL flag:%d !", str, Integer.valueOf(this.f66367d.f66411b));
        this.f66369f = new t0(strK4);
        if (j1.d().h(this.f66369f, 0)) {
            return 0;
        }
        g0Var.a(3, -102);
        return -102;
    }

    public void c() {
        j1.d().s(158, this);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        rt.g0 g0Var = this.f66368e;
        if (g0Var != null) {
            g0Var.a(i16, i17);
        }
    }
}
