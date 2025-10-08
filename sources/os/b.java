package os;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes7.dex */
public final class b extends d {

    /* renamed from: d */
    public Object f321785d;

    /* renamed from: e */
    public Object f321786e;

    /* renamed from: f */
    public /* synthetic */ Object f321787f;

    /* renamed from: g */
    public final /* synthetic */ c f321788g;

    /* renamed from: h */
    public int f321789h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, Continuation continuation) {
        super(continuation);
        this.f321788g = cVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321787f = obj;
        this.f321789h |= Integer.MIN_VALUE;
        return this.f321788g.i(null, null, this);
    }
}
