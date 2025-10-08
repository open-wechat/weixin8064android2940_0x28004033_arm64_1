package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class q1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313812d;

    /* renamed from: e */
    public int f313813e;

    /* renamed from: f */
    public final /* synthetic */ r1 f313814f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(r1 r1Var, Continuation continuation) {
        super(continuation);
        this.f313814f = r1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$10$2$1");
        this.f313812d = obj;
        this.f313813e |= Integer.MIN_VALUE;
        Object objEmit = this.f313814f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$10$2$1");
        return objEmit;
    }
}
