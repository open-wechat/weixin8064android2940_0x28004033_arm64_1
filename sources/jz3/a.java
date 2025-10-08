package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f284893d;

    /* renamed from: e */
    public /* synthetic */ Object f284894e;

    /* renamed from: f */
    public final /* synthetic */ c f284895f;

    /* renamed from: g */
    public int f284896g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(continuation);
        this.f284895f = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem$onBindViewHolder$1");
        this.f284894e = obj;
        this.f284896g |= Integer.MIN_VALUE;
        Object objC = this.f284895f.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.BizCardImproveTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
