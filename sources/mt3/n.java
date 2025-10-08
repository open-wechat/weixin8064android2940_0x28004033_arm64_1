package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n extends vh5.d {

    /* renamed from: d */
    public Object f306746d;

    /* renamed from: e */
    public /* synthetic */ Object f306747e;

    /* renamed from: f */
    public final /* synthetic */ o f306748f;

    /* renamed from: g */
    public int f306749g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, Continuation continuation) {
        super(continuation);
        this.f306748f = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$1");
        this.f306747e = obj;
        this.f306749g |= Integer.MIN_VALUE;
        o oVar = this.f306748f;
        SnsMethodCalculate.markStartTimeMs("access$requestNumberTitle", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager");
        Object objI = oVar.i(null, null, null, 0, this);
        SnsMethodCalculate.markEndTimeMs("access$requestNumberTitle", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager");
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$requestNumberTitle$1");
        return objI;
    }
}
