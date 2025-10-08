package p62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w4 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f325193d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f325194e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l8 f325195f;

    /* renamed from: g, reason: collision with root package name */
    public int f325196g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(l8 l8Var, Continuation continuation) {
        super(continuation);
        this.f325195f = l8Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325194e = obj;
        this.f325196g |= Integer.MIN_VALUE;
        return l8.B3(this.f325195f, false, this);
    }
}
