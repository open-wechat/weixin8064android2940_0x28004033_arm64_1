package com.tencent.mm.modelbase;

import com.tencent.mm.network.BufToRespRes;
import com.tencent.mm.network.ReqInfo;
import com.tencent.mm.network.ReqToBufRes;
import com.tencent.mm.network.RespInfo;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.protocal.MMProtocalJni;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.p8;
import tq4.og;
import tq4.pg;
import tq4.qh;
import tq4.rh;
import tq4.wf;
import tq4.zf;
import wq4.jl5;
import wq4.lc0;

/* loaded from: classes11.dex */
public class y2 extends com.tencent.mm.network.w0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f66742d;

    /* renamed from: e, reason: collision with root package name */
    public final au0.h0 f66743e;

    /* renamed from: f, reason: collision with root package name */
    public final wf f66744f;

    /* renamed from: g, reason: collision with root package name */
    public final zf f66745g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f66746h;

    public y2(com.tencent.mm.network.v0 v0Var, com.tencent.mm.sdk.platformtools.q3 q3Var, au0.h0 h0Var) {
        this.f66742d = v0Var;
        this.f66744f = new u2(v0Var.getReqObj(), v0Var.getType());
        this.f66745g = new b3(v0Var.getRespObj(), v0Var.getType());
        this.f66746h = q3Var;
        this.f66743e = h0Var;
    }

    @Override // com.tencent.mm.network.z0
    public int Hb() {
        byte[] bArr;
        int type = getType();
        com.tencent.mm.network.v0 v0Var = this.f66742d;
        if (type != 126) {
            if (type == 252 || type == 763 || type == 701 || type == 702) {
                return p8.a(v0Var);
            }
            return -1;
        }
        qh qhVar = (qh) v0Var.getReqObj();
        rh rhVar = (rh) v0Var.getRespObj();
        qhVar.getClass();
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespReg2", "summerauth decodeAndRetriveAccInfo type:%d, stack[%s]", 126, new c4());
        int i16 = rhVar.f366666f;
        if (i16 != 0) {
            return i16;
        }
        jl5 jl5Var = rhVar.f366661a.f404968J;
        if (jl5Var != null) {
            int i17 = jl5Var.f402523g;
            lc0 lc0Var = jl5Var.f402521e;
            byte[] bArrD = yy0.j1.d(jl5Var.f402524h);
            byte[] bArrD2 = yy0.j1.d(jl5Var.f402525i);
            byte[] bArrD3 = yy0.j1.d(jl5Var.f402522f);
            int i18 = lc0Var.f403947e.f405658d;
            x8.G1(x8.j(bArrD3));
            x8.G1(x8.j(bArrD));
            x8.G1(x8.j(bArrD2));
            byte[] bArrD4 = yy0.j1.d(lc0Var.f403947e);
            byte[] bArr2 = qhVar.f366658b;
            if (x8.M0(bArrD4)) {
                bArr = null;
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMReqRespReg2", "summerauth svr ecdh key is null!", null);
            } else {
                int length = bArrD4.length;
                x8.G1(x8.j(bArrD4));
                x8.G1(x8.j(bArr2));
                PByteArray pByteArray = new PByteArray();
                int iComputerKeyWithAllStr = MMProtocalJni.computerKeyWithAllStr(lc0Var.f403946d, bArrD4, bArr2, pByteArray, 0);
                bArr = pByteArray.value;
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(iComputerKeyWithAllStr);
                objArr[1] = Integer.valueOf(bArr != null ? bArr.length : -1);
                objArr[2] = x8.G1(x8.j(bArr));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMReqRespReg2", "summerauth ComputerKeyWithAllStr ret:%d, agreedECDHKey len: %d, values:%s", objArr);
            }
            rhVar.f366662b = bArr != null ? bArr : new byte[0];
            if ((i17 & 4) == 0) {
                rhVar.a(bArrD3, bArrD, bArrD2);
                rhVar.f366666f = 1;
            } else if (x8.M0(bArr)) {
                rhVar.a(new byte[0], bArrD, bArrD2);
                rhVar.f366666f = 2;
            } else {
                byte[] bArrAesDecrypt = MMProtocalJni.aesDecrypt(bArrD3, bArr);
                x8.j(bArrD3);
                x8.G1(x8.j(bArrAesDecrypt));
                if (x8.M0(bArrAesDecrypt)) {
                    rhVar.a(new byte[0], bArrD, bArrD2);
                    rhVar.f366666f = 2;
                } else {
                    x8.G1(x8.j(bArrAesDecrypt));
                    rhVar.a(bArrAesDecrypt, bArrD, bArrD2);
                    rhVar.f366666f = 1;
                }
            }
        } else {
            rhVar.a(new byte[0], new byte[0], new byte[0]);
            rhVar.f366666f = 2;
        }
        return rhVar.f366666f;
    }

    @Override // com.tencent.mm.network.z0
    public String I6() {
        return this.f66742d.getReqObj().getCgiVerifyPrivateKey();
    }

    @Override // com.tencent.mm.network.z0
    public RespInfo Ld(byte[] bArr) {
        com.tencent.mm.network.v0 v0Var = this.f66742d;
        pg respObj = v0Var.getRespObj();
        og reqObj = v0Var.getReqObj();
        zf zfVar = this.f66745g;
        byte[] bArr2 = ((b3) zfVar).f66493g;
        String errMsg = respObj.getErrMsg();
        int retCode = respObj.getRetCode();
        String cgiVerifyPublicKey = reqObj.getCgiVerifyPublicKey();
        String cgiVerifyPrivateKey = reqObj.getCgiVerifyPrivateKey();
        int iHashCode = v0Var.hashCode();
        ((b3) zfVar).u8(bArr);
        return new RespInfo(bArr2, errMsg, retCode, cgiVerifyPublicKey, cgiVerifyPrivateKey, iHashCode);
    }

    @Override // com.tencent.mm.network.z0
    public String Sf() {
        return this.f66742d.getReqObj().getCgiVerifyPublicKey();
    }

    @Override // com.tencent.mm.network.z0
    public ReqInfo Xe(int i16) {
        ((u2) this.f66744f).a(i16);
        return vb();
    }

    @Override // com.tencent.mm.network.z0
    public void Ye(com.tencent.mm.network.k0 k0Var, int i16, int i17) {
        this.f66746h.post(new w2(this, k0Var, i16, i17));
    }

    @Override // com.tencent.mm.network.z0
    public int c2() {
        return this.f66742d.hashCode();
    }

    @Override // com.tencent.mm.network.z0
    public int getNewExtFlags() {
        return this.f66742d.getNewExtFlags();
    }

    @Override // com.tencent.mm.network.z0
    public wf getReqObj() {
        return this.f66744f;
    }

    @Override // com.tencent.mm.network.z0
    public zf getRespObj() {
        return this.f66745g;
    }

    @Override // com.tencent.mm.network.z0
    public byte[] getTransHeader() {
        return this.f66742d.getTransHeader();
    }

    @Override // com.tencent.mm.network.z0
    public int getType() {
        return this.f66742d.getType();
    }

    @Override // com.tencent.mm.network.z0
    public String getUri() {
        return this.f66742d.getUri();
    }

    @Override // com.tencent.mm.network.z0
    public boolean isSingleSession() {
        return this.f66742d.isSingleSession();
    }

    @Override // com.tencent.mm.network.z0
    public BufToRespRes lb(int i16, byte[] bArr) {
        u2 u2Var = (u2) this.f66744f;
        byte[] bArrE6 = u2Var.e6();
        long eCDHEngine = u2Var.getECDHEngine();
        b3 b3Var = (b3) this.f66745g;
        boolean zYc = b3Var.yc(i16, bArr, bArrE6, eCDHEngine);
        byte[] bArr2 = b3Var.f66493g;
        int iSa = b3Var.Sa();
        int iZ7 = b3Var.z7();
        int serverSequenceId = b3Var.f66491e.getServerSequenceId();
        int cmdId = b3Var.f66491e.getCmdId();
        boolean zH2 = u2Var.H2();
        boolean zK7 = u2Var.k7();
        return new BufToRespRes(bArr2, zYc ? 1 : 0, iSa, iZ7, serverSequenceId, cmdId, zH2 ? 1 : 0, zK7 ? 1 : 0, this.f66742d.getUri());
    }

    @Override // com.tencent.mm.network.z0
    public ReqToBufRes n8(int i16, byte[] bArr, String str, int i17, int i18, int i19, int i26, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i27, boolean z16, byte[] bArr5, boolean z17, int i28, boolean z18, boolean z19, boolean z26) {
        wf wfVar = this.f66744f;
        if (z26) {
            ((u2) wfVar).Dg(z19);
        }
        u2 u2Var = (u2) wfVar;
        u2Var.sa(bArr);
        if (z17) {
            u2Var.Z7(bArr5);
        }
        com.tencent.mm.network.v0 v0Var = this.f66742d;
        if (i16 != 0) {
            u2Var.C2(i16);
            u2Var.f66716f = v0Var.getTransHeader();
        }
        if (z18) {
            u2Var.getClass();
            if (vs4.c.a() || v55.c1.f378898a.a()) {
                u2Var.f66720m = i28;
            }
        }
        u2Var.d(i18);
        u2Var.a(i19);
        v0Var.setReqHost(str);
        v0Var.setEncryptAlgo(i17);
        return new ReqToBufRes(u2Var.f66719i, u2Var.n2(i26, bArr2, i17, bArr3, bArr4, i27, z16) ? 1 : 0);
    }

    @Override // com.tencent.mm.network.z0
    public void p6(int i16) {
        au0.h0 h0Var = this.f66743e;
        if (h0Var != null) {
            h0Var.g(i16);
        }
    }

    @Override // com.tencent.mm.network.z0
    public void q2(com.tencent.mm.network.k0 k0Var, int i16, int i17, String str) {
        this.f66746h.post(new v2(this, i16, i17, str));
    }

    @Override // com.tencent.mm.network.z0
    public void setEncryptAlgo(int i16) {
        this.f66742d.setEncryptAlgo(i16);
    }

    @Override // com.tencent.mm.network.z0
    public void setReqHost(String str) {
        this.f66742d.setReqHost(str);
    }

    @Override // com.tencent.mm.network.z0
    public void setSingleSession(boolean z16) {
        this.f66742d.setSingleSession(z16);
    }

    @Override // com.tencent.mm.network.z0
    public void t9(Map map) {
        ((b3) this.f66745g).f66491e.setMMNativeNetTaskAdapterProfile(map);
    }

    @Override // com.tencent.mm.network.z0
    public ReqInfo vb() {
        com.tencent.mm.network.v0 v0Var = this.f66742d;
        int type = v0Var.getType();
        String uri = v0Var.getUri();
        boolean zKeepAlive = v0Var.keepAlive();
        u2 u2Var = (u2) this.f66744f;
        int cmdId = u2Var.f66717g.getCmdId();
        int options = v0Var.getOptions();
        boolean shortSupport = u2Var.f66717g.getShortSupport();
        boolean isLongPolling = v0Var.getIsLongPolling();
        int newDNSBusinessType = v0Var.getNewDNSBusinessType();
        int timeOut = v0Var.getTimeOut();
        int longPollingTimeout = v0Var.getLongPollingTimeout();
        boolean isUserCmd = v0Var.getIsUserCmd();
        int iHashCode = v0Var.hashCode();
        int newExtFlags = v0Var.getNewExtFlags();
        boolean zIsSingleSession = v0Var.isSingleSession();
        boolean zH2 = u2Var.H2();
        return new ReqInfo(type, uri, zKeepAlive ? 1 : 0, cmdId, options, shortSupport ? 1 : 0, isLongPolling ? 1 : 0, newDNSBusinessType, timeOut, longPollingTimeout, isUserCmd ? 1 : 0, iHashCode, newExtFlags, zIsSingleSession ? 1 : 0, zH2 ? 1 : 0, v0Var.isBindCellular());
    }

    @Override // com.tencent.mm.network.z0
    public void xd(com.tencent.mm.network.r rVar, com.tencent.mm.network.k0 k0Var, int i16, int i17) {
        this.f66746h.post(new x2(this, k0Var, i16, i17));
    }
}
