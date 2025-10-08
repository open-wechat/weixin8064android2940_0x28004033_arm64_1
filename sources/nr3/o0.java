package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313777d;

    /* renamed from: e */
    public int f313778e;

    /* renamed from: f */
    public final /* synthetic */ p0 f313779f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(p0 p0Var, Continuation continuation) {
        super(continuation);
        this.f313779f = p0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeFlow$$inlined$filter$1$2$1");
        this.f313777d = obj;
        this.f313778e |= Integer.MIN_VALUE;
        Object objEmit = this.f313779f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
