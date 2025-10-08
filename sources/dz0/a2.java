package dz0;

/* loaded from: classes.dex */
public final class a2 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f217055d;

    public a2(di5.l lVar) {
        this.f217055d = lVar;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        di5.l lVar;
        if (!z17 || (lVar = this.f217055d) == null) {
            return;
        }
        lVar.invoke(Boolean.valueOf(z16));
    }
}
