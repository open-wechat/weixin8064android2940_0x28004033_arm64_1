package ez3;

import com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class k extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f224706d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f224707e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImproveUnreadUIC f224708f;

    /* renamed from: g, reason: collision with root package name */
    public int f224709g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ImproveUnreadUIC improveUnreadUIC, Continuation continuation) {
        super(continuation);
        this.f224708f = improveUnreadUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onScrollStateChanged$1");
        this.f224707e = obj;
        this.f224709g |= Integer.MIN_VALUE;
        Object objOnScrollStateChanged = this.f224708f.onScrollStateChanged(null, null, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$onScrollStateChanged$1");
        return objOnScrollStateChanged;
    }
}
