package gk;

/* loaded from: classes13.dex */
public class g implements v65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f247779a;

    public g(u uVar) {
        this.f247779a = uVar;
    }

    @Override // v65.e
    public void b() {
        u uVar = this.f247779a;
        if (uVar.h() == null || uVar.d() == null) {
            return;
        }
        uVar.h().set(((ul.d) uVar.d()).f373949f);
        if (uVar.G == null) {
            u.F(uVar, 300L, false, false);
        }
        u.G(uVar);
        uVar.r();
    }

    @Override // v65.e
    public void onStart() {
        this.f247779a.C = false;
    }
}
