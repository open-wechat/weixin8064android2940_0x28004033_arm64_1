package pr3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f330302d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f330303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n1 n1Var, n nVar) {
        super(1);
        this.f330302d = n1Var;
        this.f330303e = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$1");
        StringBuilder sb6 = new StringBuilder("request invokeOnCancellation, net scene type is ");
        n1 n1Var = this.f330302d;
        sb6.append(n1Var.getType());
        m2.j("AdHalfScreenJumpHelper", sb6.toString(), null);
        j1.d().s(n1Var.getType(), this.f330303e);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenJumpHelper$request$2$1");
        return f0Var;
    }
}
