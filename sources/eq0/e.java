package eq0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f223078d;

    /* renamed from: e */
    public Object f223079e;

    /* renamed from: f */
    public int f223080f;

    /* renamed from: g */
    public /* synthetic */ Object f223081g;

    /* renamed from: h */
    public final /* synthetic */ i f223082h;

    /* renamed from: i */
    public int f223083i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Continuation continuation) {
        super(continuation);
        this.f223082h = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f223081g = obj;
        this.f223083i |= Integer.MIN_VALUE;
        return i.a(this.f223082h, null, 0, this);
    }
}
