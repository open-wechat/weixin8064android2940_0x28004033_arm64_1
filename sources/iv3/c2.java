package iv3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c2 extends vh5.d {

    /* renamed from: d */
    public Object f272728d;

    /* renamed from: e */
    public Object f272729e;

    /* renamed from: f */
    public /* synthetic */ Object f272730f;

    /* renamed from: g */
    public final /* synthetic */ d2 f272731g;

    /* renamed from: h */
    public int f272732h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(d2 d2Var, Continuation continuation) {
        super(continuation);
        this.f272731g = d2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$emit$1");
        this.f272730f = obj;
        this.f272732h |= Integer.MIN_VALUE;
        Object objA = this.f272731g.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.adsocial.AdFireworkCheerComponent$bindComponentModel$5$2$emit$1");
        return objA;
    }
}
