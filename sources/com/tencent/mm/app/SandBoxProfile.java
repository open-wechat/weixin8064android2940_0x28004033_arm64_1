package com.tencent.mm.app;

import com.tencent.mars.Mars;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;

/* loaded from: classes11.dex */
public final class SandBoxProfile extends xn.d {

    /* renamed from: b, reason: collision with root package name */
    public static final String f50624b = com.tencent.mm.sdk.platformtools.a3.f181961b + ":sandbox";

    @Override // xn.d
    public void a() {
        com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        SandBoxProfile.class.getClassLoader();
        eo.d0.n("MMProtocalJni");
        Mars.loadDependentLibraries();
        try {
            MMProtocalJni.setClientPackVersion(lf.f366626g);
        } catch (Throwable unused) {
            MMProtocalJni.setClientPackVersion(lf.f366626g);
        }
        try {
            yy0.o1.f440459i = x8.m1(sVarB.a(".com.tencent.mm.debug.test.network.simulate_down_fault"), false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SandboxDebugger", "Test.simulateDownFault = " + yy0.o1.f440459i, null);
        } catch (Error unused2) {
        }
        ((t80.e) ((u80.e) bv4.n0.c(u80.e.class))).getClass();
        rs4.d1 d1Var = rs4.c1.f349250a;
    }

    public String toString() {
        return f50624b;
    }
}
