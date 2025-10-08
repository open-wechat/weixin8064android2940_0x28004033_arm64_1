package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313737d;

    /* renamed from: e */
    public int f313738e;

    /* renamed from: f */
    public final /* synthetic */ m0 f313739f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(m0 m0Var, Continuation continuation) {
        super(continuation);
        this.f313739f = m0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeAnimEndFlow$$inlined$filter$1$2$1");
        this.f313737d = obj;
        this.f313738e |= Integer.MIN_VALUE;
        Object objEmit = this.f313739f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeAnimEndFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
