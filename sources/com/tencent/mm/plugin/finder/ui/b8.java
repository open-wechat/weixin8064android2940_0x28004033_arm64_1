package com.tencent.mm.plugin.finder.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b8 extends vh5.d {

    /* renamed from: d */
    public Object f121274d;

    /* renamed from: e */
    public /* synthetic */ Object f121275e;

    /* renamed from: f */
    public final /* synthetic */ FinderLivePostHelperUI f121276f;

    /* renamed from: g */
    public int f121277g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(FinderLivePostHelperUI finderLivePostHelperUI, Continuation continuation) {
        super(continuation);
        this.f121276f = finderLivePostHelperUI;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f121275e = obj;
        this.f121277g |= Integer.MIN_VALUE;
        return FinderLivePostHelperUI.U6(this.f121276f, this);
    }
}
