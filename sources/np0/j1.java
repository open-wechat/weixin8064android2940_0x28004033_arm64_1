package np0;

/* loaded from: classes6.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f313138d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313139e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(u2 u2Var, j2 j2Var) {
        super(1);
        this.f313138d = u2Var;
        this.f313139e = j2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        this.f313138d.J();
        this.f313139e.l4(fFloatValue);
        return oh5.f0.f319900a;
    }
}
