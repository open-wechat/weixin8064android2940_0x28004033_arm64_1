package tq4;

/* loaded from: classes4.dex */
public class fh extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f366598a;

    /* renamed from: b, reason: collision with root package name */
    public final gh f366599b;

    /* renamed from: c, reason: collision with root package name */
    public final hh f366600c = new hh();

    public fh(boolean z16) {
        this.f366598a = true;
        this.f366598a = z16;
        this.f366599b = new gh(z16);
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return this.f366598a ? 1 : 0;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f366599b;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f366600c;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return this.f366598a ? 3789 : 3644;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return this.f366598a ? "/cgi-bin/micromsg-bin/fpinitnl" : "/cgi-bin/micromsg-bin/fpinit";
    }
}
