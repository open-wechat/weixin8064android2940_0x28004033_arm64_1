package kr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f extends vh5.d {

    /* renamed from: d */
    public Object f293722d;

    /* renamed from: e */
    public /* synthetic */ Object f293723e;

    /* renamed from: f */
    public final /* synthetic */ i f293724f;

    /* renamed from: g */
    public int f293725g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(continuation);
        this.f293724f = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293723e = obj;
        this.f293725g |= Integer.MIN_VALUE;
        return this.f293724f.e(this);
    }
}
