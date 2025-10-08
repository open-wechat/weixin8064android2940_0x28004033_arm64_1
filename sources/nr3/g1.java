package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class g1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313645d;

    /* renamed from: e */
    public int f313646e;

    /* renamed from: f */
    public final /* synthetic */ h1 f313647f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(h1 h1Var, Continuation continuation) {
        super(continuation);
        this.f313647f = h1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateSingleTapFlow$$inlined$filter$1$2$1");
        this.f313645d = obj;
        this.f313646e |= Integer.MIN_VALUE;
        Object objEmit = this.f313647f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateSingleTapFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
