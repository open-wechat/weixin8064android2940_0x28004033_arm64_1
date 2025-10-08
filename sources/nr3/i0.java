package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i0 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313681d;

    /* renamed from: e */
    public int f313682e;

    /* renamed from: f */
    public final /* synthetic */ j0 f313683f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, Continuation continuation) {
        super(continuation);
        this.f313683f = j0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdCommentFlow$$inlined$filter$1$2$1");
        this.f313681d = obj;
        this.f313682e |= Integer.MIN_VALUE;
        Object objEmit = this.f313683f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getAdCommentFlow$$inlined$filter$1$2$1");
        return objEmit;
    }
}
