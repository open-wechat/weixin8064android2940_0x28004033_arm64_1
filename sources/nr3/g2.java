package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313648d;

    /* renamed from: e */
    public int f313649e;

    /* renamed from: f */
    public final /* synthetic */ h2 f313650f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var, Continuation continuation) {
        super(continuation);
        this.f313650f = h2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$6$2$1");
        this.f313648d = obj;
        this.f313649e |= Integer.MIN_VALUE;
        Object objEmit = this.f313650f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$6$2$1");
        return objEmit;
    }
}
