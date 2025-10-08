package sg1;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class q extends vh5.d {

    /* renamed from: d */
    public Object f355905d;

    /* renamed from: e */
    public Object f355906e;

    /* renamed from: f */
    public Object f355907f;

    /* renamed from: g */
    public Object f355908g;

    /* renamed from: h */
    public Object f355909h;

    /* renamed from: i */
    public Object f355910i;

    /* renamed from: m */
    public long f355911m;

    /* renamed from: n */
    public long f355912n;

    /* renamed from: o */
    public int f355913o;

    /* renamed from: p */
    public /* synthetic */ Object f355914p;

    /* renamed from: q */
    public final /* synthetic */ t f355915q;

    /* renamed from: r */
    public int f355916r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, Continuation continuation) {
        super(continuation);
        this.f355915q = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f355914p = obj;
        this.f355916r |= Integer.MIN_VALUE;
        return t.aa(this.f355915q, this);
    }
}
