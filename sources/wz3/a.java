package wz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f418270d;

    /* renamed from: e */
    public Object f418271e;

    /* renamed from: f */
    public long f418272f;

    /* renamed from: g */
    public long f418273g;

    /* renamed from: h */
    public int f418274h;

    /* renamed from: i */
    public int f418275i;

    /* renamed from: m */
    public int f418276m;

    /* renamed from: n */
    public /* synthetic */ Object f418277n;

    /* renamed from: o */
    public final /* synthetic */ b f418278o;

    /* renamed from: p */
    public int f418279p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f418278o = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController$delayForAdjust$1");
        this.f418277n = obj;
        this.f418279p |= Integer.MIN_VALUE;
        Object objB = this.f418278o.b(null, 0L, 0L, 0, 0, 0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.breakFrameCard.AbstractScheduleVideoController$delayForAdjust$1");
        return objB;
    }
}
