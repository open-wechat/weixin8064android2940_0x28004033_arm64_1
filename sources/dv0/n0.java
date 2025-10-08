package dv0;

import tq4.og;
import tq4.oh;
import tq4.pg;
import tq4.ph;

/* loaded from: classes11.dex */
public class n0 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final oh f216385a = new oh();

    /* renamed from: b, reason: collision with root package name */
    public final ph f216386b = new ph();

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getEncryptAlgo() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public String getReqHost() {
        return "";
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f216385a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216386b;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getTimeOut() {
        return 0;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 268369922;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return null;
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public void setEncryptAlgo(int i16) {
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public void setReqHost(String str) {
    }
}
