package bz3;

import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class r extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f18804d;

    /* renamed from: e, reason: collision with root package name */
    public Object f18805e;

    /* renamed from: f, reason: collision with root package name */
    public Object f18806f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f18807g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ImproveHeaderUIC f18808h;

    /* renamed from: i, reason: collision with root package name */
    public int f18809i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(ImproveHeaderUIC improveHeaderUIC, Continuation continuation) {
        super(continuation);
        this.f18808h = improveHeaderUIC;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$1");
        this.f18807g = obj;
        this.f18809i |= Integer.MIN_VALUE;
        Object objAccess$loadCover = ImproveHeaderUIC.access$loadCover(this.f18808h, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC$loadCover$1");
        return objAccess$loadCover;
    }
}
