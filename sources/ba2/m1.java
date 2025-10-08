package ba2;

/* loaded from: classes3.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q1 f13810d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(q1 q1Var) {
        super(1);
        this.f13810d = q1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        z52.h hVar = (z52.h) obj;
        q1 q1Var = this.f13810d;
        if (hVar != null) {
            q1Var.B(hVar);
            q1Var.z();
        }
        q1Var.D(q1Var.f13848t, false);
        return oh5.f0.f319900a;
    }
}
