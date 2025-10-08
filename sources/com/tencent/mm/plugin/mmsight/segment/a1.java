package com.tencent.mm.plugin.mmsight.segment;

import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class a1 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f140178d;

    /* renamed from: e, reason: collision with root package name */
    public Object f140179e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f140180f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140181g;

    /* renamed from: h, reason: collision with root package name */
    public int f140182h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, Continuation continuation) {
        super(continuation);
        this.f140181g = segmentClipRecyclerThumbBarView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f140180f = obj;
        this.f140182h |= Integer.MIN_VALUE;
        return this.f140181g.c(null, this);
    }
}
