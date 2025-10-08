package kotlinx.coroutines;

/* loaded from: classes12.dex */
public final class w1 extends y1 {

    /* renamed from: f, reason: collision with root package name */
    public final q f293341f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a2 f293342g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(a2 a2Var, long j16, q qVar) {
        super(j16);
        this.f293342g = a2Var;
        this.f293341f = qVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((r) this.f293341f).t(this.f293342g, oh5.f0.f319900a);
    }

    @Override // kotlinx.coroutines.y1
    public String toString() {
        return super.toString() + this.f293341f;
    }
}
