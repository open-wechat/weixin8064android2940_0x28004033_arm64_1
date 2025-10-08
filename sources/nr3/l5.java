package nr3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class l5 extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f313746d;

    /* renamed from: e */
    public final /* synthetic */ o5 f313747e;

    /* renamed from: f */
    public int f313748f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5(o5 o5Var, Continuation continuation) {
        super(continuation);
        this.f313747e = o5Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$1");
        this.f313746d = obj;
        this.f313748f |= Integer.MIN_VALUE;
        Object objB = this.f313747e.b(null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.helper.FollowRequestHelper$requestFollowFinder$1");
        return objB;
    }
}
