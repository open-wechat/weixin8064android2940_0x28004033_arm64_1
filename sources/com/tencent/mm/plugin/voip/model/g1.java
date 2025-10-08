package com.tencent.mm.plugin.voip.model;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Debug;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.shadow.dynamic.host.FailedException;
import com.tencent.wxmm.v2helper;
import io.flutter.embedding.android.KeyboardMap;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import tq4.lf;
import tw4.u7;
import wq4.ez2;
import wq4.gp6;
import wq4.hp6;
import wq4.nh5;
import wq4.oo6;
import wq4.op6;
import wq4.sq6;
import wq4.vj6;
import wq4.vq6;
import wq4.vz5;
import wq4.yh4;

/* loaded from: classes13.dex */
public class g1 {
    public final i1 A;
    public final j3 B;
    public int L;
    public VoipScoreState O;
    public final q3 U;
    public de5.c V;
    public int W;
    public boolean X;
    public double Y;
    public final e4 Z;

    /* renamed from: a0 */
    public c1 f166455a0;

    /* renamed from: x */
    public final v2protocal f166478x;

    /* renamed from: a */
    public int f166454a = 1;

    /* renamed from: b */
    public int f166456b = 1;

    /* renamed from: c */
    public boolean f166457c = false;

    /* renamed from: d */
    public boolean f166458d = false;

    /* renamed from: e */
    public boolean f166459e = false;

    /* renamed from: f */
    public boolean f166460f = false;

    /* renamed from: g */
    public boolean f166461g = false;

    /* renamed from: h */
    public boolean f166462h = false;

    /* renamed from: i */
    public boolean f166463i = false;

    /* renamed from: j */
    public boolean f166464j = false;

    /* renamed from: k */
    public boolean f166465k = false;

    /* renamed from: l */
    public final vz5 f166466l = new vz5();

    /* renamed from: m */
    public int f166467m = 0;

    /* renamed from: n */
    public long f166468n = 0;

    /* renamed from: o */
    public long f166469o = 0;

    /* renamed from: p */
    public int f166470p = 0;

    /* renamed from: q */
    public int f166471q = 0;

    /* renamed from: r */
    public int f166472r = 10;

    /* renamed from: s */
    public int f166473s = -1;

    /* renamed from: t */
    public int f166474t = -1;

    /* renamed from: u */
    public int f166475u = -1;

    /* renamed from: v */
    public int f166476v = -1;

    /* renamed from: w */
    public int f166477w = -1;

    /* renamed from: y */
    public Context f166479y = null;

    /* renamed from: z */
    public l3 f166480z = l3.C0;
    public byte[] C = null;
    public op6 D = null;
    public boolean E = false;
    public boolean F = false;
    public int G = 0;
    public boolean H = false;
    public int I = 0;

    /* renamed from: J */
    public int f166453J = 0;
    public int K = 0;
    public boolean M = false;
    public boolean N = true;
    public Network P = null;
    public ConnectivityManager.NetworkCallback Q = null;
    public final LinkedList R = new LinkedList();
    public int S = 0;
    public final e4 T = new e4(Looper.getMainLooper(), (d4) new q0(this), true);

    public g1() {
        this.A = null;
        this.L = 0;
        v0 v0Var = new v0(this, Looper.getMainLooper());
        this.U = v0Var;
        this.V = null;
        this.W = 0;
        this.X = false;
        this.Y = 0.0d;
        this.Z = new e4(Looper.getMainLooper(), (d4) new o0(this), false);
        this.f166455a0 = null;
        v2protocal v2protocalVar = new v2protocal(v0Var);
        this.f166478x = v2protocalVar;
        i1 i1Var = new i1(this);
        this.A = i1Var;
        i1Var.f166565v = v2protocalVar.f166841t;
        this.B = new j3(this);
        this.L = 0;
        this.O = new VoipScoreState();
    }

    public static double l(byte[] bArr) {
        return Double.longBitsToDouble((((((((((((((bArr[0] & 255) | (bArr[1] << 8)) & 65535) | (bArr[2] << 16)) & 16777215) | (bArr[3] << 24)) & KeyboardMap.kValueMask) | (bArr[4] << 32)) & 1099511627775L) | (bArr[5] << 40)) & 281474976710655L) | (bArr[6] << 48)) & 72057594037927935L) | (bArr[7] << 56));
    }

    public final void A(int i16) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i16);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "setHWDecoderReadyStatus, iHWDecoderReady: " + i16 + ", ret: " + this.f166478x.setAppCmd(122, byteBufferAllocate.array(), 4));
    }

    public void B() throws Throwable {
        int iA = vn.r.a();
        boolean z16 = false;
        boolean z17 = (iA & 1024) != 0;
        int i16 = (iA >> 12) & 15;
        int i17 = iA & 255;
        int i18 = Build.VERSION.SDK_INT;
        long jG = (vi.d.g(com.tencent.mm.sdk.platformtools.a3.f181960a) / 1024) / 1024;
        boolean z18 = i16 >= ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_beauty_cpu_core_num_threshold, 4);
        boolean z19 = i17 >= ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_beauty_cpu_freq_threshold, 45);
        boolean z26 = i18 >= ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_beauty_sdkint_threadshold, 23);
        boolean z27 = jG >= ((long) ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_beauty_totalmem_threshold, 4096));
        double dA = vi.d.a();
        Debug.MemoryInfo memoryInfoB = vi.d.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "checkVoipBeautyLocalConfig, cpuFlags:%s, isNeon:%s, nCores:%s, nFreq:%s, sdkInt:%s, totalMemMB:%s, coreNumCheck:%s, freqCheck:%s, sdkIntCheck:%s, totalMemMBCheck:%s, cpuRate:%s, dalvikPss:%s, nativePss:%s", Integer.valueOf(iA), Boolean.valueOf(z17), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), Long.valueOf(jG), Boolean.valueOf(z18), Boolean.valueOf(z19), Boolean.valueOf(z26), Boolean.valueOf(z27), Double.valueOf(dA), Integer.valueOf(memoryInfoB.dalvikPss), Integer.valueOf(memoryInfoB.nativePss));
        if (z17 && z18 && z19 && z26 && z27) {
            z16 = true;
        }
        if (z16) {
            v2protocal.f();
        }
        vn.e eVar = vn.v1.f384934b;
        int i19 = eVar.K;
        int i26 = eVar.L;
        int i27 = 1 & (this.f166478x.E >> 15);
        nd4.b0 b0Var = nd4.b0.f310384a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "hseasun: voipSTFilterSvrCfg:" + i27 + " voipSTFilterWhiteList:" + i19 + " voipSTFilterBlackList:" + i26 + " voipSTFilterFlag:%d 0 xSettingEnableSTFitler:" + Boolean.FALSE, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(boolean r9) {
        /*
            r8 = this;
            nd4.b0 r0 = nd4.b0.f310384a
            v55.c1 r0 = v55.c1.f378898a
            v55.y r1 = v55.y.RepairerConfig_VOIP_RemoteRenderSharpen_Int
            r2 = -1
            int r3 = r0.i(r1, r2)
            java.lang.Class<iw1.e0> r4 = iw1.e0.class
            r5 = 0
            if (r3 == r2) goto L15
            int r0 = r0.i(r1, r2)
            goto L5f
        L15:
            vn.e r0 = vn.v1.f384934b
            int r0 = r0.P
            r1 = 1
            if (r0 == r1) goto L5e
            boolean r0 = com.tencent.mm.plugin.voip.model.v2protocal.f()
            um0.j r2 = um0.n.f374270d
            int r2 = r2.f()
            bv4.m r3 = bv4.n0.c(r4)
            iw1.e0 r3 = (iw1.e0) r3
            iw1.d0 r6 = iw1.d0.clicfg_voip_sharpen_gpu_score_android
            r7 = 80
            oy1.e r3 = (oy1.e) r3
            int r3 = r3.sa(r6, r7)
            if (r2 < r3) goto L3a
            r2 = r1
            goto L3b
        L3a:
            r2 = r5
        L3b:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r6}
            java.lang.String r6 = "MicroMsg.VoipRendererHelper"
            java.lang.String r7 = "checkRendererSharpenLocalConfig, localCheck:%s, gpuCheck:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r3)
            if (r0 == 0) goto L53
            if (r2 == 0) goto L53
            goto L54
        L53:
            r1 = r5
        L54:
            if (r1 == 0) goto L5e
            if (r9 == 0) goto L5b
            r0 = 25
            goto L5f
        L5b:
            r0 = 20
            goto L5f
        L5e:
            r0 = r5
        L5f:
            bv4.m r1 = bv4.n0.c(r4)
            iw1.e0 r1 = (iw1.e0) r1
            iw1.d0 r2 = iw1.d0.clicfg_voip_sharpen_1080p_android
            oy1.e r1 = (oy1.e) r1
            int r1 = r1.sa(r2, r5)
            if (r0 <= 0) goto L7b
            com.tencent.mm.plugin.voip.model.l3 r2 = r8.f166480z
            if (r2 == 0) goto L7b
            r2.M(r0)
            com.tencent.mm.plugin.voip.model.l3 r2 = r8.f166480z
            r2.D(r1)
        L7b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "sifeng: voipSharpenFilterFlag:"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r3 = " isRemoteBeautyOpened:"
            r2.append(r3)
            r2.append(r9)
            java.lang.String r9 = " voipSharpenFilter1080p:"
            r2.append(r9)
            r2.append(r1)
            java.lang.String r9 = r2.toString()
            r2 = 0
            java.lang.String r3 = "MicroMsg.Voip.VoipContext"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r9, r2)
            com.tencent.mm.plugin.voip.model.v2protocal r9 = r8.f166478x
            r9.f166855x1 = r0
            r9.f166858y1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.voip.model.g1.C(boolean):void");
    }

    public void D(int i16) {
        if (i16 == this.f166454a) {
            return;
        }
        if (i16 == 4) {
            this.Z.c(60000L, 60000L);
        }
        this.f166454a = i16;
    }

    public void E(boolean z16) {
        this.X = z16;
        l3 l3Var = this.f166480z;
        if (l3Var != null) {
            l3Var.z(z16);
        }
    }

    public final void F() {
        if (!r() && !q()) {
            n();
            return;
        }
        if (this.V != null) {
            n();
            return;
        }
        this.W = 0;
        this.V = ((rd5.t0) rd5.t0.f344539d).d(new x0(this), 200L, 200L);
    }

    public void G(f1 f1Var) {
        int i16 = this.f166454a;
        if (i16 != 2 && i16 != 3 && i16 != 4) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "startConnectRelay status fail, status:" + this.f166454a);
        } else {
            if (this.f166457c) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "can not startConnectRelay again");
                return;
            }
            e1 e1Var = new e1(this, null);
            e1Var.f166388g = new z0(this, f1Var);
            ((rd5.t0) rd5.t0.f344539d).g(e1Var);
        }
    }

    public void H() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "stop repeat voip sync", null);
        this.T.d();
    }

    public void I(int i16, boolean z16) {
        if (8 != i16 && 9 != i16) {
            this.f166473s = i16;
            this.f166474t = i16;
        }
        if (z16) {
            j3 j3Var = this.B;
            j3Var.getClass();
            byte[] bArr = new byte[4];
            for (int i17 = 0; i17 < 4; i17++) {
                bArr[i17] = (byte) (i16 >>> (i17 * 8));
            }
            nh5 nh5Var = new nh5();
            nh5Var.d(bArr);
            nh5 nh5Var2 = new nh5();
            try {
                nh5Var2.d(nh5Var.toByteArray());
                gp6 gp6Var = new gp6();
                gp6Var.f400141d = 3;
                gp6Var.f400142e = nh5Var2;
                gp6Var.f400143f = nt0.w1.s();
                hp6 hp6Var = new hp6();
                hp6Var.f400954d = 1;
                hp6Var.f400955e.add(gp6Var);
                j3Var.a(hp6Var, false, 4);
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Voip.VoipSyncHandle", e16, "", new Object[0]);
            }
        }
    }

    public void J() {
        v2protocal v2protocalVar = this.f166478x;
        boolean z16 = !x8.M0(v2protocalVar.f166847v);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "channel:try start connect, hasRemotePid:" + z16 + ",mStatus:" + this.f166454a + ",isPreConnect:" + this.f166464j + ",isRemoteAccepted:" + this.f166460f + ",isLocalAccept:" + this.f166461g);
        v2protocalVar.Q1.f166676m = 7;
        if (z16) {
            int i16 = this.f166454a;
            if (i16 == 4 || i16 == 5 || i16 == 6 || ((i16 == 2 && this.f166464j) || (i16 == 3 && this.f166464j))) {
                if (i16 != 2 && i16 != 3 && i16 != 4 && i16 != 5 && i16 != 6) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "startConnect status fail, status:" + this.f166454a);
                } else {
                    if (!this.f166460f && !this.f166461g) {
                        if (!this.f166464j || this.f166457c) {
                            return;
                        }
                        G(new m0(this));
                        return;
                    }
                    if (!this.f166457c) {
                        G(new n0(this));
                    } else {
                        x3.h(new a1(this));
                        x3.h(new b1(this));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v146 */
    /* JADX WARN: Type inference failed for: r0v147, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v221 */
    public void K() {
        boolean z16;
        ez2 ez2Var;
        int i16;
        int i17;
        int i18;
        int i19;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "tryStartTalk: try start talk");
        if (!this.f166462h || !this.f166459e) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "tryStartTalk: fail isCanSendData " + this.f166462h + ", isChannelConnectedSuccess " + this.f166459e);
            return;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "Voip tryStartTalk, channel setActive");
        this.f166478x.setActive();
        if (this.f166465k) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "tryStartTalk: engine already started, isEngineStarted " + this.f166465k);
            return;
        }
        v2protocal v2protocalVar = this.f166478x;
        v2protocalVar.setSvrConfig(FailedException.ERROR_PLUGIN_PROCESS_LOADER_NOT_LOADED, 0, 0, v2protocalVar.f166816k1, 0, 0, 0, 0, null);
        v2protocal v2protocalVar2 = this.f166478x;
        v2protocalVar2.setSvrConfig(3012, 0, 0, v2protocalVar2.E, 0, 0, 0, 0, null);
        v2protocal v2protocalVar3 = this.f166478x;
        long j16 = v2protocalVar3.F;
        v2protocalVar3.setSvrConfig(3016, 0, 0, (int) (KeyboardMap.kValueMask & j16), (int) (j16 >> 32), 0, 0, 0, null);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "bothSideGeneralSwitch = " + this.f166478x.f166816k1 + " SwitchFlag = " + this.f166478x.E + " SwitchFlagExt = " + this.f166478x.F);
        int i26 = ((int) ((this.f166478x.F & KeyboardMap.kValueMask) & 256)) >> 8;
        StringBuilder sb6 = new StringBuilder("background analysis opensl_flag=");
        sb6.append(i26);
        nd4.d0.c("MicroMsg.Voip.VoipContext", sb6.toString());
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_opensles_devicecfg, 0);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "x experiment opensles_devicecfg(flag)=" + iSa);
        try {
            lf0.g gVar = new lf0.g(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ca(iw1.c0.clicfg_voip_opensles_params, "{\"slparamsflag\":0,\"slplaynativefs\":44100,\"slplaypcmformat\":16,\"slplaychannel\":1,\"slrecnativefs\":16000}"));
            int iIntValue = ((Integer) gVar.get("slparamsflag")).intValue();
            if (iIntValue == 1) {
                int iIntValue2 = ((Integer) gVar.get("slplaynativefs")).intValue();
                int iIntValue3 = ((Integer) gVar.get("slplaypcmformat")).intValue();
                int iIntValue4 = ((Integer) gVar.get("slplaychannel")).intValue();
                int iIntValue5 = ((Integer) gVar.get("slrecnativefs")).intValue();
                nd4.d0.c("MicroMsg.Voip.VoipContext", "x json slparamsflag=" + iIntValue + ", slplaynativefs=" + iIntValue2 + ", slplaypcmformat=" + iIntValue3 + ", slplaychannel=" + iIntValue4 + ", slrecnativefs=" + iIntValue5);
                this.A.f(iIntValue2, iIntValue3, iIntValue4, iIntValue5);
            } else {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "x json slparamsflag=" + iIntValue);
            }
        } catch (Exception e16) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "x json openslesparams failed" + e16);
        }
        if (i26 == 1 && iSa == 0) {
            i1 i1Var = this.A;
            i1Var.B = 1;
            nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, setOpenslFlag=" + i1Var.B);
        } else {
            i1 i1Var2 = this.A;
            i1Var2.B = 0;
            nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, setOpenslFlag=" + i1Var2.B);
        }
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_frmidx_extension, -1);
        if (iSa2 > 0) {
            this.f166478x.setSvrConfig(3015, iSa2, 0, 0, 0, 0, 0, 0, null);
        }
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_video_vcodec2mix, -1);
        int i27 = iSa3 > 0 ? (iSa3 & 3) | 0 : 0;
        if (i27 >= 0) {
            this.f166478x.setSvrConfig(3017, i27, 0, 0, 0, 0, 0, 0, null);
        }
        this.f166478x.setSvrConfig(3014, 1, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_video_arq, -1), 1, 0, 0, 0, 0, null);
        this.f166478x.setSvrConfig(3019, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_playcontrol_android, 0), 0, 0, 0, 0, 0, 0, null);
        this.f166478x.setSvrConfig(3020, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_playcontrol_maxframenumber_android, 0), 0, 0, 0, 0, 0, 0, null);
        this.f166478x.setSvrConfig(3021, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_voip_playcontrol_minframenumber_android, 1), 0, 0, 0, 0, 0, 0, null);
        byte[] bArr = this.f166478x.G;
        if (bArr != null) {
            if (bArr.length < 12 || (i19 = ByteBuffer.wrap(bArr, 8, 4).getInt()) <= 0) {
                i17 = 4;
            } else {
                int i28 = (i19 / 10000000) % 10;
                int i29 = (i19 / 1000000) % 10;
                int i36 = (i19 / 10000) % 100;
                int i37 = i19 % 10000;
                nd4.d0.c("MicroMsg.Voip.VoipContext", "lilyhpeng, getSvrBothSideGeneralStrategy for dtx, uiSvrDtxConfig:" + i19 + ", config dtx: [" + i29 + ", " + i36 + ", " + i37 + "]");
                byte[] bArr2 = {(byte) (i28 & 255), (byte) ((i28 >> 8) & 255), (byte) ((i28 >> 16) & 255), (byte) ((i28 >> 24) & 255), (byte) (i29 & 255), (byte) ((i29 >> 8) & 255), (byte) ((i29 >> 16) & 255), (byte) ((i29 >> 24) & 255), (byte) (i36 & 255), (byte) ((i36 >> 8) & 255), (byte) ((i36 >> 16) & 255), (byte) ((i36 >> 24) & 255), (byte) (i37 & 255), (byte) ((i37 >> 8) & 255), (byte) ((i37 >> 16) & 255), (byte) ((i37 >> 24) & 255)};
                i17 = 4;
                this.f166478x.setJNIAppCmd(15, bArr2, 4);
            }
            byte[] bArr3 = this.f166478x.G;
            if (bArr3.length >= 20 && (i18 = ByteBuffer.wrap(bArr3, 16, i17).getInt()) > 0) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "lilyhpeng, getSvrBothSideGeneralStrategy for lossstatinterval:" + i18);
                byte[] bArr4 = new byte[i17];
                bArr4[0] = (byte) (i18 & 255);
                bArr4[1] = (byte) ((i18 >> 8) & 255);
                bArr4[2] = (byte) ((i18 >> 16) & 255);
                bArr4[3] = (byte) ((i18 >> 24) & 255);
                this.f166478x.setJNIAppCmd(23, bArr4, 1);
            }
        }
        String strCa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ca(iw1.c0.clicfg_voip_jbm3_params, "unused");
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, jbm3_voip_params: " + strCa);
        if (strCa.equals("unused")) {
            z16 = false;
        } else {
            this.f166478x.setJNIAppCmd(22, strCa.getBytes(), strCa.getBytes().length);
            z16 = true;
        }
        String strCa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ca(iw1.c0.clicfg_voip_arq_json_params, "unused");
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, audio_arq_params: " + strCa2);
        if (!strCa2.equals("unused")) {
            this.f166478x.setJNIAppCmd(25, strCa2.getBytes(), strCa2.getBytes().length);
        }
        if (this.f166478x.H != null) {
            try {
                ez2Var = (ez2) new ez2().parseFrom(this.f166478x.H);
            } catch (IOException unused) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "parse Voip general strategy fail");
                ez2Var = null;
            }
            if (ez2Var != null) {
                if (!z16) {
                    int i38 = ez2Var.f398658u1;
                    int i39 = ez2Var.f398660v1;
                    int i46 = ez2Var.f398662w1;
                    int i47 = ez2Var.f398665x1;
                    int i48 = ez2Var.f398668y1;
                    int i49 = ez2Var.f398670z1;
                    int i56 = ez2Var.A1;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "qipengfeng, jbm3_cofig:" + i38 + ", " + i39 + ", " + i46 + ", " + i47 + ", " + i48 + ", " + i49 + ", " + i56);
                    this.f166478x.setJNIAppCmd(13, new byte[]{(byte) (i38 & 255), (byte) ((i38 >> 8) & 255), (byte) ((i38 >> 16) & 255), (byte) ((i38 >> 24) & 255), (byte) (i39 & 255), (byte) ((i39 >> 8) & 255), (byte) ((i39 >> 16) & 255), (byte) ((i39 >> 24) & 255), (byte) (i46 & 255), (byte) ((i46 >> 8) & 255), (byte) ((i46 >> 16) & 255), (byte) ((i46 >> 24) & 255), (byte) (i47 & 255), (byte) ((i47 >> 8) & 255), (byte) ((i47 >> 16) & 255), (byte) ((i47 >> 24) & 255), (byte) (i48 & 255), (byte) ((i48 >> 8) & 255), (byte) ((i48 >> 16) & 255), (byte) ((i48 >> 24) & 255), (byte) (i49 & 255), (byte) ((i49 >> 8) & 255), (byte) ((i49 >> 16) & 255), (byte) ((i49 >> 24) & 255), (byte) (i56 & 255), (byte) ((i56 >> 8) & 255), (byte) ((i56 >> 16) & 255), (byte) ((i56 >> 24) & 255)}, 7);
                }
                int i57 = ez2Var.B1;
                nd4.d0.c("MicroMsg.Voip.VoipContext", "qipengfeng, nsParas:" + i57);
                if (i57 >= 0) {
                    this.f166478x.setJNIAppCmd(14, new byte[]{(byte) (i57 & 255), (byte) ((i57 >> 8) & 255), (byte) ((i57 >> 16) & 255), (byte) ((i57 >> 24) & 255)}, 1);
                }
                int i58 = ez2Var.O1;
                nd4.d0.c("MicroMsg.Voip.VoipContext", "qipengfeng, agcParams:" + i58);
                if (i58 > 0 || i58 == -1) {
                    this.f166478x.setJNIAppCmd(24, new byte[]{(byte) (i58 & 255), (byte) ((i58 >> 8) & 255), (byte) ((i58 >> 16) & 255), (byte) ((i58 >> 24) & 255)}, 1);
                }
                v2protocal v2protocalVar4 = this.f166478x;
                byte[] bArr5 = v2protocalVar4.H;
                v2protocalVar4.setSvrConfig(3013, 0, 0, 0, 0, 0, 0, bArr5.length, bArr5);
                int i59 = ez2Var.K1;
                int i66 = ez2Var.L1;
                int i67 = ez2Var.M1;
                int i68 = ez2Var.N1;
                int iG = nd4.d0.g("enccap");
                int iG2 = nd4.d0.g("encsize");
                int iG3 = nd4.d0.g("deccap");
                int iG4 = nd4.d0.g("decsize");
                if (i59 != iG) {
                    r4.H("static_cap_mmkv_key").putInt("enccap", i59);
                }
                if (i66 != iG2) {
                    r4.H("static_cap_mmkv_key").putInt("encsize", i66);
                }
                if (i67 != iG3) {
                    r4.H("static_cap_mmkv_key").putInt("deccap", i67);
                }
                if (i68 != iG4) {
                    r4.H("static_cap_mmkv_key").putInt("decsize", i68);
                }
                nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli:nEncCap:" + i59 + ", nEncSize:" + i66 + ", nDecCap:" + i67 + ", nDecCap:" + i68 + ", nPrevEncCap:" + iG + ", nPrevEncSize:" + iG2 + ", nPrevDecCap:" + iG3 + ", nPrevDecSize:" + iG4);
                int i69 = ez2Var.P;
                if (i69 != nd4.d0.g("ladder_cpu")) {
                    r4.H("static_cap_mmkv_key").putInt("ladder_cpu", i69);
                }
                nd4.d0.c("MicroMsg.Voip.VoipContext", "qipeng, LADDER_CPU:" + i69);
                this.f166478x.W0 = ez2Var.f398636d;
                nd4.d0.c("MicroMsg.Voip.VoipContext", "AudioEnableXnoiseSup = " + this.f166478x.W0);
            }
        } else {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "tryStartTalk: protocol has null generalStrategyBuf");
        }
        if (this.f166478x.startEngine() == 0) {
            this.f166478x.Q1.A = 0;
        } else {
            this.f166465k = false;
            this.f166478x.Q1.A = 1;
        }
        A(0);
        v55.c1 c1Var = v55.c1.f378898a;
        int i76 = c1Var.i(v55.y.RepairerConfig_VOIP_TestEncodeParam_Int, 0);
        if (i76 != 0) {
            int i77 = c1Var.i(v55.y.RepairerConfig_VOIP_Use264_Int, 0);
            int i78 = c1Var.i(v55.y.RepairerConfig_VOIP_UseVcodec2_Int, 0);
            int i79 = c1Var.i(v55.y.RepairerConfig_VOIP_UseVCodec_Int, 0);
            int i86 = c1Var.i(v55.y.RepairerConfig_VOIP_UseVCodecMixRes_Int, 0);
            ArrayList arrayList = new ArrayList();
            if (i77 == 1) {
                arrayList.add(8);
            }
            if (i78 == 1) {
                arrayList.add(16);
            }
            if (i79 == 1) {
                arrayList.add(2);
            }
            if (i86 == 1) {
                arrayList.add(32);
            }
            int i87 = c1Var.i(v55.y.RepairerConfig_VOIP_Use1920_Int, 0);
            int i88 = c1Var.i(v55.y.RepairerConfig_VOIP_Use1280_Int, 0);
            int i89 = c1Var.i(v55.y.RepairerConfig_VOIP_Use640_Int, 0);
            int i96 = c1Var.i(v55.y.RepairerConfig_VOIP_Use480_Int, 0);
            int i97 = c1Var.i(v55.y.RepairerConfig_VOIP_Use320_Int, 0);
            ArrayList arrayList2 = new ArrayList();
            if (i87 == 1) {
                arrayList2.add(12);
            }
            if (i88 == 1) {
                arrayList2.add(10);
            }
            if (i89 == 1) {
                arrayList2.add(8);
            }
            if (i96 == 1) {
                arrayList2.add(6);
            }
            if (i97 == 1) {
                arrayList2.add(4);
            }
            int i98 = c1Var.i(v55.y.RepairerConfig_VOIP_SetFPS_Int, 15);
            int i99 = c1Var.i(v55.y.RepairerConfig_VOIP_SetIPeriod_Int, 15);
            int i100 = c1Var.i(v55.y.RepairerConfig_VOIP_SetInterval_Int, 10);
            int i101 = c1Var.i(v55.y.RepairerConfig_VOIP_SetRSLevel_Int, 2);
            int i102 = c1Var.i(v55.y.RepairerConfig_VOIP_SetBitrate_Int, 600);
            if (i76 != 3) {
                byte[] bArr6 = new byte[12];
                bArr6[4] = (byte) i98;
                bArr6[5] = (byte) i99;
                bArr6[6] = (byte) i100;
                bArr6[7] = (byte) i101;
                bArr6[8] = (byte) (i102 & 65535);
                bArr6[9] = (byte) ((i102 >> 8) & 65535);
                bArr6[10] = (byte) ((i102 >> 16) & 65535);
                bArr6[11] = (byte) ((i102 >> 24) & 65535);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    bArr6[2] = ((Integer) it.next()).byteValue();
                    Iterator it5 = arrayList2.iterator();
                    while (it5.hasNext()) {
                        bArr6[3] = ((Integer) it5.next()).byteValue();
                        this.f166478x.setAppCmd(98, bArr6, 12);
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "weiranli: add result " + ((int) bArr6[0]) + " size " + ((int) bArr6[1]));
                        if (bArr6[0] == 0) {
                            u7.m(this.f166479y, "[tim]\u6dfb\u52a0\u914d\u7f6e\u5931\u8d25: codec:" + ((int) bArr6[2]) + ", codecSize:" + ((int) bArr6[3]));
                        }
                        if (i76 == 1) {
                            break;
                        }
                    }
                    if (i76 == 1) {
                        break;
                    }
                }
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_VOIP_QOS_CUSTOM_STRING, ""));
                    for (int i103 = 0; i103 < jSONArray.length(); i103++) {
                        byte[] bArrDecode = Base64.decode(jSONArray.getString(i103), 0);
                        this.f166478x.setAppCmd(98, bArrDecode, 12);
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "tim: add result " + ((int) bArrDecode[0]) + " size " + ((int) bArrDecode[1]));
                        if (bArrDecode[0] == 0) {
                            u7.m(this.f166479y, "[tim]\u6dfb\u52a0\u914d\u7f6e\u5931\u8d25: codec:" + ((int) bArrDecode[2]) + ", codecSize:" + ((int) bArrDecode[3]));
                        }
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.Voip.VoipContext", "use custom qos config fail:" + e17.getLocalizedMessage());
                }
            }
        }
        nd4.d0.a("MicroMsg.Voip.VoipContext", "anlin: ClientVersion: " + lf.f366626g);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN).putInt(lf.f366626g);
        byte[] bArrArray = byteBufferAllocate.array();
        this.f166478x.setAppCmd(505, bArrArray, 4);
        try {
            if (this.f166478x != null) {
                vj6 vj6Var = new vj6();
                vj6Var.f412584d = 8;
                vj6Var.f412585e = new com.tencent.mm.protobuf.g(bArrArray);
                nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local client version: " + bArrArray);
                this.f166478x.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
            }
        } catch (Exception unused2) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local client version Error!");
        }
        String strM = vn.w0.m();
        int length = strM.length();
        byte[] bytes = strM.getBytes();
        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin DeviceModel: ".concat(strM));
        this.f166478x.setAppCmd(507, bytes, length);
        try {
            if (this.f166478x != null) {
                vj6 vj6Var2 = new vj6();
                vj6Var2.f412584d = 9;
                vj6Var2.f412585e = new com.tencent.mm.protobuf.g(bytes);
                nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local device model: " + strM);
                this.f166478x.SendRUDP(vj6Var2.toByteArray(), vj6Var2.toByteArray().length);
            }
        } catch (Exception unused3) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local device model Error!");
        }
        v2protocal v2protocalVar5 = this.f166478x;
        if (v2protocalVar5 != null) {
            String strA = v2protocalVar5.a();
            if (strA != null) {
                this.f166478x.Q1.f166664a0 = strA.replace(',', ' ');
                byte[] bytes2 = strA.getBytes();
                this.f166478x.setAppCmd(509, bytes2, strA.length());
                try {
                    vj6 vj6Var3 = new vj6();
                    vj6Var3.f412584d = 28;
                    vj6Var3.f412585e = new com.tencent.mm.protobuf.g(bytes2);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local cpu hardware: " + strA);
                    this.f166478x.SendRUDP(vj6Var3.toByteArray(), vj6Var3.toByteArray().length);
                } catch (Exception unused4) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin send local device model Error!");
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.r("MicroMsg.Voip.VoipContext", "get CpuHardware failed");
            }
        }
        this.f166478x.getClass();
        byte[] bArr7 = {0};
        nd4.d0.c("MicroMsg.Voip.VoipContext", "sifeng BeautyInfo: " + bArr7);
        try {
            if (this.f166478x != null) {
                vj6 vj6Var4 = new vj6();
                vj6Var4.f412584d = 22;
                vj6Var4.f412585e = new com.tencent.mm.protobuf.g(bArr7);
                nd4.d0.c("MicroMsg.Voip.VoipContext", "sifeng send local beauty info: " + bArr7);
                this.f166478x.SendRUDP(vj6Var4.toByteArray(), vj6Var4.toByteArray().length);
            }
        } catch (Exception unused5) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "sifeng send local beautyInfo Error!");
        }
        int i104 = this.f166478x.E;
        boolean z17 = ((i104 >> 17) & 1) != 0;
        boolean z18 = ((i104 >> 18) & 1) != 0;
        d(44, z17);
        e(47, z18);
        ?? r06 = (this.f166478x.F & 2097152) != 0 ? 1 : 0;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate2.order(byteOrder);
        byteBufferAllocate2.putInt(r06);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "weiranli: p2s video freeze info = " + ((boolean) r06));
        this.f166478x.setAppCmd(117, byteBufferAllocate2.array(), 4);
        if (!v2protocal.f166767d2) {
            a();
        }
        v2protocal v2protocalVar6 = this.f166478x;
        if ((v2protocalVar6.E & 2) == 0) {
            if ((v2protocalVar6.F & 32768) == 0) {
                if (this.N) {
                    c(16, true, true);
                    c(4, true, true);
                } else {
                    b(16, true, true);
                    b(16, false, true);
                    b(16, true, false);
                    b(16, false, false);
                    b(4, true, true);
                    b(4, false, true);
                    b(4, true, false);
                    b(4, false, false);
                }
            } else if (this.N) {
                c(16, true, true);
                c(4, true, true);
            } else {
                b(16, true, true);
                b(16, false, true);
                b(16, true, false);
                b(16, false, false);
            }
        }
        int i105 = (this.f166478x.E >> 12) & 1;
        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(4);
        byteBufferAllocate3.order(byteOrder);
        byteBufferAllocate3.putInt(i105);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "weiranli: set MixVcodec1 from svr = " + i105);
        this.f166478x.setAppCmd(46, byteBufferAllocate3.array(), 4);
        if ((this.f166478x.E & 512) == 0) {
            ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(4);
            byteBufferAllocate4.order(byteOrder);
            byteBufferAllocate4.putInt(8);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen Disable 720p from svr: mSwitchFlag = " + this.f166478x.E);
            this.f166478x.setAppCmd(32, byteBufferAllocate4.array(), 4);
            this.f166478x.setAppCmd(30, byteBufferAllocate4.array(), 4);
        }
        int i106 = (this.f166478x.E & 1048576) != 0 ? 1 : 0;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "setAppCmd: EMethodSetP2SSendThreadEnable enble, mSwitchFlag: " + this.f166478x.E + ", p2sEnable: " + i106);
        ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(4);
        byteBufferAllocate5.order(byteOrder);
        byteBufferAllocate5.putInt(i106);
        this.f166478x.setAppCmd(52, byteBufferAllocate5.array(), 4);
        if ((this.f166478x.F & 512) != 0) {
            ByteBuffer byteBufferAllocate6 = ByteBuffer.allocate(4);
            byteBufferAllocate6.order(byteOrder);
            byteBufferAllocate6.putInt(1);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "setAppCmd: weiranli set rtprefext to 1, switchExt:" + this.f166478x.F);
            i16 = 4;
            this.f166478x.setAppCmd(105, byteBufferAllocate6.array(), 4);
        } else {
            i16 = 4;
        }
        boolean z19 = yy0.o1.f440449a;
        byte[] bArr8 = new byte[i16];
        this.f166478x.setAppCmd(26, bArr8, i16);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr8);
        byteBufferWrap.order(byteOrder);
        int i107 = byteBufferWrap.getInt();
        nd4.d0.a("MicroMsg.Voip.VoipContext", "steve: iHW: " + i107);
        v2protocal v2protocalVar7 = this.f166478x;
        if (!((v2protocalVar7.R0 & 4) != 0 || vn.v1.f384934b.E > 0) && v2protocalVar7.f166786a2) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:Server Disable HW enc/dec!!");
            boolean z26 = (i107 & 4) != 0;
            boolean z27 = (i107 & 8) != 0;
            if (z26 || z27) {
                this.A.f166554k = true;
                m(false, false);
            }
            this.f166478x.f166786a2 = false;
        }
        v2protocal v2protocalVar8 = this.f166478x;
        if (v2protocalVar8.f166786a2) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve: HW encoder/decoder init ret: " + v2protocalVar8.z(vn.v1.f384934b.E, i107) + ", iHW:" + i107);
            if (this.f166478x.f166786a2) {
                A(1);
            } else {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve: HW dec/enc NOT supported for both sides,end HWEnc!!");
                i1 i1Var3 = this.A;
                i1Var3.f166554k = true;
                i1Var3.f166555l = true;
                i1Var3.f166556m = true;
                m(false, false);
                b(8, true, true);
                b(8, true, false);
            }
        }
        v2protocal v2protocalVar9 = this.f166478x;
        v2protocalVar9.setSvrConfig(FailedException.ERROR_CODE_RELOAD_RUNTIME_EXCEPTION, v2protocalVar9.N0, v2protocalVar9.O0, 0, 0, 0, 0, 0, null);
        v2protocal v2protocalVar10 = this.f166478x;
        v2protocalVar10.setSvrConfig(FailedException.ERROR_CODE_RELOAD_LOADER_EXCEPTION, 0, 0, v2protocalVar10.S0, 0, 0, 0, 0, null);
        v2protocal v2protocalVar11 = this.f166478x;
        v2protocalVar11.setSvrConfig(3011, 0, 0, v2protocalVar11.W0, 0, 0, 0, 0, null);
        v2protocal v2protocalVar12 = this.f166478x;
        v2protocalVar12.setSvrConfig(3003, v2protocalVar12.P0, v2protocalVar12.Q0, v2protocalVar12.R0, v2protocalVar12.U0, 0, 0, 0, null);
        v2protocal v2protocalVar13 = this.f166478x;
        int i108 = v2protocalVar13.X0;
        int i109 = (i108 >> 2) & 3;
        int i110 = i108 & 3;
        if (v2protocalVar13.f166838s == 0) {
            i109 <<= 2;
        } else {
            i110 <<= 2;
        }
        int i111 = i109 + i110;
        v2protocalVar13.setSvrConfig(3026, 0, 0, i111, 0, 0, 0, 0, null);
        v2protocal v2protocalVar14 = this.f166478x;
        v2protocalVar14.setSvrConfig(3027, 0, 0, v2protocalVar14.Y0, v2protocalVar14.Z0, v2protocalVar14.f166785a1, v2protocalVar14.f166789b1, 0, null);
        v2protocal v2protocalVar15 = this.f166478x;
        if (v2protocalVar15.f166831p1 != null && v2protocalVar15.f166834q1 != null) {
            v2protocalVar15.setSvrConfig(3028, 0, 0, v2protocalVar15.f166828o1, 0, 0, 0, 0, null);
            v2protocal v2protocalVar16 = this.f166478x;
            byte[] bArr9 = v2protocalVar16.f166831p1;
            v2protocalVar16.setSvrConfig(3029, 0, 0, bArr9[0], bArr9[1], bArr9[2], bArr9[3], 0, null);
            v2protocal v2protocalVar17 = this.f166478x;
            byte[] bArr10 = v2protocalVar17.f166834q1;
            v2protocalVar17.setSvrConfig(3030, 0, 0, bArr10[0], bArr10[1], 0, 0, 0, null);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "FECSvrCtr = " + this.f166478x.f166828o1 + ",FECKeyPara1 = " + ((int) this.f166478x.f166831p1[0]) + "," + ((int) this.f166478x.f166831p1[1]) + "," + ((int) this.f166478x.f166831p1[2]) + "," + ((int) this.f166478x.f166831p1[3]) + ",FECKeyPara2 = " + ((int) this.f166478x.f166834q1[0]) + "," + ((int) this.f166478x.f166834q1[1]));
        }
        v2protocal v2protocalVar18 = this.f166478x;
        int i112 = v2protocalVar18.f166792c1;
        v2protocalVar18.setSvrConfig(3031, 0, 0, (i112 & 4) >> 2, (i112 & 2) >> 1, i112 & 1, 0, 0, null);
        this.f166478x.setjbmbitraterssvrparam();
        nd4.d0.c("MicroMsg.Voip.VoipContext", "zhengxue[Logic] setSvrConfig brefore onStartTalk: audioTsdfBeyond3G = " + this.f166478x.N0 + ",audioTsdEdge = " + this.f166478x.O0 + ",passthroughQosAlgorithm = " + this.f166478x.P0 + ",fastPlayRepair = " + this.f166478x.Q0 + ", audioDTX = " + this.f166478x.S0 + ", mARQFlag = " + i111 + ", mQosStrategy = " + this.f166478x.f166792c1 + ", mSvrCfgListV = " + this.f166478x.R0 + ", maxBRForRelay = " + this.f166478x.U0);
        byte[] bArr11 = {(byte) vn.v1.f384934b.C, -1};
        nd4.d0.a("MicroMsg.Voip.VoipContext", "steve: Model Name: ".concat(vn.w0.m()));
        StringBuilder sb7 = new StringBuilder("steve: Image Enhancement for Android Capture!!, mode: ");
        sb7.append((int) bArr11[0]);
        nd4.d0.a("MicroMsg.Voip.VoipContext", sb7.toString());
        this.f166478x.setAppCmd(15, bArr11, 1);
        vd4.p1 p1VarJ = yc4.v.fa().q().j();
        if (p1VarJ != null) {
            p1VarJ.o(yc4.v.aa().f269421a);
        }
        if (this.f166478x.V1 != null) {
            this.f166478x.V1.i(this);
        }
        f fVar = v2protocal.f166778o2;
        if (fVar != null) {
            fVar.f166435s = this;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AvcDecoder", "setStrategyCaller", null);
        }
        L();
        this.f166454a = 5;
        F();
        this.f166480z.R();
        this.A.h();
        this.f166478x.Q1.c();
        this.f166480z.S();
        this.f166478x.Q1.b();
        j0.o(yc4.v.fa().z());
        this.f166465k = true;
        this.M = false;
        this.O.a();
        t();
        s();
    }

    public void L() {
        int i16;
        int i17;
        int i18;
        int i19;
        StringBuilder sb6 = new StringBuilder("SrvDeviceInfo.mAudioInfo.aecMode:");
        vn.c cVar = vn.v1.f384935c;
        sb6.append(cVar.K);
        nd4.d0.a("MicroMsg.Voip.VoipContext", sb6.toString());
        int i26 = cVar.f384721k;
        v2protocal v2protocalVar = this.f166478x;
        if (i26 == 1) {
            v2protocalVar.E(410);
        }
        byte[] bArr = new byte[2];
        int i27 = cVar.K;
        if (i27 > -1) {
            bArr[0] = (byte) i27;
            v2protocalVar.setAppCmd(406, bArr, 1);
        } else if (i27 == -2) {
            v2protocalVar.E(407);
        }
        v2protocalVar.setAppCmd(v2helper.EMethodSetSendToNetworkOn, new byte[]{(byte) 1}, 1);
        int i28 = cVar.L;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang SrvDeviceInfo.mAudioInfo.nsModeNew %d", Integer.valueOf(i28));
        int i29 = cVar.L;
        if (i29 > -1) {
            if (i28 > 0) {
                int iFloor = ((int) Math.floor(i28 / 1000.0d)) % 100;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang SrvDeviceInfo.mAudioInfo.iflag %d", Integer.valueOf(iFloor));
                if (iFloor > 0) {
                    v2protocalVar.setAppCmd(408, new byte[]{(byte) (i28 & 255), (byte) ((i28 >> 8) & 255), (byte) ((i28 >> 16) & 255), (byte) ((i28 >> 24) & 255)}, 4);
                }
            } else if (i28 == 0) {
                v2protocalVar.E(409);
            }
        } else if (i29 == -2) {
            v2protocalVar.E(409);
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_rnnoise_sinfreqwind, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "mevinwang, nssinfwindmode = %d", Integer.valueOf(iSa));
        if (iSa > 0) {
            v2protocalVar.setAppCmd(408, new byte[]{(byte) (iSa & 255), (byte) ((iSa >> 8) & 255), (byte) ((iSa >> 16) & 255), (byte) ((iSa >> 24) & 255)}, 4);
        } else if (iSa == 0) {
            v2protocalVar.E(409);
        }
        boolean zCa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).Ca();
        int iFa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).fa();
        int iGa = ((up3.t) ((i90.p0) bv4.n0.c(i90.p0.class))).ga();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "WaveHAid, flag:%s, type:%s, device:%s", Boolean.valueOf(zCa), Integer.valueOf(iFa), Integer.valueOf(iGa));
        if (zCa) {
            byte[] bArr2 = {(byte) (iFa & 255), (byte) ((iFa >> 8) & 255), (byte) ((iFa >> 16) & 255), (byte) ((iFa >> 24) & 255), (byte) (iGa & 255), (byte) ((iGa >> 8) & 255), (byte) ((iGa >> 16) & 255), (byte) ((iGa >> 24) & 255)};
            v2protocalVar.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX, bArr2, 8);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "WaveHAid, params:%d,%d,%d,%d, len:%d", Byte.valueOf(bArr2[0]), Byte.valueOf(bArr2[1]), Byte.valueOf(bArr2[2]), Byte.valueOf(bArr2[3]), 8);
        }
        int iSa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_play_fadeinfadeout_switch, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang, play_fadeinfadeout_switch = %d", Integer.valueOf(iSa2));
        byte[] bArr3 = {0};
        if (iSa2 > 0) {
            bArr3[0] = (byte) iSa2;
        }
        v2protocalVar.setAppCmd(451, bArr3, 1);
        StringBuilder sb7 = new StringBuilder(1024);
        t1 t1Var = t1.f166754a;
        t1Var.b(sb7);
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "get ModelRoot: " + sb7.toString());
        v2protocalVar.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.lbs.h.CTRL_INDEX, sb7.toString().getBytes(), sb7.toString().length());
        a aVar = new a();
        v2protocalVar.b(aVar);
        StringBuilder sb8 = new StringBuilder(1024);
        if (aVar.f166264b <= 16000) {
            t1Var.c(sb8, 112, 3);
            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, CLN ModelMd5: " + sb8.toString());
            if (sb8.toString().length() > 0 && sb8.toString().length() <= 256) {
                v2protocalVar.setAppCmd(951, sb8.toString().getBytes(), sb8.toString().length());
            }
            sb8.setLength(0);
            t1Var.c(sb8, 112, 13);
            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, CFN ModelMd5: " + sb8.toString());
            if (sb8.toString().length() > 0 && sb8.toString().length() <= 256) {
                v2protocalVar.setAppCmd(970, sb8.toString().getBytes(), sb8.toString().length());
            }
        } else {
            t1Var.c(sb8, 112, 4);
            com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, CLN ModelMd5: " + sb8.toString());
            if (sb8.toString().length() > 0 && sb8.toString().length() <= 256) {
                v2protocalVar.setAppCmd(951, sb8.toString().getBytes(), sb8.toString().length());
            }
        }
        StringBuilder sb9 = new StringBuilder(1024);
        if (aVar.f166264b <= 16000) {
            t1Var.c(sb9, 112, 8);
        } else {
            t1Var.c(sb9, 112, 9);
        }
        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "dennyliang, HowlSup Model Md5: " + sb9.toString());
        if (sb9.toString().length() > 0 && sb9.toString().length() <= 256) {
            v2protocalVar.setAppCmd(952, sb9.toString().getBytes(), sb9.toString().length());
        }
        int iSa3 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_vcodec2params_for_android, -1);
        if (iSa3 > 0) {
            byte b16 = (byte) (iSa3 & 1);
            byte[] bArr4 = {b16, (byte) ((iSa3 >> 1) & 1), (byte) ((iSa3 >> 2) & 1), (byte) ((iSa3 >> 8) & 127)};
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "ashlynli, x vcodec2 adaptiveBlur = %d, mixDenoise = %d, voipOpt = %d, cpuCap = %d", Byte.valueOf(b16), Byte.valueOf(bArr4[1]), Byte.valueOf(bArr4[2]), Byte.valueOf(bArr4[3]));
            int i36 = 0;
            for (int i37 = 3; i36 < i37; i37 = 3) {
                if (bArr4[i36] == 1) {
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                    byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate.putInt(1);
                    if (v2protocalVar != null) {
                        try {
                            vj6 vj6Var = new vj6();
                            if (i36 == 0) {
                                vj6Var.f412584d = 11;
                            } else if (i36 == 1) {
                                vj6Var.f412584d = 12;
                            } else if (i36 == 2) {
                                vj6Var.f412584d = 13;
                            }
                            vj6Var.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate.array());
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "Enable vcodec2 para, i = " + i36 + " , Send RUDP CMD rudpFlag =1");
                            v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                        } catch (Exception unused) {
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "Enable Vcodec2 para RUDP CMD Error, i = " + i36);
                        }
                    }
                }
                i36++;
            }
        }
        int iSa4 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_fullbandflag, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang, fullbandmode = %d", Integer.valueOf(iSa4));
        vn.c cVar2 = vn.v1.f384935c;
        int i38 = cVar2.N;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang SrvDeviceInfo.mAudioInfo.voipfullbandcfg %d", Integer.valueOf(i38));
        if (iSa4 > 0 && i38 > 0) {
            v2protocalVar.setAppCmd(456, new byte[]{(byte) (iSa4 & 255), (byte) ((iSa4 >> 8) & 255), (byte) ((iSa4 >> 16) & 255), (byte) ((iSa4 >> 24) & 255)}, 4);
        }
        int iSa5 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_play_fadeinfadeout_thresh, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang, play_fadeinfadeout_thresh = %d", Integer.valueOf(iSa5));
        bArr3[0] = 0;
        if (iSa5 > 0) {
            bArr3[0] = (byte) iSa5;
        }
        v2protocalVar.setAppCmd(452, bArr3, 1);
        int iSa6 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_rcnnvadctr, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "kerrizhang, voip rcnnvad_switch = %d", Integer.valueOf(iSa6));
        if (iSa6 > 0) {
            v2protocalVar.setAppCmd(j61.r0.CTRL_INDEX, new byte[]{(byte) iSa6}, 1);
        }
        int iSa7 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_cldnn_ns, -1);
        int iSa8 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_cldnn_ns_ct, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, cldnn_ns_config:%d, cldnn_ns_ct:%d", Integer.valueOf(iSa7), Integer.valueOf(iSa8));
        if (iSa7 > 0) {
            int i39 = iSa7 & 1;
            int i46 = (iSa7 >> 1) & 3;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, cldnn ns para: %d, %d, %d", Integer.valueOf(i39), Integer.valueOf(i46), Integer.valueOf(iSa8));
            v2protocalVar.setAppCmd(470, new byte[]{(byte) (i39 & 255), (byte) ((i39 >> 8) & 255), (byte) ((i39 >> 16) & 255), (byte) ((i39 >> 24) & 255), (byte) (i46 & 255), (byte) ((i46 >> 8) & 255), (byte) ((i46 >> 16) & 255), (byte) ((i46 >> 24) & 255), (byte) (iSa8 & 255), (byte) ((iSa8 >> 8) & 255), (byte) ((iSa8 >> 16) & 255), (byte) ((iSa8 >> 24) & 255)}, 3);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc2, SrvDeviceInfo.mAudioInfo.waveAgcMode:%d", Integer.valueOf(cVar2.f384702a0));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc1, SrvDeviceInfo.mAudioInfo.agcMode:%d", Integer.valueOf(cVar2.O));
        String strCa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ca(iw1.c0.clicfg_voip_agc_device_params, "{\"agc_flag\":-1,\"agc_type\":-1,\"agc_mode\":-1,\"agc_params\":-1}");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc y-expt device params:%s", strCa);
        try {
            lf0.g gVar = new lf0.g(strCa);
            int iIntValue = ((Integer) gVar.get("agc_flag")).intValue();
            int iIntValue2 = ((Integer) gVar.get("agc_type")).intValue();
            int iIntValue3 = ((Integer) gVar.get("agc_mode")).intValue();
            int iIntValue4 = ((Integer) gVar.get("agc_params")).intValue();
            if (iIntValue == 1) {
                if (iIntValue2 == 1) {
                    if (iIntValue3 == 3) {
                        byte b17 = (byte) iIntValue3;
                        byte[] bArr5 = {b17, (byte) (iIntValue4 & 31), (byte) ((iIntValue4 >> 5) & 31), (byte) ((iIntValue4 >> 10) & 31), (byte) ((iIntValue4 >> 15) & 31), 1, 5, 1};
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc1 y-device paras: %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(b17), Byte.valueOf(bArr5[1]), Byte.valueOf(bArr5[2]), Byte.valueOf(bArr5[3]), Byte.valueOf(bArr5[4]), Byte.valueOf(bArr5[5]), Byte.valueOf(bArr5[6]), Byte.valueOf(bArr5[7]));
                        v2protocalVar.setAppCmd(404, bArr5, 8);
                    }
                } else if (iIntValue2 == 2) {
                    if (iIntValue3 == 1) {
                        byte[] bArr6 = {(byte) iIntValue3, (byte) (iIntValue4 & 31), 30, 15, (byte) ((iIntValue4 >> 5) & 31), 1, 5, (byte) ((iIntValue4 >> 10) & 1), (byte) ((iIntValue4 >> 11) & 31), (byte) ((iIntValue4 >> 16) & 31), (byte) ((iIntValue4 >> 21) & 31)};
                        v2protocalVar.setAppCmd(461, bArr6, 11);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc2 y-device paras: %d, %d, %d, %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr6[1]), Byte.valueOf(bArr6[2]), Byte.valueOf(bArr6[3]), Byte.valueOf(bArr6[4]), Byte.valueOf(bArr6[5]), Byte.valueOf(bArr6[6]), Byte.valueOf(bArr6[7]), Byte.valueOf(bArr6[8]), Byte.valueOf(bArr6[9]), Byte.valueOf(bArr6[10]));
                    } else if (iIntValue3 == 2) {
                        byte[] bArr7 = {(byte) iIntValue3, (byte) (iIntValue4 & 31), (byte) ((iIntValue4 >> 5) & 31), (byte) ((iIntValue4 >> 10) & 31), (byte) ((iIntValue4 >> 15) & 31), 1, 5};
                        v2protocalVar.setAppCmd(461, bArr7, 7);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc2 y-device paras: %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr7[1]), Byte.valueOf(bArr7[2]), Byte.valueOf(bArr7[3]), Byte.valueOf(bArr7[4]), Byte.valueOf(bArr7[5]), Byte.valueOf(bArr7[6]));
                    }
                }
            } else if (iIntValue == 0) {
                v2protocalVar.E(405);
                com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, y-device close agc.");
            } else {
                int i47 = cVar2.f384702a0;
                if (i47 == 1 || i47 == 2) {
                    byte[] bArr8 = new byte[11];
                    byte b18 = (byte) i47;
                    bArr8[0] = b18;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, set agc2 by mAudioInfo, device_paras[0]:%d", Byte.valueOf(b18));
                    byte b19 = bArr8[0];
                    if (b19 == 1) {
                        bArr8[1] = (byte) cVar2.f384716h0;
                        bArr8[2] = (byte) cVar2.f384718i0;
                        bArr8[3] = (byte) cVar2.f384720j0;
                        bArr8[4] = (byte) cVar2.f384710e0;
                        bArr8[5] = (byte) cVar2.f384712f0;
                        bArr8[6] = (byte) cVar2.f384714g0;
                        bArr8[7] = (byte) cVar2.f384722k0;
                        bArr8[8] = (byte) cVar2.f384704b0;
                        bArr8[9] = (byte) cVar2.f384706c0;
                        bArr8[10] = (byte) cVar2.f384708d0;
                        v2protocalVar.setAppCmd(461, bArr8, 11);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc2 paras: %d, %d, %d, %d, %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr8[1]), Byte.valueOf(bArr8[2]), Byte.valueOf(bArr8[3]), Byte.valueOf(bArr8[4]), Byte.valueOf(bArr8[5]), Byte.valueOf(bArr8[6]), Byte.valueOf(bArr8[7]), Byte.valueOf(bArr8[8]), Byte.valueOf(bArr8[9]), Byte.valueOf(bArr8[10]));
                    } else if (b19 == 2) {
                        bArr8[1] = (byte) cVar2.f384704b0;
                        bArr8[2] = (byte) cVar2.f384706c0;
                        bArr8[3] = (byte) cVar2.f384708d0;
                        bArr8[4] = (byte) cVar2.f384710e0;
                        bArr8[5] = (byte) cVar2.f384712f0;
                        bArr8[6] = (byte) cVar2.f384714g0;
                        v2protocalVar.setAppCmd(461, bArr8, 7);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agc2 paras: %d, %d, %d, %d, %d, %d", Byte.valueOf(bArr8[1]), Byte.valueOf(bArr8[2]), Byte.valueOf(bArr8[3]), Byte.valueOf(bArr8[4]), Byte.valueOf(bArr8[5]), Byte.valueOf(bArr8[6]));
                    }
                } else {
                    int i48 = cVar2.O;
                    if (i48 > -1) {
                        byte[] bArr9 = new byte[8];
                        byte[] bArr10 = new byte[2];
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, set agc1 by mAudioInfo, target:%d, gain:%d, spkgain:%d", Integer.valueOf(cVar2.P), Integer.valueOf(cVar2.Q), Integer.valueOf(cVar2.T));
                        int i49 = cVar2.P;
                        if (i49 > -1 && (i19 = cVar2.Q) > -1) {
                            bArr10[0] = (byte) i49;
                            bArr10[1] = (byte) i19;
                            if (cVar2.R > -1) {
                                bArr9[0] = (byte) cVar2.O;
                                byte b26 = (byte) i19;
                                bArr9[1] = b26;
                                bArr9[2] = b26;
                                bArr9[3] = b26;
                                bArr9[4] = (byte) i49;
                                bArr9[5] = (byte) cVar2.Y;
                                bArr9[6] = (byte) cVar2.Z;
                                bArr9[7] = (byte) cVar2.S;
                                v2protocalVar.setAppCmd(404, bArr9, 8);
                            } else {
                                v2protocalVar.setAppCmd(404, bArr10, 2);
                            }
                        } else if (i49 > -1 && (i18 = cVar2.T) > -1) {
                            bArr9[0] = (byte) cVar2.O;
                            bArr9[1] = (byte) i18;
                            bArr9[2] = (byte) cVar2.U;
                            bArr9[3] = (byte) cVar2.V;
                            bArr9[4] = (byte) i49;
                            bArr9[5] = (byte) cVar2.Y;
                            bArr9[6] = (byte) cVar2.Z;
                            bArr9[7] = (byte) cVar2.S;
                            v2protocalVar.setAppCmd(404, bArr9, 8);
                        }
                    } else if (i48 == -2) {
                        v2protocalVar.E(405);
                        com.tencent.mm.sdk.platformtools.m2.i("MicroMsg.Voip.VoipContext", "qipengfeng, close agc1.");
                    }
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.d("MicroMsg.Voip.VoipContext", "y-expt json agc_device_params failed" + e16);
        }
        int iG = nd4.d0.g("ladder_cpu");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, nLadderCPU:%d", Integer.valueOf(iG));
        if (iG >= 0) {
            v2protocalVar.setAppCmd(97, new byte[]{(byte) (iG & 255), (byte) ((iG >> 8) & 255), (byte) ((iG >> 16) & 255), (byte) ((iG >> 24) & 255)}, 1);
        }
        int iSa9 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_frz_sta_peroid, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, tryUpdateAudioAdaption, frz_sta_p_x = %d", Integer.valueOf(iSa9));
        if (iSa9 > 0) {
            v2protocalVar.setAppCmd(com.tencent.mm.plugin.appbrand.jsapi.share.o1.CTRL_INDEX, new byte[]{(byte) (iSa9 & 255), (byte) ((iSa9 >> 8) & 255), (byte) ((iSa9 >> 16) & 255), (byte) ((iSa9 >> 24) & 255)}, 4);
        }
        int iSa10 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_new_net_state_tips, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, updateAudioAdaption, net_state_xexpt = %d", Integer.valueOf(iSa10));
        byte[] bArr11 = {0};
        if (iSa10 == 1) {
            bArr11[0] = 1;
        }
        v2protocalVar.setAppCmd(z71.d.CTRL_INDEX, bArr11, 1);
        int iSa11 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_play_volume_factor, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, updateAudioAdaption, play_vol = %d", Integer.valueOf(iSa11));
        byte[] bArr12 = {0};
        if (iSa11 > 0 && iSa11 < 20) {
            bArr12[0] = (byte) iSa11;
            v2protocalVar.setAppCmd(s51.p.CTRL_INDEX, bArr12, 1);
        }
        vn.c cVar3 = vn.v1.f384935c;
        int i56 = cVar3.W;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, SrvDeviceInfo.mAudioInfo.playVolVoip: %d", Integer.valueOf(i56));
        if (i56 > 0 && i56 < 20) {
            bArr12[0] = (byte) i56;
            v2protocalVar.setAppCmd(s51.p.CTRL_INDEX, bArr12, 1);
        }
        int iSa12 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_engine_get_data_config, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, tryUpdateAudioAdaption, switch_flag_x = %d", Integer.valueOf(iSa12));
        byte[] bArr13 = {0};
        if (iSa12 > 0) {
            bArr13[0] = 1;
        }
        v2protocalVar.setAppCmd(450, bArr13, 1);
        int i57 = cVar3.f384723l;
        if (i57 > -1 || cVar3.f384727n > -1) {
            bArr[0] = -1;
            bArr[1] = -1;
            if (i57 > -1) {
                bArr[0] = (byte) i57;
            }
            int i58 = cVar3.f384727n;
            if (i58 > -1) {
                bArr[1] = (byte) i58;
            }
            v2protocalVar.setAppCmd(414, bArr, 2);
        }
        int i59 = cVar3.f384725m;
        if (i59 > -1 || cVar3.f384729o > -1) {
            bArr[0] = -1;
            bArr[1] = -1;
            if (i59 > -1) {
                bArr[0] = (byte) i59;
            }
            int i66 = cVar3.f384729o;
            if (i66 > -1) {
                bArr[1] = (byte) i66;
            }
            v2protocalVar.setAppCmd(v2helper.EMethodOutputVolumeScaleEnable, bArr, 2);
        }
        int i67 = cVar3.f384731p;
        if (i67 > -1 || cVar3.f384733q > -1) {
            bArr[0] = -1;
            i16 = 1;
            bArr[1] = -1;
            if (i67 > -1) {
                bArr[0] = (byte) i67;
            }
            int i68 = cVar3.f384733q;
            if (i68 > -1) {
                bArr[1] = (byte) i68;
            }
            v2protocalVar.setAppCmd(v2helper.EMethodOutputVolumeGainEnable, bArr, 2);
        } else {
            i16 = 1;
        }
        int i69 = cVar3.f384743v;
        if (i69 > -1) {
            bArr[0] = (byte) i69;
            v2protocalVar.setAppCmd(v2helper.EMethodEhanceHeadsetEC, bArr, i16);
        }
        int i76 = cVar3.f384751z;
        if (i76 > -1) {
            bArr[0] = (byte) i76;
            v2protocalVar.setAppCmd(431, bArr, 4);
        }
        int i77 = cVar3.f384745w;
        if (i77 > -1 && (v2protocalVar.V0 != 0 || i77 != 5)) {
            bArr[0] = (byte) i77;
            v2protocalVar.setAppCmd(417, bArr, 1);
        }
        int i78 = cVar3.f384747x;
        if (i78 <= -1 || (v2protocalVar.V0 == 0 && i78 == 5)) {
            i17 = 1;
        } else {
            bArr[0] = (byte) i78;
            i17 = 1;
            v2protocalVar.setAppCmd(418, bArr, 1);
        }
        int i79 = cVar3.f384749y;
        if (i79 > -1) {
            bArr[0] = (byte) i79;
            v2protocalVar.setAppCmd(419, bArr, i17);
        }
        if (v2protocalVar.V0 == i17 && (cVar3.f384745w == 5 || cVar3.f384747x == 5)) {
            v2protocalVar.f166815k0 = 5;
        }
        if (1 == cVar3.f384728n0) {
            byte[] bArr14 = new byte[30];
            for (int i86 = 0; i86 < 15; i86++) {
                int i87 = i86 * 2;
                short s16 = vn.v1.f384935c.f384730o0[i86];
                bArr14[i87] = (byte) (s16 & 255);
                bArr14[i87 + 1] = (byte) ((s16 >> 8) & 255);
            }
            v2protocalVar.setAppCmd(v2helper.EMethodSetPlayerPreCorrectCofOn, bArr14, 30);
        }
        vn.c cVar4 = vn.v1.f384935c;
        if (cVar4.f384728n0 == 0) {
            v2protocalVar.E(v2helper.EMethodSetPlayerPreCorrectCofOff);
        }
        short[] sArr = cVar4.f384732p0;
        short s17 = sArr[0];
        if (s17 > 0 || sArr[1] > 0) {
            bArr[0] = 0;
            bArr[1] = 0;
            if (s17 > 0 && s17 < 10000) {
                bArr[0] = (byte) s17;
            }
            short s18 = sArr[1];
            if (s18 > 0 && s18 < 10000) {
                bArr[1] = (byte) s18;
            }
            v2protocalVar.setAppCmd(v2helper.EMethodSetNgStrength, bArr, 2);
        }
        int i88 = cVar4.f384734q0;
        if (i88 > 0) {
            bArr[0] = (byte) i88;
            v2protocalVar.setAppCmd(v2helper.EMethodSetSpkEnhance, bArr, 1);
        }
        int iSa13 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_voip_agcrx_params, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, x_agcrx_para: %d", Integer.valueOf(iSa13));
        if (iSa13 > 0) {
            byte b27 = (byte) (iSa13 & 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agcrx_switch: %d", Byte.valueOf(b27));
            if (b27 > 0) {
                byte b28 = (byte) ((iSa13 >> 1) & 3);
                byte[] bArr15 = {b28, (byte) ((iSa13 >> 3) & 31), (byte) ((iSa13 >> 8) & 31), (byte) ((iSa13 >> 13) & 1)};
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "qipengfeng, agcrx paras: %d, %d, %d, %d", Byte.valueOf(b28), Byte.valueOf(bArr15[1]), Byte.valueOf(bArr15[2]), Byte.valueOf(bArr15[3]));
                v2protocalVar.setAppCmd(v2helper.EMethodSetAgcRxOn, bArr15, 4);
            }
        }
        int i89 = cVar4.f384750y0;
        if (i89 > -1) {
            v2protocalVar.setAppCmd(v2helper.EMethodSetAgcRxOn, new byte[]{(byte) i89, (byte) cVar4.f384752z0, (byte) cVar4.A0, (byte) cVar4.B0}, 4);
        }
    }

    public void M(byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "updateRemoteCapInfo, isGotCapInfo: %s", Byte.valueOf(this.f166478x.Q1.f166672i));
        v2protocal v2protocalVar = this.f166478x;
        l1 l1Var = v2protocalVar.Q1;
        if (l1Var.f166672i == 1 || bArr == null) {
            return;
        }
        l1Var.f166672i = (byte) 1;
        v2protocalVar.f166850w = bArr;
        if (this.f166478x.f166850w != null) {
            v2protocal v2protocalVar2 = this.f166478x;
            int iExchangeCabInfo = v2protocalVar2.exchangeCabInfo(v2protocalVar2.f166850w, this.f166478x.f166850w.length);
            this.N = this.f166478x.f166850w == null || this.f166478x.f166850w.length < 36;
            if (iExchangeCabInfo < 0) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "protocal exchangecabinfo failed ret:" + iExchangeCabInfo);
                this.f166478x.Q1.f166663a = 15;
                v(1, -9003, "", -1);
            }
        }
    }

    public void N(byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "updateRemotePid", null);
        v2protocal v2protocalVar = this.f166478x;
        l1 l1Var = v2protocalVar.Q1;
        l1Var.f166669f = (byte) 1;
        l1Var.f166668e = (byte) 1;
        v2protocalVar.f166847v = bArr;
    }

    public void a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(1);
        this.f166478x.setAppCmd(68, byteBufferAllocate.array(), 4);
        nd4.d0.c("MicroMsg.Voip.VoipContext", "hseasun: Voip close 720p Enc:  1");
    }

    public int b(int i16, boolean z16, boolean z17) {
        if (i16 < 0) {
            return -1;
        }
        StringBuilder sb6 = new StringBuilder("CloseCodec: targetCodec =");
        sb6.append(i16);
        sb6.append(", local=");
        sb6.append(z16);
        sb6.append(", remote =");
        sb6.append(!z16);
        sb6.append("encTag=");
        sb6.append(z17);
        nd4.d0.c("MicroMsg.Voip.VoipContext", sb6.toString());
        v2protocal v2protocalVar = this.f166478x;
        if (z16 && z17) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(i16);
            if (v2protocalVar != null) {
                try {
                    vj6 vj6Var = new vj6();
                    vj6Var.f412584d = 6;
                    vj6Var.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate.array());
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "CloseCodec:close local target codec: " + i16);
                    v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                } catch (Exception unused) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "CloseCodec Error");
                }
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(6);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate2.putShort((short) 2);
            byteBufferAllocate2.putShort((short) i16);
            byteBufferAllocate2.putShort((short) 0);
            v2protocalVar.setAppCmd(39, byteBufferAllocate2.array(), 6);
            return 1;
        }
        if (z16 && !z17) {
            ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(6);
            byteBufferAllocate3.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate3.putShort((short) 0);
            byteBufferAllocate3.putShort((short) i16);
            byteBufferAllocate3.putShort((short) 0);
            v2protocalVar.setAppCmd(39, byteBufferAllocate3.array(), 6);
            return 1;
        }
        if (z16 || !z17) {
            return 1;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "CloseCodec:disable remote target codec: " + i16);
        ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(6);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate4.order(byteOrder);
        byteBufferAllocate4.putShort((short) 3);
        byteBufferAllocate4.putShort((short) i16);
        byteBufferAllocate4.putShort((short) 0);
        v2protocalVar.setAppCmd(39, byteBufferAllocate4.array(), 6);
        ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(4);
        byteBufferAllocate5.order(byteOrder);
        byteBufferAllocate5.putInt(i16);
        if (v2protocalVar == null) {
            return 1;
        }
        try {
            vj6 vj6Var2 = new vj6();
            vj6Var2.f412584d = 7;
            vj6Var2.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate5.array());
            nd4.d0.c("MicroMsg.Voip.VoipContext", "CloseCodec:close local target codec: " + i16);
            v2protocalVar.SendRUDP(vj6Var2.toByteArray(), vj6Var2.toByteArray().length);
            return 1;
        } catch (Exception unused2) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "CloseCodec Error");
            return 1;
        }
    }

    public int c(int i16, boolean z16, boolean z17) {
        if (i16 < 0) {
            return -1;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:DisableCodec: targetCodec = " + i16 + ", local=" + z16 + ", remote =" + z17);
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i16);
        v2protocal v2protocalVar = this.f166478x;
        if (z16 && v2protocalVar != null) {
            try {
                vj6 vj6Var = new vj6();
                vj6Var.f412584d = 5;
                vj6Var.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate.array());
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:disable local target codec: " + i16);
                v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
            } catch (Exception unused) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "DisableCodec Error");
            }
        }
        if (!z17) {
            return 1;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:disable remote target codec: " + i16);
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(6);
        byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate2.putShort((short) 3);
        byteBufferAllocate2.putShort((short) i16);
        byteBufferAllocate2.putShort((short) 0);
        v2protocalVar.setAppCmd(35, byteBufferAllocate2.array(), 6);
        return 1;
    }

    public int d(int i16, boolean z16) {
        v2protocal v2protocalVar = this.f166478x;
        if (i16 < 0) {
            return -1;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "EnableAq: SetAqFlag =" + i16 + ", aqBlur=" + z16);
        if (z16) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(1);
            if (v2protocalVar != null) {
                try {
                    vj6 vj6Var = new vj6();
                    vj6Var.f412584d = 10;
                    vj6Var.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate.array());
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "EnableAq: SetAqFlag =" + i16 + ", aqBlur=" + z16);
                    v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                } catch (Exception unused) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "EnableAq Error");
                }
            }
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
            byteBufferAllocate2.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate2.putInt(1);
            v2protocalVar.setAppCmd(44, byteBufferAllocate2.array(), 4);
        }
        return 1;
    }

    public int e(int i16, boolean z16) {
        if (i16 < 0) {
            return -1;
        }
        nd4.d0.c("MicroMsg.Voip.VoipContext", "EnableBlur: SetBlurFlag =" + i16 + ", aqBlur=" + z16);
        if (z16) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(1);
            this.f166478x.setAppCmd(47, byteBufferAllocate.array(), 4);
        }
        return 1;
    }

    public int f(LinkedList linkedList) {
        boolean zBooleanValue;
        LinkedList linkedList2 = new LinkedList();
        v2protocal v2protocalVar = this.f166478x;
        int iC = v2protocalVar.c(linkedList2);
        if (iC == 0) {
            if (linkedList2.size() != 0 && linkedList2.size() <= 2) {
                if (((yh4) linkedList2.get(0)).f415199g == 4 && nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a) != 4) {
                    v2protocalVar.f166827o0 = 1;
                    if (linkedList2.size() == 1) {
                        return 0;
                    }
                    ((yh4) linkedList2.get(1)).f415197e = 1;
                    linkedList2.remove();
                }
                if (((yh4) linkedList2.get(0)).f415197e == 1 && (((yh4) linkedList2.get(0)).f415199g == 5 || ((yh4) linkedList2.get(0)).f415199g == 6)) {
                    linkedList.add((yh4) linkedList2.get(0));
                    v2protocalVar.f166830p0 = 1;
                    return 0;
                }
                linkedList.add((yh4) linkedList2.get(0));
                v2protocalVar.f166827o0 = 1;
                ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
                try {
                    Method declaredMethod = ConnectivityManager.class.getDeclaredMethod("getMobileDataEnabled", new Class[0]);
                    declaredMethod.setAccessible(true);
                    zBooleanValue = ((Boolean) declaredMethod.invoke(connectivityManager, new Object[0])).booleanValue();
                } catch (Exception unused) {
                    zBooleanValue = false;
                }
                if (!zBooleanValue) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "mobile network not connectedorconnecting", null);
                    return 0;
                }
                String simOperator = ((TelephonyManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("phone")).getSimOperator();
                if (simOperator == null || simOperator.length() < 3) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "nic_op NULL", null);
                } else {
                    yh4 yh4Var = new yh4();
                    yh4Var.f415196d = "android-cellular";
                    yh4Var.f415197e = 0;
                    yh4Var.f415199g = 5;
                    yh4Var.f415198f = simOperator.substring(0, 3) + ":" + simOperator.substring(3, simOperator.length());
                    linkedList.add(yh4Var);
                    v2protocalVar.f166830p0 = 1;
                }
            }
            return 0;
        }
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            String str = ((yh4) linkedList.get(i16)).f415196d;
            int i17 = ((yh4) linkedList.get(i16)).f415197e;
            int i18 = ((yh4) linkedList.get(i16)).f415199g;
            String str2 = ((yh4) linkedList.get(i16)).f415198f;
        }
        return iC;
    }

    public void g() {
        boolean z16 = this.f166457c;
        if (!z16 || this.f166467m != 0) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "StartVoipSpeedTest fail for status is wrong: isChannelStartConnect=" + this.f166457c + " ,mSpeedTestStatus=" + this.f166467m);
            return;
        }
        this.f166467m = 1;
        v2protocal v2protocalVar = this.f166478x;
        int i16 = v2protocalVar.field_speedTestInfoLength;
        if (i16 < 8) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "Herohe StartVoipSpeedTest failed! bufsize=" + v2protocalVar.field_speedTestInfoLength);
            return;
        }
        int[] iArr = v2protocalVar.P1;
        int i17 = iArr[1];
        int i18 = i17 + 2;
        if (i18 > i16) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "Herohe StartVoipSpeedTest failed! C2CRttCnt=" + i17 + ", bufsize=" + v2protocalVar.field_speedTestInfoLength);
            return;
        }
        int i19 = iArr[i18 + 1];
        if (i17 + 6 + i19 != i16) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "Herohe StartVoipSpeedTest failed! C2CRttCnt=" + i17 + ", C2SRttCnt=" + i19 + ", bufsize=" + v2protocalVar.field_speedTestInfoLength);
            return;
        }
        this.f166468n = v2protocalVar.f166841t;
        int i26 = v2protocalVar.f166802g;
        this.f166470p = i26;
        int i27 = v2protocalVar.f166832q;
        this.f166471q = i27;
        vz5 vz5Var = this.f166466l;
        vz5Var.f413005d = i27;
        vz5Var.f413006e = v2protocalVar.K;
        vz5Var.f413007f = i26;
        int i28 = 0;
        vz5Var.f413008g = z16 ? 1 : 0;
        vz5Var.f413009h = !this.f166459e ? 0 : 1;
        vz5Var.f413010i = iArr[0];
        vz5Var.f413011m = i17;
        int i29 = 2;
        int i36 = 0;
        while (i36 < vz5Var.f413011m) {
            vz5Var.f413012n.add(Integer.valueOf(v2protocalVar.P1[i29]));
            i36++;
            i29++;
        }
        int[] iArr2 = v2protocalVar.P1;
        int i37 = i29 + 1;
        vz5Var.f413013o = iArr2[i29];
        int i38 = i37 + 1;
        vz5Var.f413014p = iArr2[i37];
        while (i28 < vz5Var.f413014p) {
            vz5Var.f413015q.add(Integer.valueOf(v2protocalVar.P1[i38]));
            i28++;
            i38++;
        }
        int[] iArr3 = v2protocalVar.P1;
        vz5Var.f413016r = iArr3[i38];
        vz5Var.f413017s = iArr3[i38 + 1];
        new ed4.y(vz5Var).O();
    }

    public void h() {
        int i16 = this.f166467m;
        if (i16 == 0) {
            return;
        }
        v2protocal v2protocalVar = this.f166478x;
        if (i16 == 1) {
            this.f166467m = 0;
            v2protocalVar.C1 = 0L;
            return;
        }
        this.f166467m = 0;
        v2protocalVar.getClass();
        nd4.d0.c("MicroMsg.Voip", "v2protocal StopVoipSpeedTest!");
        v2protocalVar.StopSpeedTest();
        v2protocalVar.C1 = 0L;
    }

    public void i() {
        nd4.d0.c("MicroMsg.Voip.VoipContext", "try to UnregisterCellularNetwork");
        if (eo.h.c(21)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            if (this.Q != null) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "unregister networkcallback hashCode: " + this.Q.hashCode());
                try {
                    connectivityManager.unregisterNetworkCallback(this.Q);
                } catch (Exception unused) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "unregisterNetworkCallback Error");
                }
                this.Q = null;
                this.P = null;
            }
        }
    }

    public void j(int i16, boolean z16) throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        nd4.d0.c("MicroMsg.Voip.VoipContext", "start bindSocket " + i16 + " ToNetwork " + this.P + " rebind " + z16);
        if (i16 == -1) {
            i();
            return;
        }
        if (this.P == null || !eo.h.c(23)) {
            return;
        }
        FileDescriptor fileDescriptor = new FileDescriptor();
        try {
            Field declaredField = FileDescriptor.class.getDeclaredField("descriptor");
            declaredField.setAccessible(true);
            declaredField.setInt(fileDescriptor, i16);
            this.P.bindSocket(fileDescriptor);
            if (!z16) {
                this.R.add(Integer.valueOf(i16));
            }
            nd4.d0.a("MicroMsg.Voip.VoipContext", "bindSocketToNetwork success: network" + this.P + "+socketfd" + i16);
        } catch (Exception unused) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "bindSocketToNetwork Error");
        }
    }

    public int k(byte[] bArr) {
        if (bArr != null && bArr.length == 4) {
            return (bArr[0] & 255) | ((bArr[3] & 255) << 24) | ((bArr[2] & 255) << 16) | ((bArr[1] & 255) << 8);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipContext", "transfer byte array to in fail:" + bArr, null);
        return 0;
    }

    public void m(boolean z16, boolean z17) {
        if (z16) {
            if (this.N) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "closeRemoteHWEnc: DecErr old!!");
                x(2);
                return;
            }
            nd4.d0.c("MicroMsg.Voip.VoipContext", "closeRemoteHWEnc: DecErr new!!");
            if (z17) {
                b(4, true, false);
                return;
            } else {
                b(8, true, false);
                return;
            }
        }
        v2protocal v2protocalVar = this.f166478x;
        if (v2protocalVar != null) {
            if (this.N) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:closeRemoteHWEnc: Set P2S HW Flag False!!");
                c(8, false, true);
            } else {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "closecodec: remote i264 enc!");
                b(8, false, true);
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(6);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:closeRemoteHWEnc:reset maxsizeformat: 6");
            v2protocalVar.setAppCmd(30, byteBufferAllocate.array(), 4);
        }
    }

    public final void n() {
        if (this.f166454a == 5) {
            D(6);
            if (1 != this.f166456b) {
                this.f166456b = 1;
            }
            l1 l1Var = this.f166478x.Q1;
            if (l1Var.f166675l == 0) {
                l1Var.f166667d = 0;
            } else {
                l1Var.f166667d = (int) (System.currentTimeMillis() - l1Var.f166675l);
            }
            nd4.d0.c("MicroMsg.VoipDailReport", "devin:beginTime:" + l1Var.f166675l + ", CurrentTime: " + System.currentTimeMillis());
            StringBuilder sb6 = new StringBuilder("devin:endDial:");
            sb6.append(l1Var.f166667d);
            nd4.d0.c("MicroMsg.VoipDailReport", sb6.toString());
            nd4.d0.c("MicroMsg.Voip.VoipContext", "talking  now .......!");
            this.U.post(new w0(this));
        }
    }

    public void o() {
        if (this.f166458d) {
            v2protocal v2protocalVar = this.f166478x;
            if (x8.M0(v2protocalVar.f166853x)) {
                return;
            }
            byte[] bArr = v2protocalVar.f166853x;
            int iHandleCommand = v2protocalVar.handleCommand(1, bArr, bArr.length);
            if (iHandleCommand < 0) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "v2protocal handlecommand failed ret:" + iHandleCommand);
            }
            v2protocalVar.f166853x = null;
        }
    }

    public boolean p() {
        return this.f166454a != 1;
    }

    public boolean q() {
        switch (this.f166473s) {
            case 0:
                return 4 == this.f166474t;
            case 4:
                int i16 = this.f166475u;
                if (4 == i16 || i16 == 0 || -1 == i16) {
                    return true;
                }
                break;
            case 1:
            case 2:
            case 3:
                return false;
            case 5:
            case 6:
            case 7:
                int i17 = this.f166475u;
                return (5 == i17 || 6 == i17 || 7 == i17) ? false : true;
            default:
                return true;
        }
    }

    public boolean r() {
        switch (this.f166473s) {
            case 0:
                return 4 == this.f166474t;
            case 4:
                int i16 = this.f166474t;
                if (4 == i16 || -1 == i16) {
                    return true;
                }
                break;
            case 1:
            case 2:
            case 3:
                return false;
            case 5:
            case 6:
            case 7:
                int i17 = this.f166474t;
                return (5 == i17 || 6 == i17 || 7 == i17) ? false : true;
            default:
                return true;
        }
    }

    public boolean s() {
        int iE;
        boolean zQ = q();
        int i16 = this.f166477w;
        if (i16 == -1 || i16 != zQ) {
            v2protocal v2protocalVar = this.f166478x;
            if (zQ) {
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: set start video In.......!");
                iE = v2protocalVar.E(201);
            } else {
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: set stop video In.......!");
                iE = v2protocalVar.E(200);
            }
            if (iE == 0) {
                this.f166477w = zQ ? 1 : 0;
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: succeed, ret: " + iE + "recvVideoStatus: " + this.f166477w);
            }
        }
        return zQ;
    }

    public boolean t() {
        int iE;
        boolean zR = r();
        int i16 = this.f166476v;
        if (i16 == -1 || i16 != zR) {
            v2protocal v2protocalVar = this.f166478x;
            if (zR) {
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: set start video Out.......!");
                iE = v2protocalVar.E(203);
            } else {
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: set stop video Out.......!");
                iE = v2protocalVar.E(202);
            }
            if (iE == 0) {
                this.f166476v = zR ? 1 : 0;
                nd4.d0.a("MicroMsg.Voip.VoipContext", "setAppCmd: succeed, ret: " + iE + "sendVideoStatus: " + this.f166476v);
            }
        }
        return zR;
    }

    public void u() {
        nd4.d0.c("MicroMsg.Voip.VoipContext", "In networkRequestViaCellular");
        if (eo.h.c(21)) {
            ConnectivityManager connectivityManager = (ConnectivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("connectivity");
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addTransportType(0);
            builder.addCapability(12);
            NetworkRequest networkRequestBuild = builder.build();
            if (networkRequestBuild != null) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "NetworkRequest toString: " + networkRequestBuild.toString() + " hashCode: " + networkRequestBuild.hashCode());
            }
            try {
                connectivityManager.requestNetwork(networkRequestBuild, new t0(this));
            } catch (Exception unused) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "missing the appropriate permissions");
                this.f166478x.f166833q0 = 2;
            }
        }
    }

    public void v(int i16, int i17, String str, int i18) {
        H();
        c1 c1Var = this.f166455a0;
        if (c1Var != null) {
            ((e3) c1Var).l(i16, i17, str, i18, null);
        }
    }

    public void w(byte[] bArr) {
        int i16;
        int i17;
        vd4.p1 p1Var;
        vd4.p1 p1Var2;
        try {
            vj6 vj6Var = (vj6) new vj6().parseFrom(bArr);
            if (!this.M || vj6Var.f412584d != 1) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve: onRecvRUDPCmd:" + vj6Var.f412584d);
            }
            int i18 = vj6Var.f412584d;
            v2protocal v2protocalVar = this.f166478x;
            switch (i18) {
                case 1:
                    if (!this.M) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:OnTransportChannelData: the other client end HWEnc!!");
                        c(8, false, true);
                        b(4, false, true);
                        com.tencent.mm.protobuf.g gVar = vj6Var.f412585e;
                        if (gVar != null) {
                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(gVar.f181696a, 0, 4);
                            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                            byteBufferWrap.order(byteOrder);
                            int iMin = Math.min(byteBufferWrap.getInt(), 6);
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                            byteBufferAllocate.order(byteOrder);
                            byteBufferAllocate.putInt(iMin);
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:CMD_VOIP_CloseHWEnc:reset maxsizeformat: " + iMin);
                            v2protocalVar.setAppCmd(30, byteBufferAllocate.array(), 4);
                        } else {
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:OnTransportChannelData: cmdBuffer is nil!!");
                        }
                    }
                    this.M = true;
                    return;
                case 2:
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:OnTransportChannelData: the other client tells us to end HWEnc!!");
                    i1 i1Var = this.A;
                    i1Var.f166554k = true;
                    i1Var.f166555l = true;
                    i1Var.f166556m = true;
                    return;
                case 3:
                    com.tencent.mm.protobuf.g gVar2 = vj6Var.f412585e;
                    if (gVar2 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteNetType] empty buffer");
                        return;
                    }
                    byte[] bArr2 = gVar2.f181696a;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "steve: remote new network type:" + bArr2);
                    int appCmd = v2protocalVar.setAppCmd(302, bArr2, 4);
                    if (appCmd < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteNetType] update remote network type " + bArr2 + "fail:" + appCmd + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 4:
                    com.tencent.mm.protobuf.g gVar3 = vj6Var.f412585e;
                    if (gVar3 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "zhengxue:[CHANNEL]EMethod_AudioDevOccupiedStatsSync empty buffer");
                        return;
                    }
                    oo6 oo6Var = (oo6) new oo6().parseFrom(gVar3.f181696a);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "zhengxue: remote audio dev occupied stat :" + oo6Var.f406709d);
                    byte[] bArr3 = new byte[4];
                    int i19 = oo6Var.f406709d;
                    bArr3[0] = (byte) i19;
                    if (i19 != 1) {
                        i16 = 2;
                        if (i19 == 2) {
                            int i26 = this.G;
                            if (i26 == 2) {
                                this.G = 0;
                            } else if (i26 == 3) {
                                this.G = 1;
                            }
                            i17 = 2;
                        }
                        v2protocalVar.setJNIAppCmd(i17, bArr3, 4);
                        return;
                    }
                    int i27 = this.G;
                    if (i27 == 0) {
                        i16 = 2;
                        this.G = 2;
                    } else {
                        i16 = 2;
                        if (i27 == 1) {
                            this.G = 3;
                        }
                    }
                    i17 = i16;
                    v2protocalVar.setJNIAppCmd(i17, bArr3, 4);
                    return;
                case 5:
                    com.tencent.mm.protobuf.g gVar4 = vj6Var.f412585e;
                    if (gVar4 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_DisableCodec empty buffer");
                        return;
                    }
                    byte[] bArr4 = gVar4.f181696a;
                    if (v2protocalVar != null) {
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr4);
                        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                        byteBufferWrap2.order(byteOrder2);
                        int i28 = byteBufferWrap2.getInt();
                        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(6);
                        byteBufferAllocate2.order(byteOrder2);
                        byteBufferAllocate2.putShort((short) 3);
                        byteBufferAllocate2.putShort((short) i28);
                        byteBufferAllocate2.putShort((short) 0);
                        v2protocalVar.setAppCmd(35, byteBufferAllocate2.array(), 6);
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_DisableCodec:  " + i28);
                        return;
                    }
                    return;
                case 6:
                    com.tencent.mm.protobuf.g gVar5 = vj6Var.f412585e;
                    if (gVar5 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_CloseEncoder empty buffer");
                        return;
                    }
                    byte[] bArr5 = gVar5.f181696a;
                    if (v2protocalVar != null) {
                        ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(bArr5);
                        ByteOrder byteOrder3 = ByteOrder.LITTLE_ENDIAN;
                        byteBufferWrap3.order(byteOrder3);
                        int i29 = byteBufferWrap3.getInt();
                        ByteBuffer byteBufferAllocate3 = ByteBuffer.allocate(6);
                        byteBufferAllocate3.order(byteOrder3);
                        byteBufferAllocate3.putShort((short) 3);
                        byteBufferAllocate3.putShort((short) i29);
                        byteBufferAllocate3.putShort((short) 0);
                        v2protocalVar.setAppCmd(39, byteBufferAllocate3.array(), 6);
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_CloseEncoder:  " + i29);
                        return;
                    }
                    return;
                case 7:
                    com.tencent.mm.protobuf.g gVar6 = vj6Var.f412585e;
                    if (gVar6 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_CloseEncoder empty buffer");
                        return;
                    }
                    byte[] bArr6 = gVar6.f181696a;
                    if (v2protocalVar != null) {
                        ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(bArr6);
                        ByteOrder byteOrder4 = ByteOrder.LITTLE_ENDIAN;
                        byteBufferWrap4.order(byteOrder4);
                        int i36 = byteBufferWrap4.getInt();
                        if (i36 == 20) {
                            ByteBuffer byteBufferAllocate4 = ByteBuffer.allocate(6);
                            byteBufferAllocate4.order(byteOrder4);
                            byteBufferAllocate4.putShort((short) 2);
                            byteBufferAllocate4.putShort((short) 16);
                            byteBufferAllocate4.putShort((short) 0);
                            v2protocalVar.setAppCmd(39, byteBufferAllocate4.array(), 6);
                            ByteBuffer byteBufferAllocate5 = ByteBuffer.allocate(6);
                            byteBufferAllocate5.order(byteOrder4);
                            byteBufferAllocate5.putShort((short) 2);
                            byteBufferAllocate5.putShort((short) 4);
                            byteBufferAllocate5.putShort((short) 0);
                            v2protocalVar.setAppCmd(39, byteBufferAllocate5.array(), 6);
                        } else {
                            ByteBuffer byteBufferAllocate6 = ByteBuffer.allocate(6);
                            byteBufferAllocate6.order(byteOrder4);
                            byteBufferAllocate6.putShort((short) 2);
                            byteBufferAllocate6.putShort((short) i36);
                            byteBufferAllocate6.putShort((short) 0);
                            v2protocalVar.setAppCmd(39, byteBufferAllocate6.array(), 6);
                        }
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_CloseEncoder:  " + i36);
                        return;
                    }
                    return;
                case 8:
                    com.tencent.mm.protobuf.g gVar7 = vj6Var.f412585e;
                    if (gVar7 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteClientVersion] empty buffer");
                        return;
                    }
                    byte[] bArr7 = gVar7.f181696a;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin: remote wx ver: " + bArr7);
                    int appCmd2 = v2protocalVar.setAppCmd(506, bArr7, 4);
                    if (appCmd2 == 0) {
                        yc4.v.aa().f269424d = k(bArr7);
                        yc4.a aVar = yc4.v.fa().f166575b;
                        if (aVar != null && (p1Var = ((d0) aVar).f166323f) != null) {
                            p1Var.o(yc4.v.aa().f269421a);
                        }
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteClientVersion] remote wx ver: " + bArr7 + "ret: " + appCmd2 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 9:
                    com.tencent.mm.protobuf.g gVar8 = vj6Var.f412585e;
                    if (gVar8 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteDeviceModel] empty buffer");
                        return;
                    }
                    byte[] bArr8 = gVar8.f181696a;
                    int length = bArr8.length;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin: remote device model: " + bArr8);
                    int appCmd3 = v2protocalVar.setAppCmd(508, bArr8, length);
                    if (appCmd3 == 0) {
                        id4.b bVarAa = yc4.v.aa();
                        String str = new String(bArr8);
                        bVarAa.getClass();
                        bVarAa.f269425e = str;
                        yc4.a aVar2 = yc4.v.fa().f166575b;
                        if (aVar2 != null && (p1Var2 = ((d0) aVar2).f166323f) != null) {
                            p1Var2.o(yc4.v.aa().f269421a);
                        }
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteDeviceModel] remote device model: " + bArr8 + "ret: " + appCmd3 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 10:
                    break;
                case 11:
                    if (vj6Var.f412585e == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableAdaptiveBlur empty buffer");
                        return;
                    }
                    ByteBuffer byteBufferAllocate7 = ByteBuffer.allocate(4);
                    byteBufferAllocate7.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate7.putInt(1);
                    v2protocalVar.setAppCmd(70, byteBufferAllocate7.array(), 4);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableAdaptiveBlur:  1");
                    return;
                case 12:
                    if (vj6Var.f412585e == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableMixDenoise empty buffer");
                        return;
                    }
                    ByteBuffer byteBufferAllocate8 = ByteBuffer.allocate(4);
                    byteBufferAllocate8.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate8.putInt(1);
                    v2protocalVar.setAppCmd(71, byteBufferAllocate8.array(), 4);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableMixDenoise:  1");
                    return;
                case 13:
                    if (vj6Var.f412585e == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableVoipOpt empty buffer");
                        return;
                    }
                    ByteBuffer byteBufferAllocate9 = ByteBuffer.allocate(4);
                    byteBufferAllocate9.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferAllocate9.putInt(1);
                    v2protocalVar.setAppCmd(72, byteBufferAllocate9.array(), 4);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableVoipOpt:  1");
                    return;
                case 14:
                    com.tencent.mm.protobuf.g gVar9 = vj6Var.f412585e;
                    if (gVar9 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteCpuFreq: empty buffer!");
                        return;
                    }
                    ByteBuffer byteBufferWrap5 = ByteBuffer.wrap(gVar9.f181696a);
                    ByteOrder byteOrder5 = ByteOrder.LITTLE_ENDIAN;
                    byteBufferWrap5.order(byteOrder5);
                    int i37 = byteBufferWrap5.getInt();
                    ByteBuffer byteBufferAllocate10 = ByteBuffer.allocate(4);
                    byteBufferAllocate10.order(byteOrder5);
                    byteBufferAllocate10.putInt((short) i37);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteCpuFreq:  " + i37);
                    int appCmd4 = v2protocalVar.setAppCmd(84, byteBufferAllocate10.array(), 4);
                    if (appCmd4 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteCpuFreq:  " + i37 + "ret: " + appCmd4 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 15:
                    com.tencent.mm.protobuf.g gVar10 = vj6Var.f412585e;
                    if (gVar10 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryTemp: empty buffer!");
                        return;
                    }
                    byte[] bArr9 = gVar10.f181696a;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryTemp:  " + bArr9);
                    int appCmd5 = v2protocalVar.setAppCmd(85, bArr9, 4);
                    if (appCmd5 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryTemp:  " + bArr9 + "ret: " + appCmd5 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 16:
                    com.tencent.mm.protobuf.g gVar11 = vj6Var.f412585e;
                    if (gVar11 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryQuan: empty buffer!");
                        return;
                    }
                    byte[] bArr10 = gVar11.f181696a;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryQuan:  " + bArr10);
                    int appCmd6 = v2protocalVar.setAppCmd(86, bArr10, 4);
                    if (appCmd6 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteBatteryQuan:  " + bArr10 + "ret: " + appCmd6 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 17:
                    com.tencent.mm.protobuf.g gVar12 = vj6Var.f412585e;
                    if (gVar12 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteLowBattery: empty buffer!");
                        return;
                    }
                    byte[] bArr11 = gVar12.f181696a;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteLowBattery:  " + bArr11);
                    int appCmd7 = v2protocalVar.setAppCmd(87, bArr11, 4);
                    if (appCmd7 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteLowBattery:  " + bArr11 + "ret: " + appCmd7 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 18:
                    if (vj6Var.f412585e != null) {
                        return;
                    }
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteProtoBuf empty buffer");
                    return;
                case 19:
                    com.tencent.mm.protobuf.g gVar13 = vj6Var.f412585e;
                    if (gVar13 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_RecoverCodec empty buffer");
                        break;
                    } else {
                        byte[] bArr12 = gVar13.f181696a;
                        if (v2protocalVar != null) {
                            ByteBuffer byteBufferWrap6 = ByteBuffer.wrap(bArr12);
                            ByteOrder byteOrder6 = ByteOrder.LITTLE_ENDIAN;
                            byteBufferWrap6.order(byteOrder6);
                            int i38 = byteBufferWrap6.getInt();
                            ByteBuffer byteBufferAllocate11 = ByteBuffer.allocate(6);
                            byteBufferAllocate11.order(byteOrder6);
                            byteBufferAllocate11.putShort((short) 5);
                            byteBufferAllocate11.putShort((short) i38);
                            byteBufferAllocate11.putShort((short) 0);
                            v2protocalVar.setAppCmd(39, byteBufferAllocate11.array(), 6);
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "jcchen CMD_VOIP_RecoverCodec:  " + i38);
                            break;
                        }
                    }
                    break;
                case 20:
                case 25:
                case 26:
                case 27:
                case 29:
                default:
                    return;
                case 21:
                    com.tencent.mm.protobuf.g gVar14 = vj6Var.f412585e;
                    if (gVar14 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteTotalCpuFreq: empty buffer!");
                        return;
                    }
                    ByteBuffer byteBufferWrap7 = ByteBuffer.wrap(gVar14.f181696a);
                    ByteOrder byteOrder7 = ByteOrder.LITTLE_ENDIAN;
                    byteBufferWrap7.order(byteOrder7);
                    int i39 = byteBufferWrap7.getInt();
                    ByteBuffer byteBufferAllocate12 = ByteBuffer.allocate(4);
                    byteBufferAllocate12.order(byteOrder7);
                    byteBufferAllocate12.putInt((short) i39);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteTotalCpuFreq:  " + i39);
                    int appCmd8 = v2protocalVar.setAppCmd(91, byteBufferAllocate12.array(), 4);
                    if (appCmd8 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_RemoteTotalCpuFreq:  " + i39 + "ret: " + appCmd8 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 22:
                    com.tencent.mm.protobuf.g gVar15 = vj6Var.f412585e;
                    if (gVar15 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "sifeng set beautyInfo for sharpen empty buffer");
                        return;
                    }
                    byte[] bArr13 = gVar15.f181696a;
                    if (bArr13.length > 0) {
                        try {
                            C(bArr13[0] != 0);
                            return;
                        } catch (Exception unused) {
                            nd4.d0.c("MicroMsg.Voip.VoipContext", "sifeng set beautyInfo for sharpen Error!");
                            return;
                        }
                    }
                    return;
                case 23:
                case 24:
                    com.tencent.mm.protobuf.g gVar16 = vj6Var.f412585e;
                    if (gVar16 == null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "anaylsis capture pause empty buffer, Error!", null);
                        return;
                    }
                    byte[] bArr14 = gVar16.f181696a;
                    int length2 = bArr14.length;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipContext", "cmdTpye  is %s and timestampe %s", Integer.valueOf(vj6Var.f412584d), Double.valueOf(l(bArr14)));
                    if (length2 > 0) {
                        try {
                            boolean z16 = vj6Var.f412584d == 24;
                            if (this.Y > l(bArr14)) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipContext", "error happened while signal un sorted", null);
                            } else {
                                this.Y = l(bArr14);
                                E(z16);
                            }
                            if (z16) {
                                v2protocalVar.setAppCmd(200, bArr14, length2);
                                return;
                            } else {
                                v2protocalVar.setAppCmd(201, bArr14, length2);
                                return;
                            }
                        } catch (Exception unused2) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipContext", "anaylsis capture pause , Error!", null);
                            return;
                        }
                    }
                    return;
                case 28:
                    com.tencent.mm.protobuf.g gVar17 = vj6Var.f412585e;
                    if (gVar17 == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteCpuHardware] empty buffer");
                        return;
                    }
                    byte[] bArr15 = gVar17.f181696a;
                    int length3 = bArr15.length;
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin: remote cpu hardware: ".concat(new String(bArr15)));
                    int appCmd9 = v2protocalVar.setAppCmd(x41.g.CTRL_INDEX, bArr15, length3);
                    if (appCmd9 < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "anlin:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetRemoteCpuHardware] remote cpu hardware: " + bArr15 + "ret: " + appCmd9 + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                        return;
                    }
                    return;
                case 30:
                    if (vj6Var.f412585e == null) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "CMD_VOIP_RemoteUserStatus empty buffer");
                        return;
                    }
                    vq6 vq6Var = (vq6) new vq6().parseFrom(vj6Var.f412585e.f181696a);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "remote user status :" + vq6Var.f412744f + " roomkey " + vq6Var.f412742d + " roomid " + vq6Var.f412743e);
                    int i46 = vq6Var.f412744f;
                    if (vq6Var.f412742d == v2protocalVar.f166841t && vq6Var.f412743e == v2protocalVar.f166832q) {
                        if (i46 != 1 && i46 != 2) {
                            if (i46 == 3) {
                                nd4.d0.c("MicroMsg.Voip.VoipContext", "get remote exit status by rudp");
                                v2protocalVar.Q1.f166663a = 116;
                                v(6, 0, "", -1);
                                return;
                            }
                            return;
                        }
                        sq6 sq6Var = new sq6();
                        sq6Var.f410113e = 1;
                        this.B.c(sq6Var, 4);
                        return;
                    }
                    nd4.d0.b("MicroMsg.Voip.VoipContext", "get remote user status, but room err, cur roomkey " + v2protocalVar.f166841t + " cur roomid " + v2protocalVar.f166832q);
                    return;
            }
            if (vj6Var.f412585e == null) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableAq empty buffer");
                return;
            }
            ByteBuffer byteBufferAllocate13 = ByteBuffer.allocate(4);
            byteBufferAllocate13.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate13.putInt(1);
            v2protocalVar.setAppCmd(48, byteBufferAllocate13.array(), 4);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "ashlynli CMD_VOIP_EnableAq:  1");
        } catch (Exception unused3) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "rudp cmd processing Error");
        }
    }

    public void x(int i16) {
        try {
            vj6 vj6Var = new vj6();
            vj6Var.f412584d = i16;
            v2protocal v2protocalVar = this.f166478x;
            if (1 == i16) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:send maxsizeformat: !!6");
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.putInt(6);
                vj6Var.f412585e = new com.tencent.mm.protobuf.g(byteBufferAllocate.array());
                v2protocalVar.setAppCmd(32, byteBufferAllocate.array(), 4);
            } else {
                vj6Var.f412585e = null;
            }
            v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
            nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[HW]:OnTransportChannelData: send RUDP data to close remote HW encoding!Type:" + i16);
        } catch (Exception unused) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "onVoipSendCloseHWEncCmd Error");
        }
    }

    public void y(int i16) {
        v2protocal v2protocalVar = this.f166478x;
        if (v2protocalVar != null) {
            try {
                if (v2protocalVar.f166841t != 0 && v2protocalVar.f166832q != 0) {
                    vj6 vj6Var = new vj6();
                    vj6Var.f412584d = 30;
                    vq6 vq6Var = new vq6();
                    vq6Var.f412742d = v2protocalVar.f166841t;
                    vq6Var.f412743e = v2protocalVar.f166832q;
                    vq6Var.f412744f = i16;
                    vj6Var.f412585e = new com.tencent.mm.protobuf.g(vq6Var.toByteArray());
                    v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "send user status " + i16 + " roomkey " + vq6Var.f412742d + " roomid " + vq6Var.f412743e);
                }
            } catch (Exception unused) {
                nd4.d0.b("MicroMsg.Voip.VoipContext", "send user status error " + i16);
            }
        }
    }

    public void z(int i16, int i17, int i18, int i19, int i26) {
        this.f166478x.f166809i0 = (int) ((i16 * Math.pow(16.0d, 7.0d)) + (i17 * Math.pow(16.0d, 6.0d)) + (i18 * Math.pow(16.0d, 4.0d)) + (i19 * Math.pow(16.0d, 2.0d)) + (i26 * Math.pow(16.0d, 0.0d)));
    }
}
