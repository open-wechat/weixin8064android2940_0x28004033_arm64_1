package t42;

/* loaded from: classes2.dex */
public final class w1 implements qa0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d2 f361334a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f361335b;

    public w1(d2 d2Var, di5.l lVar) {
        this.f361334a = d2Var;
        this.f361335b = lVar;
    }

    @Override // qa0.x
    public void a(qa0.z zVar) {
        di5.l lVar;
        String strJ = this.f361334a.j();
        StringBuilder sb6 = new StringBuilder("onPickImageColorFinished ");
        sb6.append(zVar != null ? Integer.valueOf(zVar.f334042a) : null);
        com.tencent.mm.sdk.platformtools.m2.e(strJ, sb6.toString(), null);
        if (zVar == null || (lVar = this.f361335b) == null) {
            return;
        }
        lVar.invoke(Integer.valueOf(zVar.f334043b));
    }
}
