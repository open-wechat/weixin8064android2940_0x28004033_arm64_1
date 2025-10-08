package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f418440d;

    /* renamed from: e */
    public /* synthetic */ Object f418441e;

    /* renamed from: f */
    public final /* synthetic */ n f418442f;

    /* renamed from: g */
    public int f418443g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, Continuation continuation) {
        super(continuation);
        this.f418442f = nVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$2$emit$1");
        this.f418441e = obj;
        this.f418443g |= Integer.MIN_VALUE;
        Object objA = this.f418442f.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.BaseBreakFrameCardAdController$readySnsSightOffline$uiModelJob$1$2$emit$1");
        return objA;
    }
}
