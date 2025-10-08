package ei0;

/* loaded from: classes.dex */
public final class r1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AssertionError f221474d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(AssertionError assertionError) {
        super(0);
        this.f221474d = assertionError;
    }

    @Override // di5.a
    public Object invoke() {
        return "failed. because " + this.f221474d.getMessage();
    }
}
