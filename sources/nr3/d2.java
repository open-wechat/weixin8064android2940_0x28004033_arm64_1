package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313596d;

    /* renamed from: e */
    public int f313597e;

    /* renamed from: f */
    public final /* synthetic */ e2 f313598f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(e2 e2Var, Continuation continuation) {
        super(continuation);
        this.f313598f = e2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$5$2$1");
        this.f313596d = obj;
        this.f313597e |= Integer.MIN_VALUE;
        Object objEmit = this.f313598f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$5$2$1");
        return objEmit;
    }
}
