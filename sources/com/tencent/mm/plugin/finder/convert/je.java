package com.tencent.mm.plugin.finder.convert;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class je extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f98089d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xe f98090e;

    /* renamed from: f, reason: collision with root package name */
    public int f98091f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public je(xe xeVar, Continuation continuation) {
        super(continuation);
        this.f98090e = xeVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f98089d = obj;
        this.f98091f |= Integer.MIN_VALUE;
        return xe.G1(this.f98090e, 0L, this);
    }
}
