package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f355792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355793e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m1 f355794f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f355795g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f355796h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f355797i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f355798m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f355799n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f355800o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(long j16, long j17, m1 m1Var, long j18, long j19, boolean z16, String str, long j26, int i16, Continuation continuation) {
        super(2, continuation);
        this.f355792d = j16;
        this.f355793e = j17;
        this.f355794f = m1Var;
        this.f355795g = j18;
        this.f355796h = j19;
        this.f355797i = z16;
        this.f355798m = str;
        this.f355799n = j26;
        this.f355800o = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f355792d, this.f355793e, this.f355794f, this.f355795g, this.f355796h, this.f355797i, this.f355798m, this.f355799n, this.f355800o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a1 a1Var = (a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = this.f355792d;
        long j17 = this.f355793e;
        m1 m1Var = this.f355794f;
        if (j16 > j17) {
            m2.j(m1Var.f355884a, "[getChatPackageAsync] fromTime > toTime, skip DB query, return", null);
            com.tencent.wechat.aff.migration.a aVar2 = m1Var.f355887d;
            if (aVar2 != null) {
                aVar2.c(this.f355795g, true, this.f355796h, new gf5.f0());
            }
        } else {
            oh5.o oVarA = vg1.g.f381517a.a(this.f355798m, this.f355799n, j16, j17, this.f355796h, this.f355800o, new wg1.a(false, this.f355797i));
            gf5.f0 f0Var = (gf5.f0) oVarA.f319915d;
            boolean zBooleanValue = ((Boolean) oVarA.f319916e).booleanValue();
            long jLongValue = ((Number) oVarA.f319917f).longValue();
            m2.j(m1Var.f355884a, "[getChatPackageAsync] taskId=" + this.f355795g + ", isDone=" + zBooleanValue + ", afterOffset=" + jLongValue, null);
            com.tencent.wechat.aff.migration.a aVar3 = m1Var.f355887d;
            if (aVar3 != null) {
                aVar3.c(this.f355795g, zBooleanValue, jLongValue, f0Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
