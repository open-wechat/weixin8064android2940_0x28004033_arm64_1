package com.tencent.mm.plugin.finder.assist;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f97077d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f97078e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r7 f97079f;

    /* renamed from: g, reason: collision with root package name */
    public int f97080g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(r7 r7Var, Continuation continuation) {
        super(continuation);
        this.f97079f = r7Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f97078e = obj;
        this.f97080g |= Integer.MIN_VALUE;
        return this.f97079f.w(null, null, this);
    }
}
