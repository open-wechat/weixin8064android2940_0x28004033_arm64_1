package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class x1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ b2 f166871d;

    public x1(b2 b2Var) {
        this.f166871d = b2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        a2 a2Var;
        a2 a2Var2;
        a2 a2Var3;
        b2 b2Var = this.f166871d;
        if (!b2Var.f166278g) {
            return false;
        }
        byte[] bArr = new byte[4];
        v2protocal v2protocalVar = b2Var.f166273b;
        v2protocalVar.setAppCmd(54, bArr, 1);
        if (bArr[0] == 1) {
            if (b2Var.f166272a != 1) {
                v2protocal.f166771h2++;
            }
            v2protocal.f166773j2++;
            if (!b2Var.f166275d && yc4.v.ma()) {
                b2Var.f166275d = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipNetStatusChecker", "onNetWorkChangeToMobileNet", null);
                WeakReference weakReference = b2Var.f166277f;
                if (weakReference != null && (a2Var3 = (a2) weakReference.get()) != null) {
                    a2Var3.o();
                }
            }
            if (yc4.v.ma()) {
                b2Var.f166275d = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipNetStatusChecker", "onNetWorkCostMax", null);
                WeakReference weakReference2 = b2Var.f166277f;
                if (weakReference2 != null && (a2Var2 = (a2) weakReference2.get()) != null) {
                    a2Var2.f();
                }
            }
        }
        b2Var.f166272a = bArr[0];
        byte[] bArr2 = new byte[4];
        int[] iArr = {-1, -1};
        if (v2protocalVar.setAppCmd(10, bArr2, 4) >= 0) {
            int iB = x8.b(bArr2);
            iArr[0] = iB;
            if (iB >= 0 && iB < 5) {
                iArr[1] = v2protocalVar.GetNetBottleneckSide();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipNetStatusChecker", "netStatus: %d net_bottleneck_side %d", Integer.valueOf(iB), Integer.valueOf(iArr[1]));
            }
        }
        int i16 = iArr[0];
        if (i16 != -1) {
            b2Var.f166280i += i16;
            b2Var.f166281j++;
            int i17 = iArr[1];
            if (i16 < 5) {
                if (i17 != -1) {
                    if (i17 == 0) {
                        b2Var.c(true);
                    }
                    if (i17 == 1) {
                        b2Var.c(false);
                    }
                }
            } else if (b2Var.f166274c) {
                int i18 = b2Var.f166279h;
                if (i18 < 1) {
                    b2Var.f166279h = i18 + 1;
                } else {
                    b2Var.f166274c = false;
                    WeakReference weakReference3 = b2Var.f166277f;
                    if (weakReference3 != null && (a2Var = (a2) weakReference3.get()) != null) {
                        a2Var.a();
                    }
                }
            }
        }
        return true;
    }
}
