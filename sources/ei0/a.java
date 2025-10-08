package ei0;

/* loaded from: classes3.dex */
public final class a implements wi0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f221377a;

    public a(v0 v0Var) {
        this.f221377a = v0Var;
    }

    @Override // wi0.b
    public void a() {
        wm0.o oVar = this.f221377a.f221507v;
        if (oVar != null) {
            oVar.t(true, false, 1);
        }
    }

    @Override // wi0.b
    public void b() {
        wm0.o oVar = this.f221377a.f221507v;
        if (oVar != null) {
            oVar.t(false, false, 1);
        }
    }

    @Override // wi0.b
    public boolean c(float f16, float f17, int i16, int i17, long j16) {
        wm0.o oVar = this.f221377a.f221507v;
        if (oVar == null) {
            return false;
        }
        oVar.g(f16, f17, i16, i17, j16);
        return false;
    }

    @Override // wi0.b
    public boolean e(float f16, float f17) {
        return false;
    }
}
