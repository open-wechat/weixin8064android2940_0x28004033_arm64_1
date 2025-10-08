package od2;

/* loaded from: classes3.dex */
public final class x5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f6 f318693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(f6 f6Var) {
        super(1);
        this.f318693d = f6Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f5 it = (f5) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(it.f318128b == this.f318693d.f318152x);
    }
}
