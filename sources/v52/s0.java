package v52;

/* loaded from: classes7.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f378638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f378639e;

    public s0(u0 u0Var, String str) {
        this.f378638d = u0Var;
        this.f378639e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f378638d.f378667d, "tryGetTipsBarStorage chatroomId:" + this.f378639e, null);
        dd2.v vVarAa = this.f378638d.aa();
        if ((vVarAa != null ? vVarAa.O0(this.f378639e) : 0) != 0) {
            ((rd5.t0) rd5.t0.f344539d).A(this.f378638d.f378669f);
            dd2.v vVarAa2 = this.f378638d.aa();
            if (vVarAa2 != null) {
                vVarAa2.R0(this.f378639e);
            }
        }
    }
}
