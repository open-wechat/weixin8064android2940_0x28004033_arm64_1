package v52;

/* loaded from: classes4.dex */
public final class l3 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b5 f378560a;

    public l3(b5 b5Var) {
        this.f378560a = b5Var;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        b5 b5Var = this.f378560a;
        if (b5Var != null) {
            b5Var.a(Boolean.valueOf(i16 != 2));
        }
    }
}
