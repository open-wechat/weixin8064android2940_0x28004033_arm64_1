package kp0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class w extends vh5.d {

    /* renamed from: d */
    public Object f293459d;

    /* renamed from: e */
    public Object f293460e;

    /* renamed from: f */
    public Object f293461f;

    /* renamed from: g */
    public Object f293462g;

    /* renamed from: h */
    public Object f293463h;

    /* renamed from: i */
    public /* synthetic */ Object f293464i;

    /* renamed from: m */
    public final /* synthetic */ y f293465m;

    /* renamed from: n */
    public int f293466n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, Continuation continuation) {
        super(continuation);
        this.f293465m = yVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293464i = obj;
        this.f293466n |= Integer.MIN_VALUE;
        return this.f293465m.e(null, null, null, this);
    }
}
