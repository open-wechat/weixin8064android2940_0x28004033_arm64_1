package r82;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.trtc.TXChorusMusicPlayer;
import wq4.ky3;
import wq4.ly3;
import wq4.nz3;
import wq4.oz3;

/* loaded from: classes3.dex */
public final class l2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343247d;

    public l2(o2 o2Var) {
        this.f343247d = o2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        oz3 oz3Var;
        nz3 nz3Var;
        o2 o2Var = this.f343247d;
        if ((!o2Var.W3().N3() || o2Var.e4().f2613n == null || (o2Var.B && o2Var.C && o2Var.P != TXChorusMusicPlayer.TXChorusRole.TXChorusRoleLeadSinger)) ? false : true) {
            p82.a aVarX3 = this.f343247d.X3();
            if (aVarX3 != null) {
                ((s82.v) aVarX3).l();
            }
            ae2.i iVar = this.f343247d.e4().f2613n;
            if (iVar != null) {
                o2 o2Var2 = this.f343247d;
                ky3 ky3Var = new ky3();
                synchronized (iVar.f2630d) {
                    oz3Var = new oz3();
                    byte[] byteArray = iVar.f2630d.toByteArray();
                    if (byteArray != null) {
                        try {
                            oz3Var.parseFrom(byteArray);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        }
                    }
                }
                ky3Var.f403599d = oz3Var;
                synchronized (iVar.f2631e) {
                    nz3Var = new nz3();
                    byte[] byteArray2 = iVar.f2631e.toByteArray();
                    if (byteArray2 != null) {
                        try {
                            nz3Var.parseFrom(byteArray2);
                        } catch (Exception e17) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e17);
                        }
                    }
                }
                ky3Var.f403600e = nz3Var;
                ly3 ly3Var = new ly3();
                ly3Var.f404509e = o2Var2.A;
                ly3Var.f404510f = iVar.f2628b;
                ly3Var.f404511g = o2Var2.V3().k5();
                String str = o2Var2.e4().f2612m;
                if (str == null) {
                    str = "";
                }
                ly3Var.f404512h = str;
                ly3Var.f404513i = iVar.f2629c;
                ly3Var.f404508d.add(ky3Var);
                ly3Var.f404514m = iVar.f2632f;
                ly3Var.f404515n = o2Var2.b4().C3();
                o2Var2.h4(ly3Var);
                if (o2Var2.G) {
                    o2Var2.H.add(ky3Var);
                } else {
                    o2Var2.G = true;
                    ld2.u.d(o2Var2, null, null, new v1(1000 / gi0.b.f247236a.c().f270169e, o2Var2, null), 3, null);
                }
            }
        }
        return true;
    }
}
