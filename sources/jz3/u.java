package jz3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class u extends vh5.d {

    /* renamed from: d */
    public Object f285117d;

    /* renamed from: e */
    public Object f285118e;

    /* renamed from: f */
    public int f285119f;

    /* renamed from: g */
    public boolean f285120g;

    /* renamed from: h */
    public /* synthetic */ Object f285121h;

    /* renamed from: i */
    public final /* synthetic */ a0 f285122i;

    /* renamed from: m */
    public int f285123m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(a0 a0Var, Continuation continuation) {
        super(continuation);
        this.f285122i = a0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$onBindViewHolder$1");
        this.f285121h = obj;
        this.f285123m |= Integer.MIN_VALUE;
        Object objC = this.f285122i.c(null, null, 0, false, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.item.FinderLiveImproveTimelineItem$onBindViewHolder$1");
        return objC;
    }
}
