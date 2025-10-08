package bu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.df5;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f18141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ df5 f18143f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(di5.l lVar, int i16, df5 df5Var) {
        super(1);
        this.f18141d = lVar;
        this.f18142e = i16;
        this.f18143f = df5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        try {
            this.f18141d.hashCode();
        } catch (Throwable unused) {
        }
        m2.j("CgiRequestHelper", "requestCgiAsync canceled " + this.f18142e + ' ' + this.f18143f, null);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.impl.AdJumpWxKefuClick$jumpWxKefu$1$invokeSuspend$$inlined$requestCgiAsync$default$1$2");
        return f0Var;
    }
}
