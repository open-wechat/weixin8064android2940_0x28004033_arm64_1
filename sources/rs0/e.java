package rs0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f348882d;

    /* renamed from: e */
    public /* synthetic */ Object f348883e;

    /* renamed from: f */
    public final /* synthetic */ h f348884f;

    /* renamed from: g */
    public int f348885g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, Continuation continuation) {
        super(continuation);
        this.f348884f = hVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f348883e = obj;
        this.f348885g |= Integer.MIN_VALUE;
        return this.f348884f.c(this);
    }
}
