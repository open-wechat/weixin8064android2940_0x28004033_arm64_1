package fl0;

import com.tencent.mm.matrix.battery.AccBinderCallsStats;

/* loaded from: classes11.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f231122d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AccBinderCallsStats f231123e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(u0 u0Var, AccBinderCallsStats accBinderCallsStats) {
        super(0);
        this.f231122d = u0Var;
        this.f231123e = accBinderCallsStats;
    }

    @Override // di5.a
    public Object invoke() {
        this.f231122d.c().merge(this.f231123e);
        return oh5.f0.f319900a;
    }
}
