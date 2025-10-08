package com.tencent.mm.plugin.voipmp.platform;

import android.graphics.Point;
import android.util.Size;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.uitl.AccUtil;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.voip.model.c2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.vfs.w6;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import kotlinx.coroutines.y0;
import nt0.kc;
import nt0.w1;
import nt0.x1;
import p53.u0;
import r53.i3;
import rg0.j1;
import s85.a2;
import s85.b2;
import s85.f2;
import s85.g2;
import s85.h2;
import s85.i2;
import s85.y1;
import s85.z1;

/* loaded from: classes13.dex */
class ZIDL_DVO6HrxwB extends ZidlBaseBridge implements k {

    /* renamed from: a, reason: collision with root package name */
    public final l f167236a;

    public ZIDL_DVO6HrxwB(Object obj) {
        l lVar = (l) obj;
        this.f167236a = lVar;
        ((i2) lVar).getClass();
        i2.f353905b = this;
    }

    private native void ZIDL_ABX(long j16, long j17);

    private native void ZIDL_ACX(long j16, long j17, boolean z16);

    private native void ZIDL_AX(long j16, long j17, byte[] bArr);

    private native void ZIDL_BBX(long j16, long j17);

    private native void ZIDL_BCX(long j16, long j17);

    private native void ZIDL_BX(long j16, long j17, byte[] bArr);

    private native void ZIDL_CBX(long j16, long j17);

    private native void ZIDL_CCX(long j16, long j17);

    private native void ZIDL_CX(long j16, long j17);

    private native void ZIDL_DBX(long j16, long j17);

    private native void ZIDL_DCX(long j16, long j17);

    private native void ZIDL_DX(long j16, long j17, byte[] bArr);

    private native void ZIDL_EBX(long j16, long j17);

    private native void ZIDL_ECX(long j16, long j17);

    private native void ZIDL_EX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_FBX(long j16, long j17);

    private native void ZIDL_FCX(long j16, long j17);

    private native void ZIDL_FX(long j16, long j17, byte[] bArr);

    private native void ZIDL_GBX(long j16, long j17, byte[] bArr);

    private native void ZIDL_GCX(long j16, long j17);

    private native void ZIDL_GX(long j16, long j17, boolean z16);

    private native void ZIDL_HBX(long j16, long j17);

    private native void ZIDL_HCX(long j16, long j17);

    private native void ZIDL_HX(long j16, long j17);

    private native void ZIDL_IBX(long j16, long j17);

    private native void ZIDL_ICX(long j16, long j17);

    private native void ZIDL_IX(long j16, long j17, boolean z16);

    private native void ZIDL_JBX(long j16, long j17);

    private native void ZIDL_JCX(long j16, long j17);

    private native void ZIDL_JX(long j16, long j17, boolean z16);

    private native void ZIDL_KBX(long j16, long j17);

    private native void ZIDL_KCX(long j16, long j17, long j18, long j19, long j26, long j27, long j28);

    private native void ZIDL_KX(long j16, long j17, boolean z16);

    private native void ZIDL_LBX(long j16, long j17);

    private native void ZIDL_LCX(long j16, long j17, long j18);

    private native void ZIDL_LX(long j16, long j17, boolean z16);

    private native void ZIDL_MBX(long j16, long j17);

    private native void ZIDL_MX(long j16, long j17, boolean z16);

    private native void ZIDL_NBX(long j16, long j17);

    private native void ZIDL_NX(long j16, long j17, boolean z16);

    private native void ZIDL_OBX(long j16, long j17, byte[] bArr);

    private native void ZIDL_OX(long j16, long j17, boolean z16);

    private native void ZIDL_PBX(long j16, long j17, int i16);

    private native void ZIDL_PCX(long j16, long j17);

    private native void ZIDL_PX(long j16, long j17, long j18);

    private native void ZIDL_QBX(long j16, long j17, int i16);

    private native void ZIDL_QCX(long j16, long j17);

    private native void ZIDL_QX(long j16, long j17);

    private native void ZIDL_RBX(long j16, long j17, boolean z16);

    private native void ZIDL_RCX(long j16, long j17);

    private native void ZIDL_RX(long j16, long j17);

    private native void ZIDL_SBX(long j16, long j17, String str);

    private native void ZIDL_SCX(long j16, long j17);

    private native void ZIDL_SX(long j16, long j17);

    private native void ZIDL_TBX(long j16, long j17);

    private native void ZIDL_TCX(long j16, long j17);

    private native void ZIDL_TX(long j16, long j17, byte[] bArr);

    private native void ZIDL_UBX(long j16, long j17, boolean z16);

    private native void ZIDL_UCX(long j16, long j17);

    private native void ZIDL_UX(long j16, long j17);

    private native void ZIDL_VBX(long j16, long j17, boolean z16);

    private native void ZIDL_VCX(long j16, long j17, boolean z16);

    private native void ZIDL_VX(long j16, long j17, byte[] bArr);

    private native void ZIDL_WBX(long j16, long j17, boolean z16);

    private native void ZIDL_WCX(long j16, long j17);

    private native void ZIDL_WX(long j16, long j17);

    private native void ZIDL_XBX(long j16, long j17, boolean z16);

    private native void ZIDL_XCX(long j16, long j17);

    private native void ZIDL_XX(long j16, long j17, boolean z16);

    private native void ZIDL_YBX(long j16, long j17, boolean z16);

    private native void ZIDL_YX(long j16, long j17, boolean z16);

    private native void ZIDL_ZBX(long j16, long j17, boolean z16);

    private native void ZIDL_ZX(long j16, long j17);

    public void A0(long j16, de4.u uVar) {
        ZIDL_BX(this.nativeHandler, j16, uVar.toByteArrayOrNull());
    }

    public void B0(long j16, long j17) {
        ZIDL_PX(this.nativeHandler, j16, j17);
    }

    public void C0(long j16, de4.b0 b0Var) {
        ZIDL_PBX(this.nativeHandler, j16, b0Var.f210634d);
    }

    public void D0(long j16, long j17, long j18, long j19, long j26, long j27) {
        ZIDL_KCX(this.nativeHandler, j16, j17, j18, j19, j26, j27);
    }

    public void E0(long j16, boolean z16) {
        ZIDL_VCX(this.nativeHandler, j16, z16);
    }

    public void F0(long j16, String str) {
        ZIDL_SBX(this.nativeHandler, j16, str);
    }

    public void G0(long j16, de4.a0 a0Var) {
        ZIDL_AX(this.nativeHandler, j16, a0Var.toByteArrayOrNull());
    }

    public void H0(long j16, b bVar) {
        ZIDL_VX(this.nativeHandler, j16, bVar.toByteArrayOrNull());
    }

    public void I0(long j16, int i16) {
        ZIDL_QBX(this.nativeHandler, j16, i16);
    }

    public void J0(long j16) {
        ZIDL_ECX(this.nativeHandler, j16);
    }

    public void K0(long j16) {
        ZIDL_HCX(this.nativeHandler, j16);
    }

    public void L0(long j16) {
        ZIDL_FCX(this.nativeHandler, j16);
    }

    public void M0(long j16) {
        ZIDL_GCX(this.nativeHandler, j16);
    }

    public void N0(long j16, boolean z16) {
        ZIDL_YBX(this.nativeHandler, j16, z16);
    }

    public void O0(long j16, boolean z16) {
        ZIDL_MX(this.nativeHandler, j16, z16);
    }

    public void P0(long j16, boolean z16) {
        ZIDL_VBX(this.nativeHandler, j16, z16);
    }

    public void Q0(long j16, boolean z16) {
        ZIDL_ACX(this.nativeHandler, j16, z16);
    }

    public void R0(long j16) {
        ZIDL_BCX(this.nativeHandler, j16);
    }

    public void S0(long j16, boolean z16) {
        ZIDL_NX(this.nativeHandler, j16, z16);
    }

    public void T0(long j16) {
        ZIDL_WCX(this.nativeHandler, j16);
    }

    public void U0(long j16) {
        ZIDL_SCX(this.nativeHandler, j16);
    }

    public void V0(long j16) {
        ZIDL_RCX(this.nativeHandler, j16);
    }

    public void W0(long j16) {
        ZIDL_PCX(this.nativeHandler, j16);
    }

    public void X0(long j16) {
        ZIDL_UCX(this.nativeHandler, j16);
    }

    public void Y0(long j16) {
        ZIDL_QCX(this.nativeHandler, j16);
    }

    public void Z0(long j16, de4.a aVar) {
        ZIDL_DX(this.nativeHandler, j16, aVar.toByteArrayOrNull());
    }

    public void ZIDL_ABV(long j16, int i16) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new f2(i16, null), 3, null);
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).f1(j16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_ACV(long r4) {
        /*
            r3 = this;
            com.tencent.mm.plugin.voipmp.platform.l r0 = r3.f167236a
            s85.i2 r0 = (s85.i2) r0
            r0.getClass()
            s85.a r0 = s85.i2.f353906c
            if (r0 == 0) goto L31
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_voip_virtual_background_gpu_rating
            r2 = 40
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r1, r2)
            um0.j r1 = um0.n.f374270d
            int r1 = r1.f()
            if (r1 <= r0) goto L31
            um0.g r0 = um0.i.f374260a
            java.lang.String r1 = "GL_OES_EGL_image_external_essl3"
            boolean r0 = r0.d(r1)
            if (r0 == 0) goto L31
            r0 = 1
            goto L32
        L31:
            r0 = 0
        L32:
            com.tencent.mm.plugin.voipmp.platform.k r1 = s85.i2.f353905b
            if (r1 == 0) goto L3b
            com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB r1 = (com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB) r1
            r1.Q0(r4, r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB.ZIDL_ACV(long):void");
    }

    public void ZIDL_AV(long j16, String str) throws NoSuchAlgorithmException {
        de4.a0 a0Var;
        ((i2) this.f167236a).getClass();
        if (i2.f353906c != null) {
            String strS = w1.s();
            boolean zB = kotlin.jvm.internal.o.b(str, w1.d());
            de4.k kVar = de4.k.MP_MALE;
            de4.k kVar2 = de4.k.MP_FEMALE;
            de4.k kVar3 = de4.k.MP_UNKOWN;
            boolean z16 = false;
            if (!zB || strS == null || str == null) {
                ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
                x1.c(str);
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                if (d3VarN == null) {
                    de4.a0 a0Var2 = new de4.a0();
                    a0Var2.f210616f = "";
                    boolean[] zArr = a0Var2.f210620m;
                    zArr[3] = true;
                    a0Var2.f210617g = kVar3;
                    zArr[4] = true;
                    a0Var2.f210614d = str;
                    zArr[1] = true;
                    a0Var2.f210619i = "";
                    zArr[6] = true;
                    a0Var2.f210615e = "";
                    zArr[2] = true;
                    a0Var2.f210618h = false;
                    zArr[5] = true;
                    a0Var = a0Var2;
                } else {
                    int i16 = d3VarN.I;
                    if (i16 == 2) {
                        kVar = kVar2;
                    } else if (i16 != 1) {
                        kVar = kVar3;
                    }
                    ((o53.a) ((u0) bv4.n0.c(u0.class))).getClass();
                    String strC = x1.c(str);
                    if (strC == null && (strC = d3VarN.l2()) == null) {
                        strC = d3VarN.S0();
                    }
                    ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
                    String strG = b1.da().g(str, true);
                    de4.a0 a0Var3 = new de4.a0();
                    a0Var3.f210616f = strC;
                    boolean[] zArr2 = a0Var3.f210620m;
                    zArr2[3] = true;
                    a0Var3.f210617g = kVar;
                    zArr2[4] = true;
                    a0Var3.f210614d = str;
                    zArr2[1] = true;
                    a0Var3.f210619i = vx0.g.a(d3VarN);
                    zArr2[6] = true;
                    String strI = w6.i(strG, false);
                    a0Var3.f210615e = strI != null ? strI : "";
                    zArr2[2] = true;
                    if (d3.d4(d3VarN.h1()) && d3VarN.B1 != 0) {
                        z16 = true;
                    }
                    a0Var3.f210618h = z16;
                    zArr2[5] = true;
                    a0Var = a0Var3;
                }
            } else {
                d3 d3VarH = w1.h();
                int i17 = d3VarH != null ? d3VarH.I : 0;
                if (i17 != 1) {
                    kVar = i17 != 2 ? kVar3 : kVar2;
                }
                a0Var = new de4.a0();
                a0Var.f210616f = strS;
                boolean[] zArr3 = a0Var.f210620m;
                zArr3[3] = true;
                a0Var.f210617g = kVar;
                zArr3[4] = true;
                a0Var.f210614d = strS;
                zArr3[1] = true;
                ((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).getClass();
                a0Var.f210615e = com.tencent.mm.modelavatar.g.c(strS, true, false);
                zArr3[2] = true;
                if (d3.d4(w1.h().h1()) && w1.h().B1 != 0) {
                    z16 = true;
                }
                a0Var.f210618h = z16;
                zArr3[5] = true;
            }
        } else {
            a0Var = null;
        }
        k kVar4 = i2.f353905b;
        if (kVar4 != null) {
            ((ZIDL_DVO6HrxwB) kVar4).G0(j16, a0Var);
        }
    }

    public void ZIDL_BBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.p();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).v0(j16);
        }
    }

    public void ZIDL_BCV(long j16, String str, int i16) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.J(str, tVarA);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).R0(j16);
        }
    }

    public void ZIDL_BV(long j16) {
        ((i2) this.f167236a).getClass();
        de4.u uVar = null;
        if (i2.f353906c != null) {
            Object systemService = a3.f181960a.getSystemService("window");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int i16 = point.x;
            int i17 = point.y;
            m2.j("MicroMsg.VoIPMP.BaseCoreService", "Real screen size: " + i16 + 'x' + i17, null);
            int i18 = i16 < i17 ? i17 : i16;
            if (i16 > i17) {
                i16 = i17;
            }
            Size size = new Size(i18, i16);
            de4.u uVar2 = new de4.u();
            uVar2.f210768d = size.getWidth();
            boolean[] zArr = uVar2.f210770f;
            zArr[1] = true;
            uVar2.f210769e = size.getHeight();
            zArr[2] = true;
            uVar = uVar2;
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).A0(j16, uVar);
        }
    }

    public void ZIDL_CBV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.W(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).d1(j16);
        }
    }

    public void ZIDL_CCV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.c0(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).j1(j16);
        }
    }

    public void ZIDL_CV(long j16, int i16, ByteBuffer byteBuffer, int i17, int i18, int i19, int i26) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.U(i16, byteBuffer, i17, i18, i19, i26);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).b1(j16);
        }
    }

    public void ZIDL_DBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.V();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).c1(j16);
        }
    }

    public void ZIDL_DCV(long j16) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new g2(null), 3, null);
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).g1(j16);
        }
    }

    public void ZIDL_DV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        de4.a aVarR = aVar != null ? aVar.R() : null;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).Z0(j16, aVarR);
        }
    }

    public void ZIDL_EBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.l();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).r0(j16);
        }
    }

    public void ZIDL_ECV(long j16, String str, boolean z16, int i16, int i17, int i18, long j17, int i19, int i26, int i27) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.A(str, z16, i16, i17, i18, j17, i19);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).J0(j16);
        }
    }

    public void ZIDL_EV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        ArrayList arrayListR = aVar != null ? aVar.r() : null;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).x0(j16, arrayListR);
        }
    }

    public void ZIDL_FBV(long j16, String str, int i16, boolean z16) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.o(str, tVarA, z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).u0(j16);
        }
    }

    public void ZIDL_FCV(long j16, String str, String str2, boolean z16, int i16, long j17) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.C(str, str2, z16, i16, j17);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).L0(j16);
        }
    }

    public void ZIDL_FV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        de4.e eVarS = aVar != null ? aVar.s() : null;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).y0(j16, eVarS);
        }
    }

    public void ZIDL_GBV(long j16, String str) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new b2(str, j16, null), 3, null);
    }

    public void ZIDL_GCV(long j16, String str, int i16, int i17) {
        String string;
        de4.t tVarA = de4.t.a(i16);
        de4.w wVar = i17 != 1 ? i17 != 2 ? i17 != 3 ? null : de4.w.SHUTDOWN_CODE_WEAK_NET_BROKEN : de4.w.SHUTDOWN_CODE_CRASH : de4.w.SHUTDOWN_CODE_OTHER_APP_BROKEN;
        ((i2) this.f167236a).getClass();
        if (((s95.o) bv4.n0.c(s95.o.class)).E8() && str != null) {
            int i18 = wVar == null ? -1 : y1.f354024a[wVar.ordinal()];
            if (i18 == 1) {
                string = a3.f181960a.getString(R.string.f49223ob4);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (i18 == 2) {
                string = a3.f181960a.getString(R.string.ka8);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            } else if (i18 != 3) {
                string = "";
            } else {
                string = a3.f181960a.getString(R.string.ka7);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            c2.b(str, string, tVarA == de4.t.MP_ROOM_TYPE_VIDEO, 0L, wVar != null ? wVar.ordinal() : 1);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).M0(j16);
        }
    }

    public void ZIDL_GV(long j16, byte[] bArr) {
        de4.e eVar = (de4.e) ZidlUtil.mmpbUnSerialize(de4.e.f210660i, bArr);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zM = aVar != null ? aVar.m(eVar) : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).s0(j16, zM);
        }
    }

    public void ZIDL_HBV(long j16, String str, int i16, boolean z16) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.n0(str, tVarA, z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).q1(j16);
        }
    }

    public void ZIDL_HCV(long j16, String str, boolean z16, String str2, long j17, long j18) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.B(str, z16, str2, j17, j18);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).K0(j16);
        }
    }

    public void ZIDL_HV(long j16, int i16) {
        de4.g gVar = i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? null : de4.g.CALLING_CALLER : de4.g.CALLING_CALLEE : de4.g.RINGING_CALLER : de4.g.RINGING_CALLEE;
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.t0(gVar);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).w1(j16);
        }
    }

    public void ZIDL_IBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.b0();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).i1(j16);
        }
    }

    public void ZIDL_ICV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.k();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).q0(j16);
        }
    }

    public void ZIDL_IV(long j16, boolean z16, int i16, int i17, int i18) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zK0 = aVar != null ? aVar.k0(z16, i16, i17, i18) : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).n1(j16, zK0);
        }
    }

    public void ZIDL_JBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.r0();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).u1(j16);
        }
    }

    public void ZIDL_JCV(long j16, String[] strArr) {
        ArrayList<String> arrayListStringArrayToList = ZidlUtil.stringArrayToList(strArr);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.d(arrayListStringArrayToList);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).j0(j16);
        }
    }

    public void ZIDL_JV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zO0 = aVar != null ? aVar.o0() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).r1(j16, zO0);
        }
    }

    public void ZIDL_KBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.q0();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).t1(j16);
        }
    }

    public void ZIDL_KCV(long j16) {
        s85.f fVar;
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar == null || (fVar = aVar.u()) == null) {
            fVar = new s85.f(0, 0, 0, 0, 0);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).D0(j16, fVar.f353889e, fVar.f353885a, fVar.f353886b, fVar.f353887c, fVar.f353888d);
        }
    }

    public void ZIDL_KV(long j16, int i16, int i17, int i18, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zL0 = aVar != null ? aVar.l0(i16, i17, i18, z16) : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).o1(j16, zL0);
        }
    }

    public void ZIDL_LBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.X();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).e1(j16);
        }
    }

    public void ZIDL_LCV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.q();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).w0(j16, 0L);
        }
    }

    public void ZIDL_LV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zP0 = aVar != null ? aVar.p0() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).s1(j16, zP0);
        }
    }

    public void ZIDL_MBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.a0();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).h1(j16);
        }
    }

    public long ZIDL_MC() {
        ((i2) this.f167236a).getClass();
        if (!a3.q()) {
            return kc.b();
        }
        try {
            return kc.c();
        } catch (Exception unused) {
            return -1L;
        }
    }

    public void ZIDL_MV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zP0 = aVar != null ? aVar.p0() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).O0(j16, zP0);
        }
    }

    public void ZIDL_NBV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.n(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).t0(j16);
        }
    }

    public String ZIDL_NC() {
        ((i2) this.f167236a).getClass();
        return vj0.b.h() + "voip";
    }

    public void ZIDL_NV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zK = aVar != null ? aVar.K() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).S0(j16, zK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0280 A[EDGE_INSN: B:81:0x0280->B:65:0x0280 BREAK  A[LOOP:3: B:55:0x023f->B:84:0x023f], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_OBV(long r24) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB.ZIDL_OBV(long):void");
    }

    public void ZIDL_OC(int i16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.c(i16);
        }
    }

    public void ZIDL_OV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zS0 = aVar != null ? aVar.s0() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).v1(j16, zS0);
        }
    }

    public void ZIDL_PBV(long j16) {
        de4.b0 b0VarA;
        ((i2) this.f167236a).getClass();
        if (i2.f353906c != null) {
            b0VarA = de4.b0.a(z75.u.f442664a.f());
            kotlin.jvm.internal.o.f(b0VarA, "valueOf(...)");
        } else {
            b0VarA = de4.b0.NET_TYPE_4G;
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).C0(j16, b0VarA);
        }
    }

    public void ZIDL_PCV(long j16, int i16, long j17, long j18) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.N(j16, tVarA, j17, j18);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).W0(j16);
        }
    }

    public void ZIDL_PV(long j16, int i16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        long jT = aVar != null ? aVar.t(i16) : 0L;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).B0(j16, jT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_QBV(long r3) {
        /*
            r2 = this;
            com.tencent.mm.plugin.voipmp.platform.l r0 = r2.f167236a
            s85.i2 r0 = (s85.i2) r0
            r0.getClass()
            s85.a r0 = s85.i2.f353906c
            if (r0 == 0) goto L25
            java.lang.Class<lb0.n> r0 = lb0.n.class
            bv4.m r0 = bv4.n0.c(r0)
            lb0.n r0 = (lb0.n) r0
            kb0.r r0 = (kb0.r) r0
            boolean r0 = r0.aa()
            boolean r1 = com.tencent.mm.sdk.platformtools.p5.fa()
            if (r1 == 0) goto L21
            r0 = 1
            goto L26
        L21:
            if (r0 == 0) goto L25
            r0 = 2
            goto L26
        L25:
            r0 = 0
        L26:
            com.tencent.mm.plugin.voipmp.platform.k r1 = s85.i2.f353905b
            if (r1 == 0) goto L2f
            com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB r1 = (com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB) r1
            r1.I0(r3, r0)
        L2f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB.ZIDL_QBV(long):void");
    }

    public void ZIDL_QCV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.Q(j16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).Y0(j16);
        }
    }

    public void ZIDL_QV(long j16, String str) {
        s85.a aVar;
        ((i2) this.f167236a).getClass();
        if (str != null && (aVar = i2.f353906c) != null) {
            aVar.a(str);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).h0(j16);
        }
    }

    public void ZIDL_RBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zG = aVar != null ? aVar.g() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).m0(j16, zG);
        }
    }

    public void ZIDL_RCV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.M();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).V0(j16);
        }
    }

    public void ZIDL_RV(long j16, long j17, long j18) {
        ((i2) this.f167236a).getClass();
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).g0(j16);
        }
    }

    public void ZIDL_SBV(long j16) {
        ((i2) this.f167236a).getClass();
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).F0(j16, "unsupport");
        }
    }

    public void ZIDL_SCV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.L();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).U0(j16);
        }
    }

    public void ZIDL_SV(long j16, int i16, int i17, int i18) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.d0(j16, i16, i17, i18);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).k1(j16);
        }
    }

    public void ZIDL_TBV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.e0(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).l1(j16);
        }
    }

    public void ZIDL_TCV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.S();
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).a1(j16);
        }
    }

    public void ZIDL_TV(long j16, int i16) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new a2(i16, j16, null), 3, null);
    }

    public void ZIDL_UBV(long j16) {
        ((i2) this.f167236a).getClass();
        boolean z16 = false;
        if (i2.f353906c != null && (w1.k() & 137438953472L) == 0) {
            z16 = true;
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).f0(j16, z16);
        }
    }

    public void ZIDL_UCV(long j16) {
        ((i2) this.f167236a).getClass();
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).X0(j16);
        }
    }

    public void ZIDL_UV(long j16, int i16) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new z1(i16, null), 3, null);
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).i0(j16);
        }
    }

    public void ZIDL_VBV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zD = aVar != null ? aVar.D() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).P0(j16, zD);
        }
    }

    public void ZIDL_VCV(long j16) {
        ((i2) this.f167236a).getClass();
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).E0(j16, false);
        }
    }

    public void ZIDL_VV(long j16) {
        b bVar;
        ((i2) this.f167236a).getClass();
        if (i2.f353906c != null) {
            bVar = new b();
            bVar.f167261d = 50.0f;
            boolean[] zArr = bVar.f167267m;
            zArr[1] = true;
            bVar.f167262e = false;
            zArr[2] = true;
            bVar.f167263f = 300.0f;
            zArr[3] = true;
            bVar.f167264g = false;
            zArr[4] = true;
            bVar.f167265h = 50.0f;
            zArr[5] = true;
            bVar.f167266i = 50.0f;
            zArr[6] = true;
        } else {
            bVar = null;
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).H0(j16, bVar);
        }
    }

    public void ZIDL_WBV(long j16, int i16) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zF = aVar != null ? aVar.f(tVarA) : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).k0(j16, zF);
        }
    }

    public void ZIDL_WCV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.P(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).T0(j16);
        }
    }

    public void ZIDL_WV(long j16) {
        ((i2) this.f167236a).getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new h2(null), 3, null);
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).p1(j16);
        }
    }

    public void ZIDL_XBV(long j16) {
        ((i2) this.f167236a).getClass();
        boolean z16 = i2.f353906c != null && (ho.b.q() || com.tencent.mm.app.x.INSTANCE.f51246n);
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).l0(j16, z16);
        }
    }

    public void ZIDL_XCV(long j16, int i16, byte[] bArr) {
        if (i16 == 0 || i16 == 1 || i16 != 2) {
        }
        ((i2) this.f167236a).getClass();
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).x1(j16);
        }
    }

    public void ZIDL_XV(long j16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zJ = aVar != null ? aVar.j() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).o0(j16, zJ);
        }
    }

    public void ZIDL_YBV(long j16) {
        ((i2) this.f167236a).getClass();
        boolean zIsTouchExplorationEnable = i2.f353906c != null ? AccUtil.INSTANCE.isTouchExplorationEnable() : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).N0(j16, zIsTouchExplorationEnable);
        }
    }

    public boolean ZIDL_YC() {
        this.f167236a.getClass();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_YV(long r4) {
        /*
            r3 = this;
            com.tencent.mm.plugin.voipmp.platform.l r0 = r3.f167236a
            s85.i2 r0 = (s85.i2) r0
            r0.getClass()
            s85.a r0 = s85.i2.f353906c
            if (r0 == 0) goto L31
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_voip_virtual_background_gpu_rating
            r2 = 40
            oy1.e r0 = (oy1.e) r0
            int r0 = r0.sa(r1, r2)
            um0.j r1 = um0.n.f374270d
            int r1 = r1.f()
            if (r1 <= r0) goto L31
            um0.g r0 = um0.i.f374260a
            java.lang.String r1 = "GL_OES_EGL_image_external_essl3"
            boolean r0 = r0.d(r1)
            if (r0 == 0) goto L31
            r0 = 1
            goto L32
        L31:
            r0 = 0
        L32:
            com.tencent.mm.plugin.voipmp.platform.k r1 = s85.i2.f353905b
            if (r1 == 0) goto L3b
            com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB r1 = (com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB) r1
            r1.p0(r4, r0)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voipmp.platform.ZIDL_DVO6HrxwB.ZIDL_YV(long):void");
    }

    public void ZIDL_ZBV(long j16, String str, int i16) {
        de4.t tVarA = de4.t.a(i16);
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        boolean zI = aVar != null ? aVar.i(str, tVarA) : false;
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).n0(j16, zI);
        }
    }

    public void ZIDL_ZV(long j16, boolean z16) {
        ((i2) this.f167236a).getClass();
        s85.a aVar = i2.f353906c;
        if (aVar != null) {
            aVar.f0(z16);
        }
        k kVar = i2.f353905b;
        if (kVar != null) {
            ((ZIDL_DVO6HrxwB) kVar).m1(j16);
        }
    }

    public void a1(long j16) {
        ZIDL_TCX(this.nativeHandler, j16);
    }

    public void b1(long j16) {
        ZIDL_CX(this.nativeHandler, j16);
    }

    public void c1(long j16) {
        ZIDL_DBX(this.nativeHandler, j16);
    }

    public void d1(long j16) {
        ZIDL_CBX(this.nativeHandler, j16);
    }

    public void e1(long j16) {
        ZIDL_LBX(this.nativeHandler, j16);
    }

    public void f0(long j16, boolean z16) {
        ZIDL_UBX(this.nativeHandler, j16, z16);
    }

    public void f1(long j16) {
        ZIDL_ABX(this.nativeHandler, j16);
    }

    public void g0(long j16) {
        ZIDL_RX(this.nativeHandler, j16);
    }

    public void g1(long j16) {
        ZIDL_DCX(this.nativeHandler, j16);
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.k
    public void h(long j16, de4.z zVar) {
        ZIDL_TX(this.nativeHandler, j16, zVar.toByteArrayOrNull());
    }

    public void h0(long j16) {
        ZIDL_QX(this.nativeHandler, j16);
    }

    public void h1(long j16) {
        ZIDL_MBX(this.nativeHandler, j16);
    }

    public void i0(long j16) {
        ZIDL_UX(this.nativeHandler, j16);
    }

    public void i1(long j16) {
        ZIDL_IBX(this.nativeHandler, j16);
    }

    public void j0(long j16) {
        ZIDL_JCX(this.nativeHandler, j16);
    }

    public void j1(long j16) {
        ZIDL_CCX(this.nativeHandler, j16);
    }

    public void k0(long j16, boolean z16) {
        ZIDL_WBX(this.nativeHandler, j16, z16);
    }

    public void k1(long j16) {
        ZIDL_SX(this.nativeHandler, j16);
    }

    public void l0(long j16, boolean z16) {
        ZIDL_XBX(this.nativeHandler, j16, z16);
    }

    public void l1(long j16) {
        ZIDL_TBX(this.nativeHandler, j16);
    }

    public void m0(long j16, boolean z16) {
        ZIDL_RBX(this.nativeHandler, j16, z16);
    }

    public void m1(long j16) {
        ZIDL_ZX(this.nativeHandler, j16);
    }

    public void n0(long j16, boolean z16) {
        ZIDL_ZBX(this.nativeHandler, j16, z16);
    }

    public void n1(long j16, boolean z16) {
        ZIDL_IX(this.nativeHandler, j16, z16);
    }

    public void o0(long j16, boolean z16) {
        ZIDL_XX(this.nativeHandler, j16, z16);
    }

    public void o1(long j16, boolean z16) {
        ZIDL_KX(this.nativeHandler, j16, z16);
    }

    public void p0(long j16, boolean z16) {
        ZIDL_YX(this.nativeHandler, j16, z16);
    }

    public void p1(long j16) {
        ZIDL_WX(this.nativeHandler, j16);
    }

    @Override // com.tencent.mm.plugin.voipmp.platform.k
    public void q(long j16, de4.r rVar) {
        ZIDL_GBX(this.nativeHandler, j16, rVar.toByteArrayOrNull());
    }

    public void q0(long j16) {
        ZIDL_ICX(this.nativeHandler, j16);
    }

    public void q1(long j16) {
        ZIDL_HBX(this.nativeHandler, j16);
    }

    public void r0(long j16) {
        ZIDL_EBX(this.nativeHandler, j16);
    }

    public void r1(long j16, boolean z16) {
        ZIDL_JX(this.nativeHandler, j16, z16);
    }

    public void s0(long j16, boolean z16) {
        ZIDL_GX(this.nativeHandler, j16, z16);
    }

    public void s1(long j16, boolean z16) {
        ZIDL_LX(this.nativeHandler, j16, z16);
    }

    public void t0(long j16) {
        ZIDL_NBX(this.nativeHandler, j16);
    }

    public void t1(long j16) {
        ZIDL_KBX(this.nativeHandler, j16);
    }

    public void u0(long j16) {
        ZIDL_FBX(this.nativeHandler, j16);
    }

    public void u1(long j16) {
        ZIDL_JBX(this.nativeHandler, j16);
    }

    public void v0(long j16) {
        ZIDL_BBX(this.nativeHandler, j16);
    }

    public void v1(long j16, boolean z16) {
        ZIDL_OX(this.nativeHandler, j16, z16);
    }

    public void w0(long j16, long j17) {
        ZIDL_LCX(this.nativeHandler, j16, j17);
    }

    public void w1(long j16) {
        ZIDL_HX(this.nativeHandler, j16);
    }

    public void x0(long j16, ArrayList arrayList) {
        ZIDL_EX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    public void x1(long j16) {
        ZIDL_XCX(this.nativeHandler, j16);
    }

    public void y0(long j16, de4.e eVar) {
        ZIDL_FX(this.nativeHandler, j16, eVar.toByteArrayOrNull());
    }

    public void z0(long j16, a aVar) {
        ZIDL_OBX(this.nativeHandler, j16, aVar.toByteArrayOrNull());
    }
}
