package ty3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class i0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f368167d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f368168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f368169f;

    /* renamed from: g, reason: collision with root package name */
    public int f368170g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(j0 j0Var, Continuation continuation) {
        super(continuation);
        this.f368169f = j0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$startDownload$1");
        this.f368168e = obj;
        this.f368170g |= Integer.MIN_VALUE;
        Object objE3 = this.f368169f.E3(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleShareUIC$startDownload$1");
        return objE3;
    }
}
