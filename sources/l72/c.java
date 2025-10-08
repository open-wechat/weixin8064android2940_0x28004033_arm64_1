package l72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends vh5.d {

    /* renamed from: d */
    public Object f296345d;

    /* renamed from: e */
    public Object f296346e;

    /* renamed from: f */
    public Object f296347f;

    /* renamed from: g */
    public Object f296348g;

    /* renamed from: h */
    public Object f296349h;

    /* renamed from: i */
    public Object f296350i;

    /* renamed from: m */
    public Object f296351m;

    /* renamed from: n */
    public Object f296352n;

    /* renamed from: o */
    public Object f296353o;

    /* renamed from: p */
    public float f296354p;

    /* renamed from: q */
    public float f296355q;

    /* renamed from: r */
    public /* synthetic */ Object f296356r;

    /* renamed from: s */
    public final /* synthetic */ k f296357s;

    /* renamed from: t */
    public int f296358t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(k kVar, Continuation continuation) {
        super(continuation);
        this.f296357s = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f296356r = obj;
        this.f296358t |= Integer.MIN_VALUE;
        return k.N3(this.f296357s, null, null, this);
    }
}
