package com.tencent.mm.modelbase;

import nt0.p8;
import tq4.fg;
import tq4.gg;
import tq4.lf;
import tq4.og;
import tq4.pf;

/* loaded from: classes11.dex */
public abstract class l1 implements com.tencent.mm.network.v0 {
    private static final String TAG = "MicroMsg.MMReqRespBase";
    private boolean isBindCellular;
    private og req;
    private String reqHost;
    private boolean isUserCmd = false;
    private boolean isSingleSession = true;
    private int encryptAlgo = 0;
    private int newdnsBusinessType = 0;

    public static void fillBaseReq(og ogVar, l1 l1Var) {
        int iB;
        ogVar.setDeviceID(vn.w0.k());
        int i16 = lf.f366620a;
        ogVar.setDeviceType(vn.q.f384892a);
        ogVar.setClientVersion(lf.f366626g);
        if (com.tencent.mm.sdk.platformtools.a3.s()) {
            iB = com.tencent.mm.network.u2.c().f67861n.f67779n;
        } else {
            gg ggVar = fg.f366597a;
            iB = ggVar != null ? ((p8) ggVar).b() : 0;
        }
        ogVar.setUin(iB);
        if (!pf.f366649a) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths check cgi[%s] USE_ECDH[%s] accHasReady[%s] ", Integer.valueOf(ogVar.getCmdId()), Boolean.valueOf(pf.f366649a), Boolean.valueOf(rg0.j1.a()));
            return;
        }
        int type = l1Var.getType();
        boolean z16 = a.f66476a;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths check cgi[%s] accHasReady openSwitch[%s] ", Integer.valueOf(type), Boolean.valueOf(z16));
        if (z16) {
            if (!j.c(ogVar.getCmdId())) {
                l1Var.setSingleSession(false);
            }
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths UseAesGcmSessionKeySwitch open cgi[%s] singleSession[%s]", Integer.valueOf(type), Boolean.valueOf(l1Var.isSingleSession()));
        } else if (a.f66478c.contains(Integer.valueOf(type))) {
            com.tencent.mm.sdk.platformtools.m2.j(TAG, "summerauths check cgi list found cgi[%s] singleSession[%s]", Integer.valueOf(type), Boolean.valueOf(l1Var.isSingleSession()));
            if (j.c(ogVar.getCmdId())) {
                return;
            }
            l1Var.setSingleSession(false);
        }
    }

    @Override // com.tencent.mm.network.v0
    public int getEncryptAlgo() {
        return this.encryptAlgo;
    }

    @Override // com.tencent.mm.network.v0
    public boolean getIsLongPolling() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public boolean getIsUserCmd() {
        return this.isUserCmd;
    }

    @Override // com.tencent.mm.network.v0
    public int getLongPollingTimeout() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getNewDNSBusinessType() {
        return this.newdnsBusinessType;
    }

    @Override // com.tencent.mm.network.v0
    public int getNewExtFlags() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getOptions() {
        return 0;
    }

    public boolean getPush() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public String getReqHost() {
        return this.reqHost;
    }

    @Override // com.tencent.mm.network.v0
    public final og getReqObj() {
        if (this.req == null) {
            og reqObjImp = getReqObjImp();
            this.req = reqObjImp;
            fillBaseReq(reqObjImp, this);
        }
        return this.req;
    }

    public abstract og getReqObjImp();

    @Override // com.tencent.mm.network.v0
    public int getTimeOut() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public byte[] getTransHeader() {
        return null;
    }

    @Override // com.tencent.mm.network.v0
    public boolean isBindCellular() {
        return this.isBindCellular;
    }

    @Override // com.tencent.mm.network.v0
    public boolean isSingleSession() {
        return this.isSingleSession;
    }

    @Override // com.tencent.mm.network.v0
    public boolean keepAlive() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public void setBindCellular(boolean z16) {
        this.isBindCellular = z16;
    }

    @Override // com.tencent.mm.network.v0
    public void setConnectionInfo(String str) {
    }

    @Override // com.tencent.mm.network.v0
    public void setEncryptAlgo(int i16) {
        this.encryptAlgo = i16;
    }

    public void setIsUserCmd(boolean z16) {
        this.isUserCmd = z16;
    }

    @Override // com.tencent.mm.network.v0
    public void setNewDNSBusinessType(int i16) {
        this.newdnsBusinessType = i16;
    }

    @Override // com.tencent.mm.network.v0
    public void setReqHost(String str) {
        this.reqHost = str;
    }

    @Override // com.tencent.mm.network.v0
    public void setSingleSession(boolean z16) {
        this.isSingleSession = z16;
    }
}
