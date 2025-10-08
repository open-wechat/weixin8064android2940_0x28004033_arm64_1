package sg1;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f355928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(x0 x0Var, long j16) {
        super(1);
        this.f355928d = x0Var;
        this.f355929e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.wechat.aff.migration.g gVar = this.f355928d.f355973b;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
        gVar.m(this.f355929e, new ArrayList());
        return oh5.f0.f319900a;
    }
}
