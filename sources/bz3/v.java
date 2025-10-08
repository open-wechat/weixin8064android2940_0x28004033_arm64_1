package bz3;

import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class v extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f18819d;

    /* renamed from: e, reason: collision with root package name */
    public Object f18820e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f18821f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18822g;

    /* renamed from: h, reason: collision with root package name */
    public int f18823h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(ImproveHeaderUIC improveHeaderUIC, Continuation continuation) {
        super(continuation);
        this.f18822g = improveHeaderUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadNickName$1");
        this.f18821f = obj;
        this.f18823h |= Integer.MIN_VALUE;
        Object objAccess$loadNickName = ImproveHeaderUIC.access$loadNickName(this.f18822g, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadNickName$1");
        return objAccess$loadNickName;
    }
}
