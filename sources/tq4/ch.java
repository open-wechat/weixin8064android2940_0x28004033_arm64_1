package tq4;

/* loaded from: classes4.dex */
public class ch extends com.tencent.mm.modelbase.l1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f366588a;

    /* renamed from: b, reason: collision with root package name */
    public final dh f366589b;

    /* renamed from: c, reason: collision with root package name */
    public final eh f366590c = new eh();

    public ch(boolean z16) {
        this.f366588a = true;
        this.f366588a = z16;
        this.f366589b = new dh(z16);
    }

    @Override // com.tencent.mm.modelbase.l1, com.tencent.mm.network.v0
    public int getOptions() {
        return this.f366588a ? 1 : 0;
    }

    @Override // com.tencent.mm.modelbase.l1
    public og getReqObjImp() {
        return this.f366589b;
    }

    @Override // com.tencent.mm.network.v0
    public pg getRespObj() {
        return this.f366590c;
    }

    @Override // com.tencent.mm.network.v0
    public int getType() {
        return this.f366588a ? 3944 : 836;
    }

    @Override // com.tencent.mm.network.v0
    public String getUri() {
        return this.f366588a ? "/cgi-bin/micromsg-bin/fpfreshnl" : "/cgi-bin/micromsg-bin/fpfresh";
    }
}
