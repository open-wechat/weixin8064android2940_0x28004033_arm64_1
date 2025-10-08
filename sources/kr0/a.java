package kr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f293702d;

    /* renamed from: e */
    public /* synthetic */ Object f293703e;

    /* renamed from: f */
    public final /* synthetic */ e f293704f;

    /* renamed from: g */
    public int f293705g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Continuation continuation) {
        super(continuation);
        this.f293704f = eVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293703e = obj;
        this.f293705g |= Integer.MIN_VALUE;
        return this.f293704f.a(this);
    }
}
