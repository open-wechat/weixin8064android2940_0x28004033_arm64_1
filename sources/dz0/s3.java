package dz0;

/* loaded from: classes9.dex */
public final class s3 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t32.t f217370d;

    public s3(t32.t tVar) {
        this.f217370d = tVar;
    }

    @Override // nt0.n9
    public boolean a() {
        return false;
    }

    @Override // nt0.n9
    public void c() {
        StringBuilder sb6 = new StringBuilder("delete msg end... ");
        t32.t tVar = this.f217370d;
        sb6.append(tVar.f360518y1);
        sb6.append(' ');
        sb6.append(tVar.field_sessionId);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCommonFeatureService", sb6.toString(), null);
    }
}
