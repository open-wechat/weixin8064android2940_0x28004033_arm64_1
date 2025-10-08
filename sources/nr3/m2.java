package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313759d;

    /* renamed from: e */
    public int f313760e;

    /* renamed from: f */
    public final /* synthetic */ n2 f313761f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(n2 n2Var, Continuation continuation) {
        super(continuation);
        this.f313761f = n2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$8$2$1");
        this.f313759d = obj;
        this.f313760e |= Integer.MIN_VALUE;
        Object objEmit = this.f313761f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$8$2$1");
        return objEmit;
    }
}
