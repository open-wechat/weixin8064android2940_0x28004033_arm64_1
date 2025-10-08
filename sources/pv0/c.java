package pv0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public int f331054d;

    /* renamed from: e */
    public Object f331055e;

    /* renamed from: f */
    public Object f331056f;

    /* renamed from: g */
    public /* synthetic */ Object f331057g;

    /* renamed from: h */
    public final /* synthetic */ f f331058h;

    /* renamed from: i */
    public int f331059i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, Continuation continuation) {
        super(continuation);
        this.f331058h = fVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f331057g = obj;
        this.f331059i |= Integer.MIN_VALUE;
        return f.a(this.f331058h, null, null, 0, null, this);
    }
}
