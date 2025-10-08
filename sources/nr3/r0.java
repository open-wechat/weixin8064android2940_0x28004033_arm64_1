package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313822d;

    /* renamed from: e */
    public int f313823e;

    /* renamed from: f */
    public final /* synthetic */ s0 f313824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var, Continuation continuation) {
        super(continuation);
        this.f313824f = s0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeResponseFlow$$inlined$filter$1$2$1");
        this.f313822d = obj;
        this.f313823e |= Integer.MIN_VALUE;
        Object objEmit = this.f313824f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikeResponseFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
