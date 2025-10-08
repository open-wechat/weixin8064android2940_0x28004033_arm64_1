package xm2;

/* loaded from: classes2.dex */
public final class e9 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f9 f424895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e9(f9 f9Var) {
        super(1);
        this.f424895d = f9Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StringBuilder sb6 = new StringBuilder("$");
        StringBuilder sb7 = new StringBuilder("tabType:");
        f9 f9Var = this.f424895d;
        sb7.append(f9Var.f424911d.f424993g);
        sb7.append('.');
        sb7.append(f9Var.hashCode());
        sb6.append(sb7.toString());
        sb6.append(" onFeedSelect -> ");
        sb6.append(iIntValue);
        sb6.append('.');
        vc5.g.c("FinderViewVideoCore", sb6.toString());
        return oh5.f0.f319900a;
    }
}
