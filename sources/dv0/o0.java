package dv0;

import tq4.lf;
import tq4.og;
import tq4.oh;
import tq4.pg;
import tq4.ph;

/* loaded from: classes11.dex */
public class o0 implements com.tencent.mm.network.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh f216391a = new oh();

    /* renamed from: b, reason: collision with root package name */
    public final ph f216392b = new ph();

    /* renamed from: c, reason: collision with root package name */
    public int f216393c;

    @Override // com.tencent.mm.network.v0
    public int getEncryptAlgo() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public boolean getIsLongPolling() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public boolean getIsUserCmd() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public int getLongPollingTimeout() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getNewDNSBusinessType() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getNewExtFlags() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getOptions() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public String getReqHost() {
        return "";
    }

    @Override // com.tencent.mm.network.v0
    public og getReqObj() {
        String strK = vn.w0.k();
        oh ohVar = this.f216391a;
        ohVar.setDeviceID(strK);
        int i16 = lf.f366620a;
        ohVar.setDeviceType(vn.q.f384892a);
        ohVar.setClientVersion(lf.f366626g);
        ohVar.setUin(this.f216393c);
        return ohVar;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216392b;
    }

    @Override // com.tencent.mm.network.v0
    public int getTimeOut() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public byte[] getTransHeader() {
        return null;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 268369922;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }

    @Override // com.tencent.mm.network.v0
    public boolean isBindCellular() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public boolean isSingleSession() {
        return true;
    }

    @Override // com.tencent.mm.network.v0
    public boolean keepAlive() {
        return false;
    }

    @Override // com.tencent.mm.network.v0
    public void setBindCellular(boolean z16) {
    }

    @Override // com.tencent.mm.network.v0
    public void setConnectionInfo(String str) {
    }

    @Override // com.tencent.mm.network.v0
    public void setEncryptAlgo(int i16) {
    }

    @Override // com.tencent.mm.network.v0
    public void setNewDNSBusinessType(int i16) {
    }

    @Override // com.tencent.mm.network.v0
    public void setReqHost(String str) {
    }

    @Override // com.tencent.mm.network.v0
    public void setSingleSession(boolean z16) {
    }
}
