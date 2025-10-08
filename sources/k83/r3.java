package k83;

/* loaded from: classes7.dex */
public final class r3 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f287601d;

    public r3(d4 d4Var) {
        this.f287601d = d4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallWindow", "click small view and time is up we remove it..", null);
        d4 d4Var = this.f287601d;
        d4Var.g(false);
        com.tencent.mm.sdk.platformtools.e4 e4Var = d4Var.f287351h;
        if (e4Var == null) {
            return true;
        }
        e4Var.d();
        return true;
    }
}
