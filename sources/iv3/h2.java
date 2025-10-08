package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class h2 extends vh5.d {

    /* renamed from: d */
    public Object f272814d;

    /* renamed from: e */
    public /* synthetic */ Object f272815e;

    /* renamed from: f */
    public final /* synthetic */ i2 f272816f;

    /* renamed from: g */
    public int f272817g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var, Continuation continuation) {
        super(continuation);
        this.f272816f = i2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$emit$1");
        this.f272815e = obj;
        this.f272817g |= Integer.MIN_VALUE;
        Object objA = this.f272816f.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$6$1$1$emit$1");
        return objA;
    }
}
