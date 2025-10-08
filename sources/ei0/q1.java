package ei0;

/* loaded from: classes.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Exception f221469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(Exception exc) {
        super(0);
        this.f221469d = exc;
    }

    @Override // di5.a
    public Object invoke() {
        return "failed. because " + this.f221469d.getMessage();
    }
}
