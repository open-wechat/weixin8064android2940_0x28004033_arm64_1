package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h3 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f106806d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f106807e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f106808f;

    /* renamed from: g, reason: collision with root package name */
    public int f106809g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(l3 l3Var, Continuation continuation) {
        super(continuation);
        this.f106808f = l3Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f106807e = obj;
        this.f106809g |= Integer.MIN_VALUE;
        return l3.v1(this.f106808f, null, this);
    }
}
