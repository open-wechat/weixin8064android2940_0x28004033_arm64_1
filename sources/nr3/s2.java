package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313838d;

    /* renamed from: e */
    public int f313839e;

    /* renamed from: f */
    public final /* synthetic */ t2 f313840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(t2 t2Var, Continuation continuation) {
        super(continuation);
        this.f313840f = t2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$$inlined$map$1$2$1");
        this.f313838d = obj;
        this.f313839e |= Integer.MIN_VALUE;
        Object objEmit = this.f313840f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getLikeFlowWithDefault$$inlined$map$1$2$1");
        return objEmit;
    }
}
