package b02;

/* loaded from: classes9.dex */
public class d extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final long f10544n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ i f10545o;

    public d(i iVar, long j16) {
        this.f10545o = iVar;
        this.f10544n = j16;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteFavItemTask";
    }

    @Override // fs2.c
    public boolean i() {
        this.f10545o.f10560h.A(es2.d.f223655b, this.f10544n);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{favItemId: %d}", Long.valueOf(this.f10544n));
    }
}
