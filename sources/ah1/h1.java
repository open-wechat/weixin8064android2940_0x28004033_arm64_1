package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f3374d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f3375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f3377g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ t1 f3378h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f3379i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f3380m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ int f3381n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(long j16, String str, long j17, long j18, t1 t1Var, long j19, long j26, int i16) {
        super(0);
        this.f3374d = j16;
        this.f3375e = str;
        this.f3376f = j17;
        this.f3377g = j18;
        this.f3378h = t1Var;
        this.f3379i = j19;
        this.f3380m = j26;
        this.f3381n = i16;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("getChatPackageAsync taskId = ");
        sb6.append(this.f3374d);
        sb6.append(", conversationId = ");
        String str = this.f3375e;
        sb6.append(str);
        sb6.append(", fromTime = ");
        sb6.append(this.f3376f);
        sb6.append(", toTime = ");
        sb6.append(this.f3377g);
        m2.j("MicroMsg.RoamBackup.RoamProviderImpl", sb6.toString(), null);
        long j16 = this.f3376f;
        long j17 = this.f3377g;
        t1 t1Var = this.f3378h;
        if (j16 > j17) {
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "getChatPackageAsync fromTime > toTime, skip DB query, return", null);
            com.tencent.wechat.aff.affroam.i0 i0Var = t1Var.f3487a;
            if (i0Var != null) {
                i0Var.c(this.f3374d, true, 0L, new gf5.f0());
            }
        } else {
            oh5.o oVarA = vg1.g.f381517a.a(this.f3375e, this.f3379i, j16, j17, this.f3380m, this.f3381n, t1Var.f3494h);
            gf5.f0 f0Var = (gf5.f0) oVarA.f319915d;
            boolean zBooleanValue = ((Boolean) oVarA.f319916e).booleanValue();
            long jLongValue = ((Number) oVarA.f319917f).longValue();
            m2.j("MicroMsg.RoamBackup.RoamProviderImpl", "onGetChatPackageComplete return, conversationId = " + str + ", isLast = " + zBooleanValue + ", realOffset = " + jLongValue, null);
            com.tencent.wechat.aff.affroam.i0 i0Var2 = t1Var.f3487a;
            if (i0Var2 != null) {
                i0Var2.c(this.f3374d, zBooleanValue, jLongValue, f0Var);
            }
        }
        return oh5.f0.f319900a;
    }
}
