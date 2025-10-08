package com.tencent.mm.plugin.appbrand.debugger;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class e1 implements ia1.o0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f73313a;

    public e1(g1 g1Var) {
        this.f73313a = g1Var;
    }

    public void a(int i16, String str) {
        int i17;
        m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketClose code:%d reason:%s ", Integer.valueOf(i16), str);
        g1 g1Var = this.f73313a;
        boolean z16 = false;
        if (TextUtils.isEmpty(g1Var.f73325d.f73197x) || !g1Var.f73332n) {
            a1 a1Var = g1Var.f73325d;
            synchronized (a1Var) {
                i17 = a1Var.f73179f;
            }
            if (!(i17 == 4) && a1Var.f73195v < 10) {
                z16 = true;
            }
            if (z16) {
                zc1.k0.a().b(new d1(this), 1000L);
                g1Var.f73325d.f73195v++;
            }
        } else {
            m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketClose with ws lan", null);
            if (g1Var.f73330i.isRunning()) {
                l2 l2Var = g1Var.f73331m;
                l2Var.getClass();
                x3.h(new c2(l2Var));
                x3.h(new f2(l2Var));
                x3.h(new g2(l2Var));
            }
            g1Var.f73332n = false;
        }
        g1Var.f73329h.j();
        g1Var.f73325d.f();
        l2 l2Var2 = g1Var.f73331m;
        l2Var2.getClass();
        x3.h(new c2(l2Var2));
        x3.h(new f2(l2Var2));
        g1Var.f73325d.e(5);
        l2 l2Var3 = g1Var.f73331m;
        l2Var3.getClass();
        if (x8.K0(str)) {
            return;
        }
        x3.h(new j2(l2Var3, str));
    }

    public void b(String str) {
        m2.j("MicroMsg.RemoteDebugJsEngine", "onSocketError message:%s ", str);
        g1 g1Var = this.f73313a;
        l2 l2Var = g1Var.f73331m;
        l2Var.getClass();
        if (!x8.K0(str)) {
            x3.h(new j2(l2Var, str));
        }
        if (TextUtils.isEmpty(g1Var.f73325d.f73197x)) {
            return;
        }
        m2.j("MicroMsg.RemoteDebugJsEngine", "connect wsEndpoint %s fail, reset it empty", g1Var.f73325d.f73197x);
        l2 l2Var2 = g1Var.f73331m;
        String str2 = g1Var.f73325d.f73197x;
        l2Var2.getClass();
        x3.h(new z1(l2Var2, str2));
        g1Var.f73325d.f73197x = "";
    }
}
