package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class y extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f161441d;

    /* renamed from: e, reason: collision with root package name */
    public Object f161442e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f161443f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsAdBreakFrameVideoView f161444g;

    /* renamed from: h, reason: collision with root package name */
    public int f161445h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(SnsAdBreakFrameVideoView snsAdBreakFrameVideoView, Continuation continuation) {
        super(continuation);
        this.f161444g = snsAdBreakFrameVideoView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$1");
        this.f161443f = obj;
        this.f161445h |= Integer.MIN_VALUE;
        Object objD = this.f161444g.d(0L, false, null, this);
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView$seek$1");
        return objD;
    }
}
