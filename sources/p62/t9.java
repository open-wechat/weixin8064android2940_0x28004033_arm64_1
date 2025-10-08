package p62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t9 extends vh5.d {

    /* renamed from: d */
    public Object f325147d;

    /* renamed from: e */
    public /* synthetic */ Object f325148e;

    /* renamed from: f */
    public final /* synthetic */ gb f325149f;

    /* renamed from: g */
    public int f325150g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(gb gbVar, Continuation continuation) {
        super(continuation);
        this.f325149f = gbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325148e = obj;
        this.f325150g |= Integer.MIN_VALUE;
        return gb.B3(this.f325149f, this);
    }
}
