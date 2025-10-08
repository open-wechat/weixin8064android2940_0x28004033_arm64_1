package com.tencent.mm.modelbase;

import android.os.RemoteException;
import com.tencent.mm.network.AccInfo;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes15.dex */
public class o2 implements com.tencent.mm.network.o {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.network.r f66634d;

    public o2(com.tencent.mm.network.r rVar) {
        this.f66634d = rVar;
    }

    @Override // com.tencent.mm.network.o
    public int I(String str) {
        try {
            return this.f66634d.I(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return 0;
        }
    }

    @Override // com.tencent.mm.network.o
    public int J0(String str) {
        try {
            return this.f66634d.J0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return 0;
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] Q0(String str) {
        try {
            return this.f66634d.Q0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] V(String str) {
        try {
            return this.f66634d.V(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public void Z() {
        try {
            this.f66634d.Z();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public void Z0(String str, byte[] bArr) {
        try {
            this.f66634d.Z0(str, bArr);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public void a(int i16) {
        try {
            this.f66634d.a(i16);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public int getUin() {
        try {
            return this.f66634d.getUin();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return 0;
        }
    }

    @Override // com.tencent.mm.network.o
    public String getUsername() {
        try {
            return this.f66634d.getUsername();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public boolean isForeground() {
        try {
            return this.f66634d.isForeground();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return true;
        }
    }

    @Override // com.tencent.mm.network.o
    public boolean isLogin() {
        try {
            return this.f66634d.isLogin();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return false;
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] n() {
        try {
            return this.f66634d.n();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public void n0(AccInfo accInfo) {
        try {
            this.f66634d.n0(accInfo);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "recoveryAccInfo:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public String o() {
        try {
            return this.f66634d.o();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] p(int i16) {
        try {
            return this.f66634d.p(i16);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] q() {
        try {
            return this.f66634d.q();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public void reset() {
        try {
            this.f66634d.reset();
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] s(String str) {
        try {
            return this.f66634d.s(str);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }

    @Override // com.tencent.mm.network.o
    public boolean t(String str) {
        try {
            return this.f66634d.t(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return false;
        }
    }

    public String toString() {
        return (((((("RAccInfo:\n|-uin     =" + getUin() + "\n") + "|-user    =" + getUsername() + "\n") + "|-singlesession =" + x8.j(p(1)) + "\n") + "|-clientsession =" + x8.j(p(2)) + "\n") + "|-serversession =" + x8.j(p(3)) + "\n") + "|-ecdhkey =" + x8.j(q()) + "\n") + "`-cookie  =" + x8.j(n());
    }

    @Override // com.tencent.mm.network.o
    public void x0(boolean z16) {
        try {
            this.f66634d.x0(z16);
        } catch (RemoteException e16) {
            boolean z17 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public void z(byte[] bArr, byte[] bArr2, byte[] bArr3, int i16, long j16) {
        try {
            this.f66634d.z(bArr, bArr2, bArr3, i16, j16);
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mm.network.o
    public byte[] z0(String str) {
        try {
            return this.f66634d.z0(str);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RAccInfo", "exception:%s", c4.c(e16));
            return null;
        }
    }
}
