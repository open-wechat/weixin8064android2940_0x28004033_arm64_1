package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public Object f306704d;

    /* renamed from: e */
    public Object f306705e;

    /* renamed from: f */
    public int f306706f;

    /* renamed from: g */
    public /* synthetic */ Object f306707g;

    /* renamed from: h */
    public final /* synthetic */ o f306708h;

    /* renamed from: i */
    public int f306709i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, Continuation continuation) {
        super(continuation);
        this.f306708h = oVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$fetchAndApplyModelBySnsInfo$1");
        this.f306707g = obj;
        this.f306709i |= Integer.MIN_VALUE;
        Object objG = this.f306708h.g(null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdContinuousCountModelManager$fetchAndApplyModelBySnsInfo$1");
        return objG;
    }
}
