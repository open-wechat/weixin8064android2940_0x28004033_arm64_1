package sg1;

import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f355903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f355904e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(x0 x0Var, long j16) {
        super(1);
        this.f355903d = x0Var;
        this.f355904e = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.wechat.aff.migration.g gVar = this.f355903d.f355973b;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
        gVar.S(this.f355904e, new ArrayList());
        return oh5.f0.f319900a;
    }
}
