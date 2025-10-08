package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i5 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313690d;

    /* renamed from: e */
    public final /* synthetic */ o5 f313691e;

    /* renamed from: f */
    public int f313692f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(o5 o5Var, Continuation continuation) {
        super(continuation);
        this.f313691e = o5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$1");
        this.f313690d = obj;
        this.f313692f |= Integer.MIN_VALUE;
        Object objA = this.f313691e.a(null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowBrand$1");
        return objA;
    }
}
