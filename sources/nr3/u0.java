package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313867d;

    /* renamed from: e */
    public int f313868e;

    /* renamed from: f */
    public final /* synthetic */ v0 f313869f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, Continuation continuation) {
        super(continuation);
        this.f313869f = v0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikedStateDoubleTapFlow$$inlined$filter$1$2$1");
        this.f313867d = obj;
        this.f313868e |= Integer.MIN_VALUE;
        Object objEmit = this.f313869f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdLikedStateDoubleTapFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
