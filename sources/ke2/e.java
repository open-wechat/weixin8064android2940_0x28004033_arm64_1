package ke2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e extends vh5.d {

    /* renamed from: d */
    public Object f288855d;

    /* renamed from: e */
    public /* synthetic */ Object f288856e;

    /* renamed from: f */
    public final /* synthetic */ j f288857f;

    /* renamed from: g */
    public int f288858g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, Continuation continuation) {
        super(continuation);
        this.f288857f = jVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f288856e = obj;
        this.f288858g |= Integer.MIN_VALUE;
        return j.Q(this.f288857f, this);
    }
}
