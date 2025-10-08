package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313910d;

    /* renamed from: e */
    public int f313911e;

    /* renamed from: f */
    public final /* synthetic */ y0 f313912f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(y0 y0Var, Continuation continuation) {
        super(continuation);
        this.f313912f = y0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikedStateSingleTapFlow$$inlined$filter$1$2$1");
        this.f313910d = obj;
        this.f313911e |= Integer.MIN_VALUE;
        Object objEmit = this.f313912f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikedStateSingleTapFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
