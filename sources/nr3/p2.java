package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class p2 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313798d;

    /* renamed from: e */
    public int f313799e;

    /* renamed from: f */
    public final /* synthetic */ q2 f313800f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var, Continuation continuation) {
        super(continuation);
        this.f313800f = q2Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$9$2$1");
        this.f313798d = obj;
        this.f313799e |= Integer.MIN_VALUE;
        Object objEmit = this.f313800f.emit(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.AdInteractHelper$getInteractFlow$$inlined$map$9$2$1");
        return objEmit;
    }
}
