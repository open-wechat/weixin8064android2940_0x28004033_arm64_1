package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class d1 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313593d;

    /* renamed from: e */
    public int f313594e;

    /* renamed from: f */
    public final /* synthetic */ e1 f313595f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(e1 e1Var, Continuation continuation) {
        super(continuation);
        this.f313595f = e1Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateDoubleTapFlow$$inlined$filter$1$2$1");
        this.f313593d = obj;
        this.f313594e |= Integer.MIN_VALUE;
        Object objEmit = this.f313595f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdUnLikeStateDoubleTapFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
