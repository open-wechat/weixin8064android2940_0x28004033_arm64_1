package com.tencent.mm.plugin.finder.live.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f110443d;

    /* renamed from: e, reason: collision with root package name */
    public Object f110444e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f110445f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameDataView f110446g;

    /* renamed from: h, reason: collision with root package name */
    public int f110447h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(FinderLiveGameDataView finderLiveGameDataView, Continuation continuation) {
        super(continuation);
        this.f110446g = finderLiveGameDataView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f110445f = obj;
        this.f110447h |= Integer.MIN_VALUE;
        return this.f110446g.h(null, null, this);
    }
}
