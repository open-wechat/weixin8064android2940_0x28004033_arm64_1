package f12;

/* loaded from: classes12.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f225546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(s1 s1Var) {
        super(0);
        this.f225546d = s1Var;
    }

    @Override // di5.a
    public Object invoke() {
        s1 s1Var = this.f225546d;
        if (s1Var.f225583i.compareAndSet(false, true)) {
            s1Var.Ca("processBackground");
        }
        return oh5.f0.f319900a;
    }
}
