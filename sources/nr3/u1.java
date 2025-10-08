package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313870d;

    /* renamed from: e */
    public int f313871e;

    /* renamed from: f */
    public final /* synthetic */ v1 f313872f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(v1 v1Var, Continuation continuation) {
        super(continuation);
        this.f313872f = v1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$2$2$1");
        this.f313870d = obj;
        this.f313871e |= Integer.MIN_VALUE;
        Object objEmit = this.f313872f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$2$2$1");
        return objEmit;
    }
}
