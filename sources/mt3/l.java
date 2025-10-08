package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.df5;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f306721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f306722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f306723f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(di5.l lVar, int i16, df5 df5Var) {
        super(1);
        this.f306721d = lVar;
        this.f306722e = i16;
        this.f306723f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1$2");
        try {
            this.f306721d.hashCode();
        } catch (Throwable unused) {
        }
        m2.j("CgiRequestHelper", "requestCgiAsync canceled " + this.f306722e + ' ' + this.f306723f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$$inlined$requestCgiAsync$default$1$2");
        return f0Var;
    }
}
