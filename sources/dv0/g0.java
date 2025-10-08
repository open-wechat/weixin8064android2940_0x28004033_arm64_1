package dv0;

import tq4.lf;
import tq4.mh;
import tq4.nh;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public class g0 implements com.tencent.mm.network.v0 {

    /* renamed from: a, reason: collision with root package name */
    public final mh f216321a;

    /* renamed from: b, reason: collision with root package name */
    public final nh f216322b;

    /* renamed from: c, reason: collision with root package name */
    public int f216323c;

    public g0(boolean z16) {
        this.f216321a = new mh();
        this.f216322b = new nh();
    }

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
        mh mhVar = this.f216321a;
        mhVar.setDeviceID(strK);
        int i16 = lf.f366620a;
        mhVar.setDeviceType(vn.q.f384892a);
        mhVar.setClientVersion(lf.f366626g);
        mhVar.setUin(this.f216323c);
        return mhVar;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216322b;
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
        return 138;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/newsync";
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

    public g0(nh nhVar) {
        this.f216321a = new mh();
        this.f216322b = nhVar;
    }
}
