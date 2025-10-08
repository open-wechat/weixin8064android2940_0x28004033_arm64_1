package com.tencent.mm.plugin.finder.feed;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f103292d;

    /* renamed from: e, reason: collision with root package name */
    public Object f103293e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f103294f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b7 f103295g;

    /* renamed from: h, reason: collision with root package name */
    public int f103296h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(b7 b7Var, Continuation continuation) {
        super(continuation);
        this.f103295g = b7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f103294f = obj;
        this.f103296h |= Integer.MIN_VALUE;
        return this.f103295g.F0(null, this);
    }
}
