package dv0;

import tq4.mh;
import tq4.nh;
import tq4.og;
import tq4.pg;

/* loaded from: classes11.dex */
public class z0 extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final mh f216466a;

    /* renamed from: b, reason: collision with root package name */
    public final nh f216467b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f216468c;

    public z0(boolean z16) {
        this.f216466a = new mh();
        this.f216467b = new nh();
        this.f216468c = z16;
    }

    @Override // com.tencent.mm.modelbase.l1
    public boolean getPush() {
        return this.f216468c;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f216466a;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f216467b;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return 138;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return "/cgi-bin/micromsg-bin/newsync";
    }

    public z0(nh nhVar) {
        this.f216466a = new mh();
        this.f216467b = nhVar;
        this.f216468c = true;
    }
}
