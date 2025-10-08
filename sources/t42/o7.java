package t42;

/* loaded from: classes2.dex */
public final class o7 implements qa0.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y7 f361143a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f361144b;

    public o7(y7 y7Var, di5.l lVar) {
        this.f361143a = y7Var;
        this.f361144b = lVar;
    }

    @Override // qa0.x
    public void a(qa0.z zVar) {
        di5.l lVar;
        String str = this.f361143a.f361389v;
        StringBuilder sb6 = new StringBuilder("onPickImageColorFinished ");
        sb6.append(zVar != null ? Integer.valueOf(zVar.f334042a) : null);
        com.tencent.mm.sdk.platformtools.m2.e(str, sb6.toString(), null);
        if (zVar == null || (lVar = this.f361144b) == null) {
            return;
        }
        lVar.invoke(Integer.valueOf(zVar.f334043b));
    }
}
