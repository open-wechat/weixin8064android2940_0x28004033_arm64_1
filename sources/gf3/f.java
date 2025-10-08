package gf3;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f237997d;

    /* renamed from: e, reason: collision with root package name */
    public Object f237998e;

    /* renamed from: f, reason: collision with root package name */
    public Object f237999f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f238000g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f238001h;

    /* renamed from: i, reason: collision with root package name */
    public int f238002i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(j jVar, Continuation continuation) {
        super(continuation);
        this.f238001h = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f238000g = obj;
        this.f238002i |= Integer.MIN_VALUE;
        return j.c(this.f238001h, null, this);
    }
}
