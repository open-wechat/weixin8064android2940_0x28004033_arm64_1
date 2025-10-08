package tz3;

import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class o0 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f368375d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f368376e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368377f;

    /* renamed from: g, reason: collision with root package name */
    public int f368378g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(FlexibleVideoView flexibleVideoView, Continuation continuation) {
        super(continuation);
        this.f368377f = flexibleVideoView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$1");
        this.f368376e = obj;
        this.f368378g |= Integer.MIN_VALUE;
        Object objT = this.f368377f.t(0, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView$requestFullDownload$1");
        return objT;
    }
}
