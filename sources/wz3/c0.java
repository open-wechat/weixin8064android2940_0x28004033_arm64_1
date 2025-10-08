package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class c0 extends vh5.d {

    /* renamed from: d */
    public Object f418322d;

    /* renamed from: e */
    public Object f418323e;

    /* renamed from: f */
    public long f418324f;

    /* renamed from: g */
    public /* synthetic */ Object f418325g;

    /* renamed from: h */
    public final /* synthetic */ d0 f418326h;

    /* renamed from: i */
    public int f418327i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(continuation);
        this.f418326h = d0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1$1$emit$1");
        this.f418325g = obj;
        this.f418327i |= Integer.MIN_VALUE;
        Object objA = this.f418326h.a(null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.CycleScheduleVideoController$startProcessCommandFlow$playOrPauseJob$1$1$emit$1");
        return objA;
    }
}
