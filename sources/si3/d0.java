package si3;

import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class d0 extends vh5.d {

    /* renamed from: d */
    public Object f356538d;

    /* renamed from: e */
    public Object f356539e;

    /* renamed from: f */
    public boolean f356540f;

    /* renamed from: g */
    public int f356541g;

    /* renamed from: h */
    public /* synthetic */ Object f356542h;

    /* renamed from: i */
    public final /* synthetic */ n0 f356543i;

    /* renamed from: m */
    public int f356544m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(n0 n0Var, Continuation continuation) {
        super(continuation);
        this.f356543i = n0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f356542h = obj;
        this.f356544m |= Integer.MIN_VALUE;
        return this.f356543i.h(null, false, this);
    }
}
