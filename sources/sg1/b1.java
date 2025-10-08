package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355805d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355806e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f355807f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(m1 m1Var, long j16, long j17) {
        super(1);
        this.f355805d = m1Var;
        this.f355806e = j16;
        this.f355807f = j17;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m1 m1Var = this.f355805d;
        m2.j(m1Var.f355884a, "[getChatPackageAsync] Task is cancelled, taskId=" + this.f355806e, null);
        com.tencent.wechat.aff.migration.a aVar = m1Var.f355887d;
        if (aVar != null) {
            aVar.c(this.f355806e, true, this.f355807f, new gf5.f0());
        }
        return oh5.f0.f319900a;
    }
}
