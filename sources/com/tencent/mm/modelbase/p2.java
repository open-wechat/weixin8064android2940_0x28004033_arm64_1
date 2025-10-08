package com.tencent.mm.modelbase;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.List;
import tq4.yh;

/* loaded from: classes15.dex */
public class p2 implements com.tencent.mm.network.s {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.network.v f66647d;

    /* renamed from: e, reason: collision with root package name */
    public o2 f66648e;

    public p2(com.tencent.mm.network.v vVar) {
        this.f66647d = vVar;
    }

    @Override // com.tencent.mm.network.s
    public void A() {
        try {
            this.f66647d.A();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public com.tencent.mm.network.o B() {
        try {
            if (this.f66648e == null) {
                this.f66648e = new o2(this.f66647d.mo99B());
            }
            return this.f66648e;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "getAccInfo failed, core service down, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public void C(long j16, long j17) {
        try {
            this.f66647d.C(j16, j17);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void D(String str) {
        try {
            this.f66647d.D(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int E(com.tencent.mm.network.z0 z0Var, com.tencent.mm.network.o0 o0Var, int i16) {
        try {
            return this.f66647d.E(z0Var, o0Var, i16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "remote dispatcher lost, send failed, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public String[] E0(String str) {
        try {
            return this.f66647d.E0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public String[] F() {
        try {
            return this.f66647d.F();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public int F0(int i16) {
        try {
            return this.f66647d.F0(i16);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public long G() {
        try {
            return this.f66647d.G();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return 0L;
        }
    }

    @Override // com.tencent.mm.network.s
    public byte[] H(int i16, int i17) {
        try {
            return this.f66647d.H(i16, i17);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public int I0(String str, int i16, int i17, List list) {
        try {
            return this.f66647d.I0(str, i16, i17, list);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return 0;
        }
    }

    @Override // com.tencent.mm.network.s
    public void J(boolean z16) {
        try {
            this.f66647d.J(z16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "change active status failed, core service down, %s", e16);
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void K(cx0.c cVar) {
        try {
            this.f66647d.K(cVar);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void L() {
        try {
            this.f66647d.L();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void L0(String str) {
        try {
            this.f66647d.L0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void N(boolean z16) {
        try {
            this.f66647d.N(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void O(boolean z16) {
        try {
            this.f66647d.O(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int O0(String str, int i16, long j16, String str2, String str3) {
        try {
            return this.f66647d.O0(str, i16, j16, str2, str3);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public void R0() {
        try {
            this.f66647d.R0();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public String[] S0(boolean z16) {
        try {
            return this.f66647d.S0(z16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "query remote network server ip failed, %s", e16);
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public void T(int i16) {
        try {
            this.f66647d.T(i16);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int U() {
        try {
            return this.f66647d.U();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return 1;
        }
    }

    @Override // com.tencent.mm.network.s
    public boolean W() {
        try {
            return this.f66647d.W();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "core service down, guess network stable, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return true;
        }
    }

    @Override // com.tencent.mm.network.s
    public void W0(int i16) {
        try {
            this.f66647d.W0(i16);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "cancel remote rr failed, netid=%d, %s", Integer.valueOf(i16), e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void Y0(String str, String str2, int[] iArr, int[] iArr2) {
        try {
            this.f66647d.Y0(str, str2, iArr, iArr2);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "dkidc setIDCHostInfo ip failed, core service down, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    public void a(com.tencent.mm.network.y yVar) {
        try {
            this.f66647d.Mc(yVar);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void a0(String[] strArr, String[] strArr2, int[] iArr) {
        try {
            this.f66647d.a0(strArr, strArr2, iArr);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int ackActionNotify(String str, long j16, int i16) {
        try {
            return this.f66647d.ackActionNotify(str, j16, i16);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public void addMMNetCommonCallback(com.tencent.mm.network.b0 b0Var) {
        try {
            this.f66647d.addMMNetCommonCallback(b0Var);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    public void b(com.tencent.mm.network.e0 e0Var) {
        try {
            this.f66647d.zf(e0Var);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    public void c(yh yhVar) {
        try {
            this.f66647d.Ce(yhVar);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void d1(boolean z16) {
        try {
            this.f66647d.d1(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int doLiveSpeedTest(String str, int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2, com.tencent.mm.network.c1 c1Var) {
        try {
            return this.f66647d.doLiveSpeedTest(str, i16, i17, i18, i19, bArr, bArr2, c1Var);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public void e0() {
        try {
            this.f66647d.e0();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void f0(boolean z16) {
        try {
            this.f66647d.f0(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void g1(String str, String str2, int i16) {
        try {
            this.f66647d.g1(str, str2, i16);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int getHostByName(String str, List list) {
        try {
            return this.f66647d.getHostByName(str, list);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public void h1(String str, String str2, String str3) {
        try {
            this.f66647d.h1(str, str2, str3);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void i1(boolean z16) {
        try {
            this.f66647d.i1(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public com.tencent.mm.network.h0 j1() {
        try {
            return this.f66647d.Tg();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public void l0(String str) {
        try {
            this.f66647d.l0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public String q0() {
        try {
            return this.f66647d.q0();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public void removeMMNetCommonCallback(com.tencent.mm.network.b0 b0Var) {
        try {
            this.f66647d.removeMMNetCommonCallback(b0Var);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void reset() {
        try {
            this.f66647d.reset();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "reset failed, core service down, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public String s0() {
        try {
            return this.f66647d.s0();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "query remote network server ip failed, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.s
    public void simpleTestCommand(String str) {
        try {
            this.f66647d.simpleTestCommand(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int t0(String str, boolean z16, List list) {
        try {
            return this.f66647d.t0(str, z16, list);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
            return -1;
        }
    }

    @Override // com.tencent.mm.network.s
    public void u() {
        try {
            this.f66647d.u();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void v(String str) {
        try {
            this.f66647d.v(str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "ipxxStatistics remote call error, %s", e16);
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void w(String str) {
        try {
            this.f66647d.w(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public void x(boolean z16) {
        try {
            this.f66647d.x(z16);
        } catch (Exception e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.s
    public int y(int[] iArr, boolean z16, long j16, int i16, int i17, String str, String str2, String str3) {
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RDispatcher", "uploadLog: timespans=%s, isLogin=%s, uin=%s, beginHour=%s, endHour=%s, commextraInfo=%s, prefix=%s, suffix=%s", Arrays.toString(iArr), Boolean.valueOf(z16), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17), str, str2, str3);
            try {
                return this.f66647d.y(iArr, z16, j16, i16, i17, str, str2, str3);
            } catch (Exception e16) {
                e = e16;
                boolean z17 = x8.f182599a;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e));
                return -1;
            }
        } catch (Exception e17) {
            e = e17;
        }
    }

    @Override // com.tencent.mm.network.s
    public void y0() {
        try {
            this.f66647d.y0();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RDispatcher", "exception:%s", c4.c(e16));
        }
    }
}
